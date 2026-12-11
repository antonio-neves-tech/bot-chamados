Aplicação desenvolvida em Java para auxiliar na abertura e formatação de chamados técnicos relacionados a equipamentos ATM (caixas de autoatendimento).

O sistema permite selecionar uma estação, identificar um equipamento e escolher o problema apresentado. A partir dessas informações, gera um relatório técnico que pode ser utilizado no atendimento.

A aplicação possui duas interfaces: **terminal (Console)** e **Telegram**.

## Demonstração 
![Demonstração do Bot de Chamados](assets/apresentacao-do-bot-chamados.png)

## Funcionalidades

- Listagem e seleção de estações.
- Consulta dos ATMs vinculados a cada estação.
- Identificação do modelo do equipamento.
- Exibição dos problemas disponíveis conforme o modelo da ATM.
- Identificação de problemas que exigem escalonamento.
- Geração e formatação de relatórios técnicos.
- Integração com o Telegram por meio de bot e botões interativos.
- Acesso aos dados de estações, equipamentos e problemas por meio de banco de dados MariaDB.

## Fluxo da aplicação

O processo de abertura de um chamado segue esta sequência:

1. Seleção da estação.
2. Seleção de uma ATM disponível naquela estação.
3. Apresentação dos problemas compatíveis com o modelo do equipamento.
4. Seleção do problema identificado.
5. Geração do relatório técnico.

No Telegram, as etapas são realizadas por meio de botões interativos. No console, a interação ocorre pelo terminal.

## Tecnologias utilizadas

| Tecnologia | Utilização |
|---|---|
| Java 25 | Linguagem principal |
| Maven | Gerenciamento de dependências e build |
| JDBC | Comunicação com o banco de dados |
| MariaDB | Armazenamento dos dados de referência |
| Telegram Bot API | Interface de interação via Telegram |
| JUnit 4 | Testes |

### Bibliotecas principais

- TelegramBots 10.3.0
- MariaDB Java Client 3.5.6
- JUnit 4.11

## Organização do projeto

```text
bot-chamados/
├── Database/
│   ├── Schema.sql
│   └── Dados_Iniciais.sql
├── src/
│   ├── main/
│   │   └── java/br/com/botchamados/
│   │       ├── App.java
│   │       ├── AtmsDAO.java
│   │       ├── Conexao.java
│   │       ├── EstacaoDAO.java
│   │       ├── ProblemasDAO.java
│   │       ├── model/
│   │       ├── service/
│   │       ├── telegram/
│   │       └── ui/
│   └── test/
│       └── java/br/com/botchamados/
│           └── AppTest.java
├── .gitignore
└── pom.xml
```

### Arquitetura

O projeto está organizado em pacotes com responsabilidades distintas:

- **model:** classes que representam as entidades do sistema, como ATM, Estação, ModeloATM, Problema e Chamado.
- **DAO:** classes responsáveis pelo acesso e consulta aos dados no MariaDB.
- **service:** concentra regras de negócio e operações relacionadas à criação e formatação dos chamados.
- **telegram:** implementação da integração com o Telegram.
- **ui:** interface de interação pelo console.

## Banco de dados

O projeto utiliza MariaDB para armazenar os dados de referência da aplicação.

O banco contém as seguintes tabelas:

- `estacoes`: cadastro das estações.
- `atms`: equipamentos vinculados às estações.
- `modelos_atms`: modelos de equipamentos.
- `problemas`: catálogo de problemas técnicos.
- `modelo_problema`: associação entre modelos de ATM e problemas disponíveis.

Os scripts SQL estão no diretório `Database/`:

- `Schema.sql`: criação das tabelas e relacionamentos.
- `Dados_Iniciais.sql`: inserção dos dados iniciais utilizados pela aplicação.

**Observação:** o banco `bot_chamados` precisa ser criado previamente. O script `Schema.sql` não cria o banco de dados.

Os números de ATM presentes nos dados iniciais são fictícios e utilizados para demonstração.

## Pré-requisitos

Antes de executar o projeto, é necessário possuir:

- JDK 25 ou superior.
- Maven.
- MariaDB Server.
- Um bot criado no Telegram, caso deseje utilizar a interface Telegram.

## Configuração e instalação

### 1. Clonar o repositório

```bash
git clone https://github.com/antonio-neves-tech/bot-chamados.git
cd bot-chamados
```

### 2. Criar o banco de dados

Acesse o MariaDB e execute:

```sql
CREATE DATABASE bot_chamados
CHARACTER SET utf8mb4
COLLATE utf8mb4_general_ci;
```

### 3. Criar o usuário da aplicação

Exemplo de configuração:

```sql
CREATE USER 'bot_app'@'localhost'
IDENTIFIED BY 'SUA_SENHA';

GRANT ALL PRIVILEGES ON bot_chamados.*
TO 'bot_app'@'localhost';

FLUSH PRIVILEGES;
```

Substitua `SUA_SENHA` por uma senha de sua escolha.

### 4. Executar os scripts SQL

Na raiz do projeto, execute:

```bash
mysql -u root -p bot_chamados < Database/Schema.sql
```

Depois, importe os dados iniciais:

```bash
mysql -u root -p bot_chamados < Database/Dados_Iniciais.sql
```

### 5. Configurar a variável de ambiente do banco

A aplicação utiliza a variável `BOT_DB_PASSWORD` para obter a senha do usuário do banco.

No Linux:

```bash
export BOT_DB_PASSWORD='SUA_SENHA'
```

A conexão utiliza as seguintes configurações:

| Parâmetro | Valor |
|---|---|
| Host | localhost |
| Porta | 3306 |
| Banco | bot_chamados |
| Usuário | bot_app |
| Senha | Variável `BOT_DB_PASSWORD` |

### 6. Configurar o Telegram

Para utilizar a integração com Telegram:

1. Crie um bot por meio do [BotFather](https://t.me/BotFather).
2. Obtenha o token de acesso.
3. Configure a variável de ambiente:

```bash
export BOT_TELEGRAM_TOKEN='SEU_TOKEN_DO_TELEGRAM'
```

**Importante:** nunca compartilhe ou publique seu token do Telegram ou a senha do banco de dados.

## Executando a aplicação

Na raiz do projeto, utilize os comandos abaixo.

### Interface Console

```bash
mvn exec:java
```

### Interface Telegram

```bash
mvn exec:java -Dexec.args="telegram"
```

### Compilação

```bash
mvn clean compile
```

### Execução dos testes

```bash
mvn test
```

### Geração do pacote

```bash
mvn clean package
```

## Melhorias futuras

- Persistência dos chamados no banco de dados.
- Histórico e consulta de chamados registrados.
- Aprimoramento do fluxo de interação no Telegram.
- Inclusão de novas funcionalidades de acompanhamento e gerenciamento.

## Autor

**Antonio Neves**

Projeto desenvolvido como parte dos estudos práticos em Java, com foco em programação orientada a objetos, acesso a banco de dados, integração com APIs e desenvolvimento de aplicações.

[GitHub](https://github.com/antonio-neves-tech)
:::