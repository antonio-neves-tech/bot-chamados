
-- =====================================================
-- BOT DE CHAMADOS
-- Dados iniciais do banco de dados
-- =====================================================

USE bot_chamados;

-- =====================================================
-- 1. MODELOS DE ATM
-- =====================================================

INSERT INTO modelos_atms (id, nome) VALUES
(1, 'TCI'),
(2, 'MK'),
(3, 'MKNEO');

-- =====================================================
-- 2. ESTAÇÕES
-- =====================================================

INSERT INTO estacoes (id, nome) VALUES
(1, 'Rio Grande da Serra'),
(2, 'Ribeirão Pires'),
(3, 'Guapituba'),
(4, 'Mauá'),
(5, 'Capuava'),
(6, 'Santo André'),
(7, 'Prefeito Saladino'),
(8, 'Utinga'),
(9, 'São Caetano'),
(10, 'Tamanduateí'),
(11, 'Ipiranga'),
(12, 'Juventus-Mooca'),
(13, 'Luz');

-- =====================================================
-- 3. PROBLEMAS
-- =====================================================

INSERT INTO problemas
(id, categoria, descricao, tratativa, escalonado)
VALUES
(1, 'Impressora', 'Impressora sem bobina',
 'Bobina substituída e papel abastecido até a capacidade adequada. Testes funcionais realizados com sucesso.', 0),

(2, 'Impressora', 'Papel enroscado na impressora',
 'Papel enroscado removido. Testes funcionais realizados com sucesso.', 0),

(3, 'Impressora', 'Papel enroscado na impressora',
 'Papel enroscado removido, porém a impressora voltou a enroscar papel durante os testes. Necessária avaliação pelo fornecedor.', 1),

(4, 'Impressora', 'Falha de impressão',
 'Impressora limpa, porém as falhas de impressão persistiram, dificultando o uso nas catracas. Necessária avaliação pelo fornecedor.', 1),

(5, 'Impressora', 'Falha de impressão',
 'Impressora limpa. Testes funcionais realizados com sucesso.', 0),

(6, 'Aplicação', 'Aplicação travada',
 'ATM reiniciada. Testes funcionais realizados com sucesso.', 0),

(7, 'PinPad', 'PinPad travado',
 'PinPad reiniciado. Testes funcionais realizados com sucesso.', 0),

(8, 'PinPad', 'PinPad travado',
 'PinPad reiniciado, mas o problema de utilização persistiu. Necessária avaliação pelo fornecedor.', 1),

(9, 'Leitor de cartões', 'Falha no leitor de cartões',
 'Leitor reiniciado. Testes funcionais realizados com sucesso.', 0),

(10, 'Leitor de cartões', 'Falha no leitor de cartões',
 'Leitor reiniciado, mas a falha na leitura dos cartões de transporte persistiu. Necessária avaliação pelo fornecedor.', 1),

(11, 'Tela sensível ao toque', 'Falha no touch',
 'Tela calibrada e ATM reiniciada. Testes funcionais realizados com sucesso.', 0),

(12, 'Tela sensível ao toque', 'Falha no touch',
 'Tela calibrada e ATM reiniciada, mas a falha na utilização das opções da tela persistiu. Necessária avaliação pelo fornecedor.', 1),

(13, 'Aceitador de cédulas', 'Aceitador de cédulas offline',
 'Aceitador de cédulas e ATM reiniciados. Testes funcionais realizados com sucesso.', 0),

(14, 'Aceitador de cédulas', 'Aceitador de cédulas offline',
 'Aceitador de cédulas e ATM reiniciados, sem sucesso. O equipamento permanece inoperante e não aceita cédulas. Necessária avaliação pelo fornecedor.', 1),

(15, 'Aceitador de cédulas', 'Cédula presa no aceitador',
 'Cédula removida e depositada no cofre. Testes funcionais realizados com sucesso.', 0);

-- =====================================================
-- 4. RELACIONAMENTO ENTRE MODELOS E PROBLEMAS
-- =====================================================

-- TCI: problemas de 1 a 12
INSERT INTO modelo_problema (modelo_id, problema_id) VALUES
(1, 1),
(1, 2),
(1, 3),
(1, 4),
(1, 5),
(1, 6),
(1, 7),
(1, 8),
(1, 9),
(1, 10),
(1, 11),
(1, 12);

-- MK: problemas de 1 a 15
INSERT INTO modelo_problema (modelo_id, problema_id) VALUES
(2, 1),
(2, 2),
(2, 3),
(2, 4),
(2, 5),
(2, 6),
(2, 7),
(2, 8),
(2, 9),
(2, 10),
(2, 11),
(2, 12),
(2, 13),
(2, 14),
(2, 15);

-- MKNEO: problemas de 1 a 12
INSERT INTO modelo_problema (modelo_id, problema_id) VALUES
(3, 1),
(3, 2),
(3, 3),
(3, 4),
(3, 5),
(3, 6),
(3, 7),
(3, 8),
(3, 9),
(3, 10),
(3, 11),
(3, 12);

-- =====================================================
-- 5. ATMS
-- =====================================================
-- Os registros de ATMs serão adicionados posteriormente,
-- utilizando números fictícios e os relacionamentos
-- corretos de estação e modelo.

INSERT TO atms (id, numero, estacao_id, modelo_id) VALUES
-- Rio Grande da Serra
(1, 'ATM0001', 1, 1),
(2, 'ATM0002', 1, 1),
(3, 'ATM0003', 1, 1),

-- Ribeirão Pires
(4, 'ATM0004', 2, 1),
(5, 'ATM0005', 2, 2),
(6, 'ATM0006', 2, 1),

-- Guapituba
(7, 'ATM0007', 3, 1),
(8, 'ATM0008', 3, 1),
(9, 'ATM0009', 3, 2),

-- Mauá
(10, 'ATM0010', 4, 1),
(11, 'ATM0011', 4, 2),
(12, 'ATM0012', 4, 3),
(13, 'ATM0013', 4, 3),
(14, 'ATM0014', 4, 1),
(15, 'ATM0015', 4, 1),
(16, 'ATM0016', 4, 1),
(17, 'ATM0017', 4, 1),

-- Capuava
(18, 'ATM0018', 5, 2),
(19, 'ATM0019', 5, 2),
(20, 'ATM0020', 5, 1),

-- Santo André
(21, 'ATM0021', 6, 3),
(22, 'ATM0022', 6, 3),
(23, 'ATM0023', 6, 1),
(24, 'ATM0024', 6, 2),
(25, 'ATM0025', 6, 1),
(26, 'ATM0026', 6, 1),

-- Prefeito Saladino
(27, 'ATM0027', 7, 1),
(28, 'ATM0028', 7, 1),
(29, 'ATM0029', 7, 2),

-- São Caetano
(30, 'ATM0030', 9, 3),
(31, 'ATM0031', 9, 3),
(32, 'ATM0032', 9, 2),

-- Juventus-Mooca
(33, 'ATM0033', 12, 1),
(34, 'ATM0034', 12, 1),
(35, 'ATM0035', 12, 1),

-- Luz
(36, 'ATM0036', 13, 2),
(37, 'ATM0037', 13, 1),
(38, 'ATM0038', 13, 1),

-- São Caetano
(39, 'ATM0039', 9, 1);