package com.estoque.app.controller;

import com.estoque.app.dto.AjusteQuantidadeRequest;
import com.estoque.app.dto.ItemRequest;
import com.estoque.app.dto.ItemResponse;
import com.estoque.app.model.Categoria;
import com.estoque.app.service.EstoqueService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api/itens")
public class EstoqueRestController {

    private final EstoqueService estoqueService;

    public EstoqueRestController(EstoqueService estoqueService) {
        this.estoqueService = estoqueService;
    }

    @GetMapping
    public List<ItemResponse> listar(@RequestParam(defaultValue = "") String ordenarPor) {
        return estoqueService.listar(ordenarPor);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ItemResponse criar(@Valid @RequestBody ItemRequest request) {
        return estoqueService.criar(request);
    }

    @PatchMapping("/{id}/quantidade")
    public ItemResponse ajustarQuantidade(@PathVariable Long id,
                                           @RequestBody AjusteQuantidadeRequest request) {
        return estoqueService.ajustarQuantidade(id, request);
    }

    @PatchMapping("/{id}/promocao")
    public ItemResponse alternarPromocao(@PathVariable Long id) {
        return estoqueService.alternarPromocao(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remover(@PathVariable Long id) {
        estoqueService.remover(id);
    }

    @GetMapping("/alertas")
    public List<String> alertas() {
        return estoqueService.listarAlertas();
    }

    @GetMapping("/categorias")
    public Categoria[] categorias() {
        return Categoria.values();
    }

    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<Map<String, String>> handleNaoEncontrado(NoSuchElementException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("erro", ex.getMessage()));
    }

    @ExceptionHandler({IllegalArgumentException.class, IllegalStateException.class})
    public ResponseEntity<Map<String, String>> handleRequisicaoInvalida(RuntimeException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("erro", ex.getMessage()));
    }
}
