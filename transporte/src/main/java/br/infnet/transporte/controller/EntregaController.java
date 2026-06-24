package br.infnet.transporte.controller;

import br.infnet.transporte.dto.request.EntregaRequest;
import br.infnet.transporte.dto.response.EntregaResponse;
import br.infnet.transporte.service.EntregaService;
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
@RequestMapping("/entregas")
@RequiredArgsConstructor
public class EntregaController {

    private final EntregaService entregaService;

    @PostMapping
    public ResponseEntity<EntregaResponse> criar(@RequestBody EntregaRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(entregaService.criar(request));
    }

    @GetMapping
    public List<EntregaResponse> listar() {
        return entregaService.listar();
    }

    @GetMapping("/{id}")
    public EntregaResponse buscar(@PathVariable Long id) {
        return entregaService.buscar(id);
    }

    @GetMapping("/pedido")
    public EntregaResponse buscarPorPedido(@RequestParam String pedidoId) {
        return entregaService.buscarPorPedido(pedidoId);
    }

    @PostMapping("/{id}/iniciar-transporte")
    public EntregaResponse iniciarTransporte(@PathVariable Long id) {
        return entregaService.iniciarTransporte(id);
    }

    @PostMapping("/{id}/entregar")
    public EntregaResponse entregar(@PathVariable Long id) {
        return entregaService.entregar(id);
    }

    @PostMapping("/{id}/devolver")
    public EntregaResponse devolver(@PathVariable Long id) {
        return entregaService.devolver(id);
    }

    @PostMapping("/{id}/extraviar")
    public EntregaResponse extraviar(@PathVariable Long id) {
        return entregaService.extraviar(id);
    }
}
