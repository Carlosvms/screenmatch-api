# Screenmatch API

Aplicação desenvolvida durante o programa Oracle Next Education (ONE), em parceria com a Alura. O projeto usa Spring Boot para consultar e apresentar informações de séries e episódios armazenadas em um banco PostgreSQL.

## Funcionalidades

- Consulta séries armazenadas, por ID, categoria, avaliação e lançamentos recentes.
- Lista os episódios de uma série ou de uma temporada específica.
- Persiste séries e episódios com Spring Data JPA.
- Integração com a OMDb API e tradução de sinopses com a API do Google Gemini no fluxo de cadastro legado.

> A aplicação principal expõe atualmente uma API somente de leitura (`GET`). O antigo menu de terminal está desativado; não há uma rota HTTP para cadastrar séries ou episódios.

## Tecnologias

- Java 17
- Spring Boot 3.1.1 e Spring Web
- Spring Data JPA / Hibernate
- PostgreSQL
- Maven Wrapper
- OMDb API e Google Gemini

## Requisitos

- JDK 17
- PostgreSQL em execução
- Chaves da OMDb e do Gemini

## Configuração

Crie no PostgreSQL o banco `alura_series` e configure as variáveis de ambiente usadas em `src/main/resources/application.properties`:

| Variável | Padrão / obrigatória | Descrição |
| --- | --- | --- |
| `DB_HOST` | `localhost` | Host do PostgreSQL |
| `DB_NAME` | `alura_series` | Nome do banco |
| `DB_USER` | `postgres` | Usuário do banco |
| `DB_PASSWORD` | Obrigatória | Senha do usuário do banco |
| `OMDB_API_KEY` | Fluxo legado | Chave da [OMDb API](https://www.omdbapi.com/apikey.aspx) |
| `GEMINI_API_KEY` | Opcional | Chave da API do Gemini para traduzir sinopses; também aceita `GOOGLE_API_KEY` |

O arquivo `.env.example` contém um exemplo dessas configurações, mas não é carregado automaticamente pela aplicação. Defina as variáveis no terminal ou na configuração de execução da sua IDE. Não coloque chaves reais no repositório.

**PowerShell (Windows):**

```powershell
$env:DB_PASSWORD="sua_senha"
$env:OMDB_API_KEY="sua_chave_omdb"
$env:GEMINI_API_KEY="sua_chave_gemini"
```

**Linux / macOS (Bash/Zsh):**

```bash
export DB_PASSWORD="sua_senha"
export OMDB_API_KEY="sua_chave_omdb"
export GEMINI_API_KEY="sua_chave_gemini"
```

## Executar

Na raiz do projeto:

**Windows:**

```powershell
.\mvnw.cmd spring-boot:run
```

**Linux / macOS:**

```bash
./mvnw spring-boot:run
```

A API fica disponível por padrão em `http://localhost:8080`. Como os endpoints consultam os dados existentes no PostgreSQL, as respostas dependem de séries e episódios já cadastrados.

## Endpoints

| Método | Rota | Descrição |
| --- | --- | --- |
| `GET` | `/series` | Lista todas as séries |
| `GET` | `/series/top5` | Lista as cinco séries com melhor avaliação |
| `GET` | `/series/lancamentos` | Lista até cinco séries com episódios mais recentes |
| `GET` | `/series/{id}` | Busca uma série pelo ID |
| `GET` | `/series/{id}/temporadas/todas` | Lista os episódios de todas as temporadas da série |
| `GET` | `/series/{id}/temporadas/{numero}` | Lista os episódios de uma temporada |
| `GET` | `/series/categoria/{nomeGenero}` | Filtra séries por gênero |

Exemplo:

```text
GET http://localhost:8080/series
GET http://localhost:8080/series/categoria/Drama
```

## Testes

Com o PostgreSQL configurado e as variáveis de banco definidas, execute:

```powershell
.\mvnw.cmd test
```

No Linux/macOS, use `./mvnw test`.