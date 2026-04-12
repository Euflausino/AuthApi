# Security API - Microsserviço de Autenticação e Autorização

Um microsserviço robusto de autenticação e autorização construído com Spring Boot e JWT, permitindo autenticação centralizada entre múltiplos microsserviços.

## 🎯 Visão Geral

Este projeto implementa um microsserviço de autenticação que:
- Emite tokens JWT seguros
- Valida tokens de forma centralizada
- Fornece endpoints para outros microsserviços validarem tokens
- Permite autenticação distribuída em arquitetura de microsserviços

## 🚀 Características

- ✅ Autenticação com JWT
- ✅ Controle de Roles e Permissions
- ✅ Validação de tokens para outros microsserviços
- ✅ Integração com Feign Client para comunicação entre microsserviços
- ✅ SecurityFilter reutilizável
- ✅ Testes unitários completos
- ✅ Suporte a Redis para cache
- ✅ Integração com PostgreSQL

## 📋 Tecnologias

- **Framework**: Spring Boot 4.0.5
- **Java**: 17+
- **Autenticação**: JWT (Auth0)
- **Banco de Dados**: PostgreSQL
- **Cache**: Redis
- **Comunicação entre Microsserviços**: Feign Client
- **Testes**: JUnit 5, Mockito, AssertJ

## 🔧 Instalação

### Pré-requisitos
- Java 17+
- Maven 3.8+
- PostgreSQL 12+
- Redis (opcional, para cache)

### Clonar e Configurar

```bash
git clone https://github.com/seu-usuario/securityApi.git
cd securityApi

# Configurar application.properties
cp src/main/resources/application.properties.example src/main/resources/application.properties
```

### application.properties

```properties
# Spring
spring.application.name=security-api

# Database
spring.datasource.url=jdbc:postgresql://localhost:5432/security_db
spring.datasource.username=postgres
spring.datasource.password=seu_password
spring.jpa.hibernate.ddl-auto=update
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect

# JWT Secret
app.jwt.secret=sua_chave_secreta_muito_comprida_e_complexa

# Redis
spring.data.redis.host=localhost
spring.data.redis.port=6379

# Server
server.port=8080
```

## 📡 Endpoints da API

### Autenticação

#### Register
```http
POST /auth/register
Content-Type: application/json

{
  "email": "user@example.com",
  "password": "senha_segura",
  "name": "João Silva"
}
```

**Response (201 Created):**
```json
{
  "id": "123",
  "email": "user@example.com",
  "name": "João Silva",
  "roles": ["ROLE_USER"]
}
```

Header: `Authorization: Bearer {jwt_token}`

#### Login
```http
POST /auth/login
Content-Type: application/json

{
  "email": "user@example.com",
  "password": "senha_segura"
}
```

**Response (200 OK):**
Header: `Authorization: Bearer {jwt_token}`

### Validação de Token (Para Outros Microsserviços)

#### Validar Token com Dados Completos
```http
POST /token-validation/validate?token={jwt_token}
```

**Response (200 OK):**
```json
{
  "valid": true,
  "userId": "123",
  "email": "user@example.com",
  "roles": ["ROLE_USER", "ROLE_ADMIN"],
  "message": "Token válido"
}
```

#### Verificação Rápida de Token
```http
POST /token-validation/is-valid?token={jwt_token}
```

**Response (200 OK):**
```json
true
```

## 🔌 Integrando em Outro Microsserviço

### 1. Adicione as Dependências

```xml
<dependency>
    <groupId>org.springframework.cloud</groupId>
    <artifactId>spring-cloud-starter-openfeign</artifactId>
</dependency>
```

### 2. Copie os Arquivos Necessários

Copie para seu projeto:
- `TokenValidationResponseDTO.java`
- `TokenValidationFeignClient.java` 
- `RemoteSecurityFilter.java`

### 3. Configure o application.properties

```properties
# URL do Security API
security-api.url=http://localhost:8080

# Ou em ambiente de produção
security-api.url=https://security-api.seu-dominio.com
```

### 4. Ative o Feign no Spring Boot

```java
@SpringBootApplication
@EnableFeignClients
public class YourMicroserviceApplication {
    public static void main(String[] args) {
        SpringApplication.run(YourMicroserviceApplication.class, args);
    }
}
```

### 5. O RemoteSecurityFilter Será Ativado Automaticamente

O filter será aplicado a todas as requisições, validando o token JWT automaticamente.

### Exemplo de Uso em um Controller

```java
@RestController
@RequestMapping("/api/products")
public class ProductController {

    @GetMapping
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<List<Product>> getProducts() {
        // O usuário já está autenticado via RemoteSecurityFilter
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = (String) auth.getPrincipal();
        
        return ResponseEntity.ok().body(products);
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        // Apenas usuários com role ADMIN podem acessar
        return ResponseEntity.status(HttpStatus.CREATED).body(product);
    }
}
```

## 🧪 Testes

### Executar Todos os Testes
```bash
mvn test
```

### Executar Teste Específico
```bash
mvn test -Dtest=TokenValidationControllerTest
```

### Cobertura de Testes
```bash
mvn test jacoco:report
```

## 📊 Fluxo de Autenticação em Microsserviços

```
┌─────────────────────────────────────────────────────────────┐
│                    Cliente / Frontend                        │
└────────────────────┬────────────────────────────────────────┘
                     │
                     │ 1. Login/Register
                     ▼
          ┌──────────────────────┐
          │   Security API       │
          │  (Este Projeto)      │
          │                      │
          │ ✓ Emite JWT Token    │
          └──────┬───────────────┘
                 │
        2. Retorna Token
                 │
                 ▼
    ┌────────────────────────────┐
    │   Microsserviço A          │
    │                            │
    │ 3. Envio de requisição     │
    │    com token no header     │
    │    Authorization: Bearer X │
    │                            │
    │ 4. RemoteSecurityFilter    │
    │    valida token chamando   │
    │    /token-validation/*     │
    │                            │
    │ 5. Se válido, continua     │
    │    com a requisição        │
    └────────┬───────────────────┘
             │
      6. Valida no
         Security API
             │
             ▼
    ┌──────────────────────┐
    │   Security API       │
    │   Retorna dados do   │
    │   usuário e roles    │
    └──────────────────────┘
```

## 🔐 Segurança

- **Tokens JWT** assinados com HMAC256
- **Expiração de tokens** configurável (padrão: 2 horas)
- **Validação de issuer** para garantir origem
- **Proteção contra CORS**
- **Senhas criptografadas** com BCrypt
- **Validação de entrada** em todos os endpoints

## 📝 Estrutura do Projeto

```
src/main/java/com/euflausino/securityapi/
├── adapter/
│   ├── in/
│   │   ├── AuthController.java
│   │   ├── TokenValidationController.java  ⭐ Novo
│   │   ├── dto/
│   │   │   ├── TokenValidationResponseDTO.java  ⭐ Novo
│   │   │   └── ...
│   │   └── ...
│   └── out/
│       ├── database/
│       └── feign/
│           ├── TokenValidationFeignClient.java  ⭐ Novo
│           └── RemoteSecurityFilter.java  ⭐ Novo
├── application/
│   ├── service/
│   │   └── TokenService.java
│   ├── entity/
│   ├── ports/
│   └── ...
├── config/
│   ├── security/
│   │   └── SecurityFilter.java
│   └── ...
└── SecurityApiApplication.java

src/test/java/com/euflausino/securityapi/
├── adapter/
│   ├── in/
│   │   └── TokenValidationControllerTest.java  ⭐ Novo
│   └── out/
│       └── feign/
│           └── RemoteSecurityFilterTest.java  ⭐ Novo
└── ...
```

## 🐛 Troubleshooting

### "Token inválido"
- Verifique se a chave secreta `app.jwt.secret` é a mesma em todos os microsserviços
- Confirme se o token não expirou

### "Falha ao conectar ao Security API"
- Verifique se a URL em `security-api.url` está correta
- Confirme se o Security API está rodando
- Verifique conectividade de rede entre microsserviços

### "Usuário não encontrado"
- Verifique se o usuário existe no banco de dados
- Confirme se o token foi emitido para um usuário válido

## 🤝 Contribuindo

1. Fork o projeto
2. Crie uma branch para sua feature (`git checkout -b feature/AmazingFeature`)
3. Commit suas mudanças (`git commit -m 'Add some AmazingFeature'`)
4. Push para a branch (`git push origin feature/AmazingFeature`)
5. Abra um Pull Request

## 📄 Licença

Este projeto está sob a licença MIT. Veja o arquivo LICENSE para mais detalhes.

## 👤 Autor

Bruno Euflausino - [@seu-github](https://github.com/seu-usuario)

## 🔗 Links Úteis

- [Spring Security Documentation](https://spring.io/projects/spring-security)
- [JWT.io](https://jwt.io/)
- [Spring Cloud OpenFeign](https://spring.io/projects/spring-cloud-openfeign)
- [Arquitetura de Microsserviços](https://martinfowler.com/microservices/)

---

**Desenvolvido com ❤️ por Bruno Euflausino**

