(() => {
    'use strict';

    const API = '/api/itens';

    const grid = document.getElementById('itemsGrid');
    const emptyState = document.getElementById('emptyState');
    const searchInput = document.getElementById('searchInput');
    const sortTabs = document.getElementById('sortTabs');
    const alertsBox = document.getElementById('alertsBox');
    const alertsList = document.getElementById('alertsList');

    const overlay = document.getElementById('overlay');
    const drawer = document.getElementById('drawer');
    const btnAbrirForm = document.getElementById('btnAbrirForm');
    const btnFecharForm = document.getElementById('btnFecharForm');
    const itemForm = document.getElementById('itemForm');
    const formError = document.getElementById('formError');
    const categoriaSelect = document.getElementById('categoriaSelect');

    let itensAtuais = [];
    let ordenarPor = '';

    const formatoMoeda = new Intl.NumberFormat('pt-BR', { style: 'currency', currency: 'BRL' });

    // ---------- Carregamento inicial ----------

    async function iniciar() {
        await carregarCategorias();
        await carregarItens();
        await carregarAlertas();
        setInterval(carregarAlertas, 8000);
    }

    async function carregarCategorias() {
        const resp = await fetch(`${API}/categorias`);
        const categorias = await resp.json();
        categoriaSelect.innerHTML = categorias
            .map(c => `<option value="${c}">${formatarCategoria(c)}</option>`)
            .join('');
    }

    function formatarCategoria(categoria) {
        const nomes = {
            ALIMENTO: 'Alimento',
            BEBIDA: 'Bebida',
            ELETRONICO: 'Eletr\u00f4nico',
            LIMPEZA: 'Limpeza',
            VESTUARIO: 'Vestu\u00e1rio',
            OUTRO: 'Outro',
        };
        return nomes[categoria] || categoria;
    }

    async function carregarItens() {
        const resp = await fetch(`${API}?ordenarPor=${encodeURIComponent(ordenarPor)}`);
        itensAtuais = await resp.json();
        renderizarGrid();
        atualizarEstatisticas();
    }

    async function carregarAlertas() {
        const resp = await fetch(`${API}/alertas`);
        const alertas = await resp.json();
        if (alertas.length === 0) {
            alertsBox.hidden = true;
            return;
        }
        alertsBox.hidden = false;
        alertsList.innerHTML = alertas.map(a => `<li>${escapeHtml(a)}</li>`).join('');
    }

    // ---------- Renderização ----------

    function renderizarGrid() {
        const termo = searchInput.value.trim().toLowerCase();
        const itensFiltrados = termo
            ? itensAtuais.filter(i => i.nome.toLowerCase().includes(termo))
            : itensAtuais;

        emptyState.hidden = itensFiltrados.length > 0;
        grid.innerHTML = itensFiltrados.map(criarCardHtml).join('');

        grid.querySelectorAll('[data-acao]').forEach(el => {
            el.addEventListener('click', tratarAcaoCard);
        });
    }

    function criarCardHtml(item) {
        const percentualEstoque = Math.min(100, Math.round((item.quantidade / 30) * 100));
        const classesCard = ['card'];
        if (item.estoqueBaixo) classesCard.push('is-low');
        if (item.emPromocao) classesCard.push('is-promo');

        const precoHtml = item.emPromocao
            ? `<span class="card__price-original">${formatoMoeda.format(item.precoOriginal)}</span>
               <span class="card__price-final">${formatoMoeda.format(item.precoFinal)}</span>
               <span class="card__badge">${escapeHtml(item.seloPromocional)}</span>`
            : `<span class="card__price-final">${formatoMoeda.format(item.precoFinal)}</span>`;

        return `
        <div class="${classesCard.join(' ')}">
            <div class="card__head">
                <div>
                    <h3 class="card__name">${escapeHtml(item.nome)}</h3>
                    <span class="card__category">${formatarCategoria(item.categoria)}</span>
                </div>
                <span class="card__sku">SKU-${String(item.id).padStart(4, '0')}</span>
            </div>

            <div class="card__price">${precoHtml}</div>

            <div class="card__stock">
                <div class="card__stock-row">
                    <span>${item.estoqueBaixo ? 'estoque baixo' : 'em estoque'}</span>
                    <strong>${item.quantidade} ${escapeHtml(item.unidadeMedida)}</strong>
                </div>
                <div class="card__stock-bar">
                    <div class="card__stock-bar-fill" style="width:${percentualEstoque}%"></div>
                </div>
            </div>

            ${item.fornecedor ? `<div class="card__fornecedor">fornecedor: ${escapeHtml(item.fornecedor)}</div>` : ''}

            <div class="card__footer">
                <div class="qty-control">
                    <button class="btn--icon" data-acao="retirar" data-id="${item.id}" aria-label="Retirar unidade">&minus;</button>
                    <span class="qty-control__value">${item.quantidade}</span>
                    <button class="btn--icon" data-acao="adicionar" data-id="${item.id}" aria-label="Adicionar unidade">+</button>
                </div>
                <div class="card__actions">
                    <button class="btn--icon" data-acao="promocao" data-id="${item.id}" title="Alternar promo\u00e7\u00e3o">%</button>
                    <button class="btn--icon btn--danger" data-acao="remover" data-id="${item.id}" title="Remover item">&times;</button>
                </div>
            </div>
        </div>`;
    }

    function atualizarEstatisticas() {
        const totalItens = itensAtuais.length;
        const totalUnidades = itensAtuais.reduce((soma, i) => soma + i.quantidade, 0);
        const valorTotal = itensAtuais.reduce((soma, i) => soma + i.precoFinal * i.quantidade, 0);

        document.getElementById('statTotalItens').textContent = totalItens;
        document.getElementById('statUnidades').textContent = totalUnidades;
        document.getElementById('statValor').textContent = formatoMoeda.format(valorTotal);
    }

    // ---------- Ações nos cartões ----------

    async function tratarAcaoCard(evento) {
        const botao = evento.currentTarget;
        const id = botao.dataset.id;
        const acao = botao.dataset.acao;

        try {
            if (acao === 'adicionar') {
                await ajustarQuantidade(id, 1);
            } else if (acao === 'retirar') {
                await ajustarQuantidade(id, -1);
            } else if (acao === 'promocao') {
                await fetch(`${API}/${id}/promocao`, { method: 'PATCH' });
            } else if (acao === 'remover') {
                if (!confirm('Remover este item do estoque?')) return;
                await fetch(`${API}/${id}`, { method: 'DELETE' });
            }
            await carregarItens();
            await carregarAlertas();
        } catch (erro) {
            alert('N\u00e3o foi poss\u00edvel completar a a\u00e7\u00e3o. Tente novamente.');
        }
    }

    async function ajustarQuantidade(id, delta) {
        const resp = await fetch(`${API}/${id}/quantidade`, {
            method: 'PATCH',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ delta }),
        });
        if (!resp.ok) {
            const corpo = await resp.json().catch(() => ({}));
            throw new Error(corpo.erro || 'Falha ao ajustar quantidade');
        }
    }

    // ---------- Formulário / drawer ----------

    function abrirDrawer() {
        overlay.hidden = false;
        drawer.hidden = false;
        formError.hidden = true;
        itemForm.reset();
    }

    function fecharDrawer() {
        overlay.hidden = true;
        drawer.hidden = true;
    }

    async function enviarFormulario(evento) {
        evento.preventDefault();
        formError.hidden = true;

        const dados = new FormData(itemForm);
        const payload = {
            nome: dados.get('nome'),
            categoria: dados.get('categoria'),
            preco: parseFloat(dados.get('preco')),
            quantidade: parseInt(dados.get('quantidade'), 10),
            fornecedor: dados.get('fornecedor') || null,
        };

        try {
            const resp = await fetch(API, {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(payload),
            });
            if (!resp.ok) {
                const corpo = await resp.json().catch(() => ({}));
                throw new Error(corpo.erro || 'N\u00e3o foi poss\u00edvel cadastrar o item.');
            }
            fecharDrawer();
            await carregarItens();
        } catch (erro) {
            formError.textContent = erro.message;
            formError.hidden = false;
        }
    }

    // ---------- Utilidades ----------

    function escapeHtml(texto) {
        const div = document.createElement('div');
        div.textContent = texto ?? '';
        return div.innerHTML;
    }

    // ---------- Eventos ----------

    btnAbrirForm.addEventListener('click', abrirDrawer);
    btnFecharForm.addEventListener('click', fecharDrawer);
    overlay.addEventListener('click', fecharDrawer);
    itemForm.addEventListener('submit', enviarFormulario);
    searchInput.addEventListener('input', renderizarGrid);

    sortTabs.addEventListener('click', (evento) => {
        const botao = evento.target.closest('.tab');
        if (!botao) return;
        sortTabs.querySelectorAll('.tab').forEach(t => t.classList.remove('is-active'));
        botao.classList.add('is-active');
        ordenarPor = botao.dataset.ordenar;
        carregarItens();
    });

    iniciar();
})();
