insert into entrega (
    id,
    pedido_id,
    cliente_id,
    codigo_rastreamento,
    logradouro,
    numero,
    bairro,
    cidade,
    estado,
    cep,
    status,
    criada_em,
    atualizada_em
) values (
    1,
    'pedido-entrega-001',
    'cliente-003',
    'PF-DEMO001',
    'Rua Voluntarios da Patria',
    '88',
    'Botafogo',
    'Rio de Janeiro',
    'RJ',
    '22270-000',
    'CRIADA',
    current_timestamp,
    current_timestamp
);

alter table entrega alter column id restart with 2;
