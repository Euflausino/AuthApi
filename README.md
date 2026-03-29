# Security API

Uma API RESTful desenvolvida com Spring Boot para gerenciar autenticação de usuários, registro e redefinição de senha. Utiliza JWT para autenticação, PostgreSQL para persistência de dados e Redis para armazenamento temporário de códigos de redefinição.

## Funcionalidades

- **Registro de Usuário**: Permite o registro de novos usuários com geração automática de token JWT.
- **Login**: Autenticação de usuários existentes com retorno de token JWT.
- **Redefinição de Senha**: Envio de código de verificação por e-mail e validação para alteração de senha.

## Tecnologias Utilizadas

- **Spring Boot 4.0.5**: Framework principal para desenvolvimento da aplicação.
- **Spring Security**: Para autenticação e autorização.
- **Spring Data JPA**: Para interação com o banco de dados.
- **PostgreSQL**: Banco de dados relacional.
- **Redis**: Banco de dados em memória para armazenamento de códigos temporários.
- **JWT (Java-JWT 4.5.0)**: Para geração e validação de tokens.
- **OpenFeign**: Para chamadas a serviços externos (serviço de envio de emails para recuperação de senhas).
- **Maven**: Gerenciamento de dependências e build.
- **Java 17**: Versão do Java utilizada.

## Pré-requisitos

Antes de executar a aplicação, certifique-se de ter instalado:

- Java 17 ou superior
- Maven 3.6+
- PostgreSQL
- Redis

## Instalação

1. Clone o repositório:
   ```bash
   git clone https://github.com/seu-usuario/securityApi.git
   cd securityApi
   ```

2. Instale as dependências:
   ```bash
   mvn clean install
   ```

## Configuração

A aplicação utiliza variáveis de ambiente para configurações sensíveis. Crie um arquivo `.env` ou configure as variáveis no seu sistema:

- `API_SECRET_KEY`: Chave secreta para JWT.
- `DATABASE_URL`: URL de conexão com PostgreSQL (ex: jdbc:postgresql://localhost:5432/securitydb).
- `DATABASE_USERNAME`: Usuário do banco de dados.
- `DATABASE_PASSWORD`: Senha do banco de dados.
- `REDIS_HOST`: Host do Redis (ex: localhost).
- `REDIS_PORT`: Porta do Redis (ex: 6379).

Exemplo de configuração no `application.properties` (ou via variáveis de ambiente):
```properties
api.secret.key=${API_SECRET_KEY}
spring.datasource.url=${DATABASE_URL}
spring.datasource.username=${DATABASE_USERNAME}
spring.datasource.password=${DATABASE_PASSWORD}
spring.redis.host=${REDIS_HOST}
spring.redis.port=${REDIS_PORT}
```

## Execução

Para executar a aplicação em modo de desenvolvimento:

```bash
mvn spring-boot:run
```

A aplicação estará disponível em `http://localhost:8080`.

## Endpoints da API

### Autenticação

- **POST /auth/register**
  - Descrição: Registra um novo usuário.
  - Corpo da Requisição:
    ```json
    {
      "username": "string",
      "email": "string",
      "password": "string"
    }
    ```
  - Resposta: Usuário criado com token JWT no header.

- **POST /auth/login**
  - Descrição: Faz login de um usuário.
  - Corpo da Requisição:
    ```json
    {
      "email": "string",
      "password": "string"
    }
    ```
  - Resposta: Token JWT no header.

### Redefinição de Senha

- **POST /password/send-code**
  - Descrição: Envia um código de verificação para o e-mail do usuário.
  - Parâmetros: `email` (query param).

- **POST /password/validate**
  - Descrição: Valida o código e redefine a senha.
  - Parâmetros: `code` e `newPassword` (query params).

## Testes

Para executar os testes unitários:

```bash
mvn test
```

Os testes cobrem controladores, serviços e integrações.

## Estrutura do Projeto

- `src/main/java/com/euflausino/securityapi/`: Código fonte principal.
  - `adapter/`: Camada de adaptação (in/out).
  - `application/`: Lógica de negócio e portas.
  - `config/`: Configurações de segurança e outros.
- `src/main/resources/`: Recursos estáticos e configurações.
- `src/test/`: Testes unitários.

## Contribuição

1. Faça um fork do projeto.
2. Crie uma branch para sua feature (`git checkout -b feature/nova-feature`).
3. Commit suas mudanças (`git commit -am 'Adiciona nova feature'`).
4. Push para a branch (`git push origin feature/nova-feature`).
5. Abra um Pull Request.

## Licença

Este projeto está licenciado sob a [MIT License](LICENSE).
