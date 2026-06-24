package br.infnet.almoxarifado.service;

import br.infnet.almoxarifado.domain.model.ItemEstoque;
import br.infnet.almoxarifado.dto.request.ItemEstoqueRequest;
import br.infnet.almoxarifado.dto.request.ReposicaoEstoqueRequest;
import br.infnet.almoxarifado.dto.response.ItemEstoqueResponse;
import br.infnet.almoxarifado.mapper.ItemEstoqueMapper;
import br.infnet.almoxarifado.repository.ItemEstoqueRepository;
import jakarta.transaction.Transactional;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EstoqueService {

    private final ItemEstoqueRepository itemEstoqueRepository;
    private final ItemEstoqueMapper itemEstoqueMapper;

    @Transactional
    public ItemEstoqueResponse criar(ItemEstoqueRequest request) {
        ItemEstoque itemEstoque = itemEstoqueRepository.save(itemEstoqueMapper.toEntity(request));
        return itemEstoqueMapper.toResponse(itemEstoque);
    }

    public List<ItemEstoqueResponse> listar() {
        return itemEstoqueMapper.toResponseList(itemEstoqueRepository.findAll());
    }

    public ItemEstoqueResponse buscar(Long id) {
        return itemEstoqueMapper.toResponse(buscarItem(id));
    }

    public ItemEstoqueResponse buscarPorProduto(String produtoId) {
        return itemEstoqueMapper.toResponse(itemEstoqueRepository.findByProdutoId(produtoId)
                .orElseThrow(() -> new IllegalArgumentException("Produto nao encontrado no estoque: " + produtoId)));
    }

    @Transactional
    public ItemEstoqueResponse repor(Long id, ReposicaoEstoqueRequest request) {
        ItemEstoque itemEstoque = buscarItem(id);
        itemEstoque.repor(request.quantidade());
        return itemEstoqueMapper.toResponse(itemEstoqueRepository.save(itemEstoque));
    }

    private ItemEstoque buscarItem(Long id) {
        return itemEstoqueRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Item de estoque nao encontrado: " + id));
    }
}
