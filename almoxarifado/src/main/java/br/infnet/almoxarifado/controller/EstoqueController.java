package br.infnet.almoxarifado.controller;

import br.infnet.almoxarifado.dto.request.ItemEstoqueRequest;
import br.infnet.almoxarifado.dto.request.ReposicaoEstoqueRequest;
import br.infnet.almoxarifado.dto.response.ItemEstoqueResponse;
import br.infnet.almoxarifado.service.EstoqueService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/estoque")
@RequiredArgsConstructor
public class EstoqueController {

    private final EstoqueService estoqueService;

    @PostMapping
    public ResponseEntity<ItemEstoqueResponse> criar(@RequestBody ItemEstoqueRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(estoqueService.criar(request));
    }

    @GetMapping
    public List<ItemEstoqueResponse> listar() {
        return estoqueService.listar();
    }

    @GetMapping("/{id}")
    public ItemEstoqueResponse buscar(@PathVariable Long id) {
        return estoqueService.buscar(id);
    }

    @GetMapping("/produto")
    public ItemEstoqueResponse buscarPorProduto(@RequestParam String produtoId) {
        return estoqueService.buscarPorProduto(produtoId);
    }

    @PostMapping("/{id}/repor")
    public ItemEstoqueResponse repor(
            @PathVariable Long id,
            @RequestBody ReposicaoEstoqueRequest request) {
        return estoqueService.repor(id, request);
    }
}
