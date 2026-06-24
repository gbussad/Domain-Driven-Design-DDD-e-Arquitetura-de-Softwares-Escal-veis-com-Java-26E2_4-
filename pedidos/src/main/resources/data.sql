insert into pedido (id, cliente_id, status, logradouro, numero, bairro, cidade, estado, cep, criado_em, atualizado_em)
values ('pedido-001', 'cliente-001', 'NOVO', 'Rua das Flores', '123', 'Centro', 'Rio de Janeiro', 'RJ', '20000-000', current_timestamp, current_timestamp);

insert into pedido_item (pedido_id, produto_id, sku, nome_produto, quantidade)
values ('pedido-001', 'produto-001', 'RACAO-CAO-001', 'Racao premium para caes adultos', 2);

insert into pedido (id, cliente_id, status, logradouro, numero, bairro, cidade, estado, cep, criado_em, atualizado_em)
values ('pedido-002', 'cliente-002', 'NOVO', 'Avenida Brasil', '500', 'Jardins', 'Sao Paulo', 'SP', '01000-000', current_timestamp, current_timestamp);

insert into pedido_item (pedido_id, produto_id, sku, nome_produto, quantidade)
values ('pedido-002', 'produto-002', 'AREIA-GATO-002', 'Areia sanitaria para gatos', 1);
