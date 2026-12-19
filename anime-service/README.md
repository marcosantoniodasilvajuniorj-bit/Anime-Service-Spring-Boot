# Anime Service

API REST para cadastro, consulta, atualização e remoção de animes. O projeto foi organizado em camadas para demonstrar práticas comuns de desenvolvimento back-end com Java e Spring Boot.

## Tecnologias

- Java 21
- Spring Boot 4.2.0
- Spring MVC (API REST)
- Spring Data JPA / Hibernate
- MySQL 8.4
- Bean Validation
- Maven
- JUnit 5 e Mockito

## Funcionalidades

- Cadastro de animes.
- Listagem paginada e ordenável.
- Consulta por ID.
- Busca por parte do nome, sem diferenciar maiúsculas e minúsculas.
- Atualização e exclusão.
- Validação dos dados recebidos.
- Bloqueio de nomes duplicados.
- Respostas padronizadas para erros comuns.
- Testes unitários do serviço e do mapeador.

## Requisitos

- JDK 21 ou superior.
- Maven 3.6.3 ou superior.
- Docker com Docker Compose, ou uma instalação local do MySQL 8.4.

## Como executar

### 1. Iniciar o MySQL com Docker

Na pasta raiz do projeto, execute:

```bash
docker compose up -d
```

O banco `anime_service` será criado com usuário `root` e senha `root` para execução local.

### 2. Abrir o projeto

Abra a pasta que contém o `pom.xml` no IntelliJ IDEA ou no NetBeans. Aguarde o Maven baixar as dependências e atualizar o projeto.

### 3. Executar os testes

```bash
mvn clean test
```

### 4. Iniciar a API

```bash
mvn spring-boot:run
```

A API ficará disponível em `http://localhost:8080`.

Também é possível executar a classe `AnimeServiceApplication` diretamente pela IDE.

## Configuração do banco

As configurações ficam em `src/main/resources/application.properties`. É possível substituir os valores padrão por variáveis de ambiente:

| Variável | Padrão local |
|---|---|
| `DB_URL` | `jdbc:mysql://localhost:3306/anime_service?...` |
| `DB_USERNAME` | `root` |
| `DB_PASSWORD` | `root` |
| `DDL_AUTO` | `update` |
| `SERVER_PORT` | `8080` |

Para um ambiente compartilhado ou de produção, configure credenciais próprias e use uma estratégia de migração de banco de dados em vez de depender de `ddl-auto=update`.

## Endpoints

Base URL: `http://localhost:8080/api/animes`

| Método | Endpoint | Descrição | Resposta esperada |
|---|---|---|---|
| GET | `/api/animes` | Lista os animes com paginação | 200 |
| GET | `/api/animes/{id}` | Busca um anime pelo ID | 200 ou 404 |
| GET | `/api/animes/search?name=naruto` | Busca pelo nome | 200 |
| POST | `/api/animes` | Cadastra um anime | 201 ou 400/409 |
| PUT | `/api/animes/{id}` | Atualiza um anime | 200 ou 400/404/409 |
| DELETE | `/api/animes/{id}` | Exclui um anime | 204 ou 404 |

A listagem aceita parâmetros de paginação e ordenação, por exemplo:

```text
GET /api/animes?page=0&size=10&sort=name,asc
```

## Exemplo de cadastro

Envie um `POST` para `/api/animes` com o corpo:

```json
{
  "name": "Fullmetal Alchemist: Brotherhood",
  "genre": "Aventura e fantasia",
  "releaseYear": 2009,
  "studio": "Bones",
  "episodes": 64,
  "synopsis": "Dois irmãos procuram a pedra filosofal para recuperar seus corpos."
}
```

Exemplo de resposta:

```json
{
  "id": 1,
  "name": "Fullmetal Alchemist: Brotherhood",
  "genre": "Aventura e fantasia",
  "releaseYear": 2009,
  "studio": "Bones",
  "episodes": 64,
  "synopsis": "Dois irmãos procuram a pedra filosofal para recuperar seus corpos."
}
```

O arquivo `anime-service.http` contém chamadas prontas para testar todos os endpoints pelo cliente HTTP do IntelliJ ou por uma extensão compatível.

## Organização do código

```text
src/main/java/br/com/animeservice/
├── AnimeServiceApplication.java
├── controller/
│   └── AnimeController.java
├── dto/
│   ├── AnimeRequestDTO.java
│   └── AnimeResponseDTO.java
├── entity/
│   └── Anime.java
├── exception/
│   ├── BusinessException.java
│   ├── GlobalExceptionHandler.java
│   └── ResourceNotFoundException.java
├── mapper/
│   └── AnimeMapper.java
├── repository/
│   └── AnimeRepository.java
└── service/
    └── AnimeService.java
```

- **Controller:** recebe requisições HTTP e define os códigos de resposta.
- **DTOs:** controlam os dados recebidos e enviados pela API.
- **Entity:** representa a tabela `animes` no banco de dados.
- **Mapper:** converte DTOs em entidades e entidades em DTOs.
- **Repository:** concentra o acesso ao banco com Spring Data JPA.
- **Service:** contém as regras de negócio.
- **Exception:** concentra o tratamento de erros.

## Descrição 

**Anime Service | API REST com Spring Boot**  
Desenvolvimento de API REST para gerenciamento de animes utilizando Java, Spring Boot, Spring Data JPA e MySQL. Implementação de operações CRUD, DTOs, mapeamento de objetos, validação de dados, paginação, tratamento global de exceções e testes unitários com JUnit e Mockito.
