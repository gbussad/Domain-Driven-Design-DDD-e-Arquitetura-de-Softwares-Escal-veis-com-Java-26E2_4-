package br.infnet.pedidos.controller;

import br.infnet.pedidos.events.PedidoAprovadoEvent;
import br.infnet.pedidos.events.PedidoProntoParaEnvioEvent;
import br.infnet.pedidos.dto.request.PedidoRequest;
import br.infnet.pedidos.dto.response.PedidoResponse;
import br.infnet.pedidos.service.PedidoService;
import io.micrometer.tracing.Tracer;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pedidos")
@RequiredArgsConstructor
public class PedidoController {

    private final PedidoService pedidoService;
    private final Tracer tracer;

    @PostMapping
    public ResponseEntity<PedidoResponse> criar(@RequestBody PedidoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(pedidoService.criar(request));
    }

    @GetMapping
    public List<PedidoResponse> listar() {
        return pedidoService.listar();
    }

    @GetMapping("/{pedidoId}")
    public PedidoResponse buscar(@PathVariable String pedidoId) {
        return pedidoService.buscar(pedidoId);
    }

    @PostMapping("/{pedidoId}/aprovar")
    public ResponseEntity<PedidoAprovadoEvent> aprovarPedido(
            @PathVariable String pedidoId,
            @RequestHeader(value = "X-Correlation-Id", required = false) String correlationId) {
        return ResponseEntity.accepted()
                .body(pedidoService.aprovar(
                        pedidoId,
                        resolveCorrelationId(correlationId)));
    }

    @PostMapping("/{pedidoId}/pronto-envio")
    public ResponseEntity<PedidoProntoParaEnvioEvent> marcarProntoParaEnvio(
            @PathVariable String pedidoId,
            @RequestHeader(value = "X-Correlation-Id", required = false) String correlationId) {
        return ResponseEntity.accepted()
                .body(pedidoService.marcarProntoParaEnvio(
                        pedidoId,
                        resolveCorrelationId(correlationId)));
    }

    @PostMapping("/{pedidoId}/cancelar")
    public PedidoResponse cancelar(@PathVariable String pedidoId) {
        return pedidoService.cancelar(pedidoId);
    }

    private String resolveCorrelationId(String header) {
        return Optional.ofNullable(header)
                .filter(value -> !value.isBlank())
                .or(() -> Optional.ofNullable(tracer.currentSpan())
                        .map(span -> span.context().traceId()))
                .orElseGet(() -> UUID.randomUUID().toString());
    }
}
