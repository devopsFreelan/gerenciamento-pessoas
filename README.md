# Gerenciamento de Pessoas

Este é um sistema de gerenciamento de pessoas desenvolvido em Spring Boot. Ele fornece uma API REST para operações CRUD (Criar, Ler, Atualizar, Deletar) de pessoas.

## Funcionalidades

- Listar todas as pessoas
- Buscar pessoa por ID
- Criar nova pessoa
- Atualizar pessoa existente
- Deletar pessoa

## Tecnologias Utilizadas

- Java 17
- Spring Boot 3.2.0
- Spring Data JPA
- H2 Database (em memória)
- Maven

## Estrutura do Projeto

```
src/
├── main/
│   ├── java/com/seuusuario/gerenciamento/
│   │   ├── controller/PessoaController.java
│   │   ├── service/PessoaService.java
│   │   ├── repository/PessoaRepository.java
│   │   ├── model/Pessoa.java
│   │   ├── dto/PessoaDTO.java
│   │   ├── mapper/PessoaMapper.java
│   │   └── exception/PessoaNotFoundException.java
│   └── resources/application.properties
└── test/java/com/seuusuario/gerenciamento/PessoaServiceTest.java
```

## Como Executar

1. Certifique-se de ter o Java 17 e Maven instalados.
2. Clone o repositório.
3. Navegue até o diretório do projeto.
4. Execute `mvn spring-boot:run`.

O servidor será iniciado na porta 8080.

## Endpoints da API

- `GET /api/pessoas` - Lista todas as pessoas
- `GET /api/pessoas/{id}` - Busca pessoa por ID
- `POST /api/pessoas` - Cria nova pessoa
- `PUT /api/pessoas/{id}` - Atualiza pessoa
- `DELETE /api/pessoas/{id}` - Deleta pessoa

## Exemplo de Uso

### Criar Pessoa
```json
POST /api/pessoas
{
  "nome": "João Silva",
  "email": "joao.silva@example.com"
}
```

### Atualizar Pessoa
```json
PUT /api/pessoas/1
{
  "nome": "João Silva Atualizado",
  "email": "joao.atualizado@example.com"
}
```

## Banco de Dados

O projeto utiliza H2 em memória. Para acessar o console H2, visite `http://localhost:8080/h2-console` após iniciar a aplicação.

## Testes

Para executar os testes, use `mvn test`.
