# API de Jogos e Desenvolvedoras

Projeto Kotlin Multiplatform com API REST de gerenciamento de jogos e desenvolvedoras, desenvolvido como atividade acadêmica.

## Estrutura do Projeto
```
KMP-KTOR/
├── composeApp/          # UI Compose Multiplatform (Android + Desktop JVM)
├── server/              # API REST Ktor (Netty, porta 8080)
│   └── src/main/
│       ├── kotlin/com/meuprojeto/
│       │   ├── Application.kt          # Ponto de entrada do servidor
│       │   ├── plugins/
│       │   │   ├── Databases.kt        # HikariCP + Exposed + Flyway
│       │   │   ├── Routing.kt          # Registro das rotas
│       │   │   └── Swagger.kt          # Swagger UI (/swagger)
│       │   ├── routes/
│       │   │   ├── DeveloperRoutes.kt  # CRUD de desenvolvedoras
│       │   │   └── GameRoutes.kt       # CRUD de jogos
│       │   └── repository/
│       │       ├── DeveloperRepository.kt
│       │       └── GameRepository.kt
│       └── resources/
│           ├── db/migration/           # Migrações Flyway (SQL)
│           └── openapi/                # Spec OpenAPI (YAML)
├── shared/              # Modelos e lógica compartilhada entre módulos
│   └── src/commonMain/kotlin/com/meuprojeto/
│       └── models/
│           ├── Developer.kt
│           └── Game.kt
├── docker-compose.yml   # PostgreSQL via Docker
└── .env.example         # Template de variáveis de ambiente
```
## Pré-requisitos

- **JDK 21** (JetBrains Runtime recomendado)
- **Docker** e **Docker Compose**
- **Android Studio** ou **IntelliJ IDEA** (opcional, para desenvolvimento)

## Configuração do Ambiente

### 1. Variáveis de ambiente

Copie o arquivo de exemplo e preencha com os valores do seu ambiente:

```bash
cp .env.example .env
```

> O arquivo `.env` deve ficar na **raiz do projeto** (mesmo nível que `docker-compose.yml`).

### 2. Banco de dados

Suba o PostgreSQL com Docker Compose:

```bash
docker compose up -d
```

Para verificar se o container está rodando:

```bash
docker compose ps
```

Para parar:

```bash
docker compose down
```

> As migrações (criação de tabelas e dados iniciais) são executadas automaticamente pelo **Flyway** na inicialização do servidor.

## Rodando o Servidor

```bash
# macOS / Linux
./gradlew :server:run

# Windows
.\gradlew.bat :server:run
```

O servidor inicia na porta **8080**. Na primeira execução, o Flyway aplica automaticamente:

- `V1__create_tables.sql` — cria as tabelas `developers` e `games`
- `V2__seed_data.sql` — insere dados iniciais de exemplo

## Swagger UI

Com o servidor rodando, acesse:
http://localhost:8080/swagger

A interface permite visualizar e testar todos os endpoints diretamente no navegador usando o botão **"Try it out"**.

## Endpoints da API

### Desenvolvedoras

| Método | Rota | Descrição |
|--------|------|-----------|
| GET | `/developers` | Lista todas as desenvolvedoras |
| GET | `/developers?name=x` | Busca desenvolvedoras pelo nome |
| GET | `/developers/{id}` | Busca desenvolvedora por ID |
| POST | `/developers` | Cria uma desenvolvedora |
| PUT | `/developers/{id}` | Atualiza uma desenvolvedora |
| DELETE | `/developers/{id}` | Remove uma desenvolvedora |

**Exemplo — criar desenvolvedora:**
```bash
curl -X POST http://localhost:8080/developers \
  -H "Content-Type: application/json" \
  -d '{"name": "Nintendo", "country": "Japão"}'
```

**Exemplo — listar desenvolvedoras:**
```bash
curl http://localhost:8080/developers
```

**Exemplo — buscar por nome:**
```bash
curl http://localhost:8080/developers?name=Nintendo
```

### Jogos

| Método | Rota | Descrição |
|--------|------|-----------|
| GET | `/games` | Lista todos os jogos |
| GET | `/games?title=x` | Busca jogos pelo título |
| GET | `/games/{id}` | Busca jogo por ID |
| POST | `/games` | Cria um jogo |
| PUT | `/games/{id}` | Atualiza um jogo |
| DELETE | `/games/{id}` | Remove um jogo |

**Exemplo — criar jogo:**
```bash
curl -X POST http://localhost:8080/games \
  -H "Content-Type: application/json" \
  -d '{"title": "The Legend of Zelda", "genre": "Action-Adventure", "developerId": 1}'
```

**Exemplo — listar jogos:**
```bash
curl http://localhost:8080/games
```

**Exemplo — buscar por título:**
```bash
curl http://localhost:8080/games?title=Zelda
```

### Schemas

**Developer**
```json
{
  "id": 1,
  "name": "Nintendo",
  "country": "Japão"
}
```

**Game**
```json
{
  "id": 1,
  "title": "The Legend of Zelda",
  "genre": "Action-Adventure",
  "developerId": 1
}
```

> Ao criar/atualizar, o campo `id` é ignorado — o banco gera automaticamente.

## Rodando os Testes

```bash
# Todos os módulos
./gradlew test

# Apenas o servidor
./gradlew :server:test

# Apenas o shared
./gradlew :shared:test
```

## Outros Módulos

### App Android

```bash
./gradlew :composeApp:assembleDebug
```

### App Desktop (JVM)

```bash
./gradlew :composeApp:run
```

## Versões Principais

| Tecnologia | Versão |
|------------|--------|
| Kotlin | 2.3.20 |
| Ktor | 3.4.1 |
| Exposed (ORM) | 0.61.0 |
| Flyway | 11.8.1 |
| Compose Multiplatform | 1.10.3 |
| PostgreSQL (JDBC) | 42.7.5 |
| HikariCP | 6.3.0 |
| Android compileSdk | 36 |

## Tecnologias Utilizadas

- **Ktor** — framework HTTP para o servidor
- **Exposed** — ORM Kotlin para acesso ao banco de dados
- **Flyway** — gerenciamento de migrações do banco
- **HikariCP** — pool de conexões
- **PostgreSQL** — banco de dados relacional
- **dotenv-kotlin** — leitura de variáveis do arquivo `.env`
- **kotlinx.serialization** — serialização JSON
- **Swagger UI / OpenAPI** — documentação interativa da API
- **Docker Compose** — provisionamento do banco de dados