# Screenmatch

Projeto desenvolvido durante o **Programa Oracle Next Education (ONE)** em parceria com a Alura.

## Sobre o projeto

O **Screenmatch** é uma aplicação de linha de comando (`CommandLineRunner`) construída com Spring Boot (sem módulo web) que consome a [OMDb API](https://www.omdbapi.com/) para buscar séries, desserializar respostas JSON com Jackson e processar os dados de temporadas e episódios utilizando expressões lambda e a API de Streams do Java.

## Funcionalidades

- **Consulta à OMDb API**: realiza requisições HTTP com `java.net.http.HttpClient` (`ConsumoApi`) buscando os dados gerais da série e de cada temporada.
- **Desserialização JSON com Jackson**: converte o JSON retornado em `record`s Java (`DadosSerie`, `DadosTemporada` e `DadosEpisodio`) por meio da interface `IConverteDados` e da classe `ConverteDados` (`ObjectMapper`, `@JsonAlias`, `@JsonIgnoreProperties`).
- **Manipulação de dados com Lambdas e Streams** (`Principal`):
  - Listagem de temporadas e títulos de episódios (`forEach`, `flatMap`).
  - Ranking **Top 5 episódios** mais bem avaliados, ignorando notas `"N/A"`.
  - Conversão para a classe de domínio `Episodio`, com tratamento de nota e data de lançamento (`LocalDate`).
  - Filtro de episódios lançados a partir de um ano informado pelo usuário, com formatação de data (`dd/MM/yyyy`).
  - Cálculo da média de avaliações por temporada usando `Collectors.groupingBy` e `Collectors.averagingDouble`.
  - Geração de estatísticas gerais (`DoubleSummaryStatistics` com `Collectors.summarizingDouble`): média, maior nota, menor nota e quantidade de episódios avaliados.

## Tecnologias utilizadas

- **Java 21**
- **Spring Boot 3.3.1** (`spring-boot-starter`, `spring-boot-starter-test`)
- **Jackson Databind 2.17.1** (`jackson-databind`)
- **Maven** (com Maven Wrapper `mvnw` / `mvnw.cmd`)
- **OMDb API**

## Estrutura do projeto

```text
src/
├── main/
│   ├── java/br/com/alura/screenmatch/
│   │   ├── ScreenmatchApplication.java   # Ponto de entrada Spring Boot (CommandLineRunner)
│   │   ├── model/
│   │   │   ├── DadosSerie.java           # Record com dados principais da série
│   │   │   ├── DadosTemporada.java       # Record com número da temporada e lista de episódios
│   │   │   ├── DadosEpisodio.java        # Record com dados brutos de cada episódio
│   │   │   └── Episodio.java             # Modelo de episódio com avaliação numérica e LocalDate
│   │   ├── principal/
│   │   │   └── Principal.java            # Fluxo de interação no terminal e consultas com Streams
│   │   └── service/
│   │       ├── ConsumoApi.java           # Cliente HTTP para consumo da OMDb API
│   │       ├── IConverteDados.java       # Contrato genérico de desserialização
│   │       └── ConverteDados.java        # Implementação com Jackson ObjectMapper
│   └── resources/
│       └── application.properties        # Configurações da aplicação
└── test/
    └── java/br/com/alura/screenmatch/
        └── ScreenmatchApplicationTests.java
```

## Pré-requisitos

- **JDK 21** instalado.
- Uma chave de acesso da **OMDb API** (pode ser obtida gratuitamente em [omdbapi.com](https://www.omdbapi.com/apikey.aspx)).

## Como configurar e executar

1. **Configure a variável de ambiente `OMDB_API_KEY`** com a sua chave da OMDb API:

   **PowerShell (Windows):**
   ```powershell
   $env:OMDB_API_KEY="sua_chave_aqui"
   ```

   **Linux / macOS (Bash/Zsh):**
   ```bash
   export OMDB_API_KEY="sua_chave_aqui"
   ```

2. **Execute a aplicação** utilizando o Maven Wrapper na raiz do projeto:

   **Windows:**
   ```powershell
   .\mvnw.cmd spring-boot:run
   ```

   **Linux / macOS:**
   ```bash
   ./mvnw spring-boot:run
   ```

3. **Interaja pelo terminal**:
   - Digite o nome da série desejada quando solicitado (por exemplo, `Gilmore Girls` ou `Breaking Bad`).
   - Após a exibição das temporadas e do Top 5 episódios, informe o ano a partir do qual deseja filtrar os episódios lançados.

## Testes

Para rodar os testes automatizados (o menu interativo é desabilitado via `screenmatch.menu.enabled=false` em `ScreenmatchApplicationTests`):

```powershell
.\mvnw.cmd test
```

*(No Linux/macOS, utilize `./mvnw test`.)*