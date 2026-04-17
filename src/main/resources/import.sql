-- Script de exemplo para o sistema de gerenciamento de capacetes.

insert into modelo_capacete (id, nome) values
    (1, 'Full Face'),
    (2, 'Modular');

insert into marca (id, nome, pais_origem) values
    (1, 'Unitins Helmets', 'Brazil'),
    (2, 'RiderPro', 'Italy');

insert into fornecedor (id, nome, cnpj, email) values
    (1, 'Distribuidora Capacetes', '12.345.678/0001-90', 'contato@distribuidora.com'),
    (2, 'MotoCenter', '98.765.432/0001-10', 'vendas@motocenter.com');

insert into capacete (id, nome, descricao, peso, homologacao_inmetro, modalidade, tipo, modelo_id, marca_id, fornecedor_id) values
    (1, 'Xtreme 300', 'Capacete esportivo para pista', 1.45, 'INMETRO123', 'ON_ROAD', 'ESPORTIVO', 1, 1, 1),
    (2, 'Offroad Pro', 'Resistente para trilhas', 1.60, 'INMETRO456', 'OFF_ROAD', 'MX', 2, 2, 2);

insert into variacao_capacete (id, sku, preco, estoque, tamanho, cor, tipo_viseira, capacete_id) values
    (1, 'XT300-PRETO', 799.90, 15, 'M', 'Preto', 'FUME', 1),
    (2, 'XT300-BRANCO', 829.90, 8, 'G', 'Branco', 'CRISTAL', 1),
    (3, 'OFFPRO-VERDE', 899.00, 10, 'GG', 'Verde', 'IRIDIUM', 2);

insert into imagem_produto (id, url, principal, capacete_id) values
    (1, 'https://example.com/xtreme-300-1.jpg', true, 1),
    (2, 'https://example.com/offroad-pro-1.jpg', true, 2);
