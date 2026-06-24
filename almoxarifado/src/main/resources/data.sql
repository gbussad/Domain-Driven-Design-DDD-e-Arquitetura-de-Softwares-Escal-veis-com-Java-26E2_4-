insert into item_estoque (id, produto_id, sku, descricao, quantidade_disponivel, quantidade_reservada)
values (1, 'produto-001', 'RACAO-CAO-001', 'Racao premium para caes adultos', 50, 0);

insert into item_estoque (id, produto_id, sku, descricao, quantidade_disponivel, quantidade_reservada)
values (2, 'produto-002', 'AREIA-GATO-002', 'Areia sanitaria para gatos', 35, 0);

insert into item_estoque (id, produto_id, sku, descricao, quantidade_disponivel, quantidade_reservada)
values (3, 'produto-003', 'COLEIRA-CAO-003', 'Coleira ajustavel para caes', 20, 0);

alter table item_estoque alter column id restart with 4;
