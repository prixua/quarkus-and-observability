# Quarkus MongoDB JWT - Native Mode# Quarkus MongoDB JWT Project



Aplicação Quarkus reativa com MongoDB e autenticação JWT, compilada em modo nativo com GraalVM.Este é um projeto Quarkus com MongoDB reativo e autenticação JWT usando roles.



## 🚀 Tecnologias## Tecnologias



- **Quarkus 3.6.4** - Framework reativo- **Quarkus Framework** - Framework Java nativo para cloud

- **Java 21** - LTS- **Java 21** - Versão LTS mais recente do Java

- **MongoDB Reactive** - Banco de dados NoSQL com Panache- **Gradle** - Sistema de build

- **JWT** - Autenticação com tokens- **MongoDB Reactive com Panache** - Database NoSQL reativo

- **GraalVM Native Image** - Compilação nativa (startup ~30ms)- **JWT Authentication** - Autenticação via tokens JWT

- **Docker** - Containerização- **Security com roles** - Autorização baseada em roles (ADMIN)



## 📋 Pré-requisitos## Pré-requisitos



- Docker Desktop (Windows com Hyper-V)- Java 21

- 8GB+ RAM disponível para Docker- Gradle

- MongoDB rodando localmente na porta 27017

## ⚙️ Configuração

## Como executar

### 1. Arquivo `.env` (na raiz do projeto)

1. **Instalar o MongoDB**:

```env   ```bash

# MongoDB   # No Windows com Chocolatey

MONGO_INITDB_ROOT_USERNAME=admin   choco install mongodb

MONGO_INITDB_ROOT_PASSWORD=admin123   

MONGO_DATABASE=quarkusdb   # Ou baixar do site oficial: https://www.mongodb.com/try/download/community

   ```

# JWT

JWT_SECRET=minha_chave_secreta_jwt_para_desenvolvimento_local_256_bits_completa2. **Iniciar o MongoDB**:

   ```bash

# Credenciais da aplicação   mongod

APP_USERNAME=admin   ```

APP_PASSWORD=admin123

```3. **Configurar variáveis de ambiente**:

   - Edite o arquivo `.env` se necessário

## 🐳 Executar com Docker   - Username padrão: `admin`

   - Password padrão: `admin123`

### Build e Start (Modo Nativo)

```bash4. **Executar o projeto**:

docker-compose up -d   ```bash

```   ./gradlew quarkusDev

   ```

### Parar

```bash   No Windows:

docker-compose down   ```cmd

```   gradlew.bat quarkusDev

   ```

### Rebuild após mudanças no código

```bash## Endpoints da API

docker-compose build app-native

docker-compose up -d### 1. Login

```- **URL**: `POST /auth/login`

- **Body**:

### Ver logs  ```json

```bash  {

docker logs -f quarkus-app-native    "username": "admin",

```    "password": "admin123"

  }

## 📡 Endpoints  ```

- **Response**:

### 1. Login (POST /auth/login)  ```json

```bash  {

curl -X POST http://localhost:8080/auth/login \    "token": "eyJ0eXAiOiJKV1QiLCJhbGc...",

  -H "Content-Type: application/json" \    "message": "Login successful"

  -d '{"username":"admin","password":"admin123"}'  }

```  ```



**Resposta:**### 2. Salvar dados (Protegido - Role ADMIN)

```json- **URL**: `POST /api/data`

{- **Headers**: 

  "token": "eyJhbGciOiJIUzI1NiJ9...",  ```

  "message": "Login successful"  Authorization: Bearer {token}

}  Content-Type: application/json

```  ```

- **Body**:

### 2. Salvar Dados (POST /api/data)  ```json

```bash  {

curl -X POST http://localhost:8080/api/data \    "value": "Minha string para salvar"

  -H "Content-Type: application/json" \  }

  -H "Authorization: Bearer SEU_TOKEN_AQUI" \  ```

  -d '{"value":"Meu dado reativo"}'- **Response**:

```  ```json

  {

**Resposta:**    "id": "507f1f77bcf86cd799439011",

```json    "message": "Data saved successfully"

{  }

  "id": "673b3f4d8e...",  ```

  "message": "Data saved successfully"

}### 3. Health Check

```- **URL**: `GET /api/health`

- **Response**: `"API is running"`

### 3. Swagger UI

Abra no navegador:## Exemplo de uso com curl

```

http://localhost:8080/q/swagger-ui1. **Fazer login**:

``````bash

curl -X POST http://localhost:8080/auth/login \

## 🏗️ Estrutura do Projeto  -H "Content-Type: application/json" \

  -d '{"username":"admin","password":"admin123"}'

``````

src/main/java/com/example/

├── config/          # Configurações (JWT, segurança)2. **Usar o token para salvar dados**:

├── controller/      # Controllers REST```bash

├── dto/            # Data Transfer Objects (@RegisterForReflection)curl -X POST http://localhost:8080/api/data \

├── model/          # Entidades MongoDB  -H "Content-Type: application/json" \

├── security/       # Identity Provider customizado  -H "Authorization: Bearer SEU_TOKEN_AQUI" \

└── service/        # Lógica de negócio  -d '{"value":"Teste de string"}'

``````



## 🔧 Desenvolvimento Local (sem Docker)## Swagger UI



### Requisitos adicionaisAcesse a documentação interativa da API em: http://localhost:8080/q/swagger-ui/

- GraalVM 21 ou Mandrel 21

- Gradle 8.5+## Estrutura do projeto

- MongoDB rodando localmente (porta 27017)

```

### Build nativo localsrc/

```bash├── main/

./gradlew clean quarkusBuild -Dquarkus.package.type=native│   ├── java/com/example/

```│   │   ├── controller/          # Controllers REST

│   │   ├── service/             # Lógica de negócio

### Executar│   │   ├── model/               # Entidades do MongoDB

```bash│   │   └── dto/                 # DTOs para transferência de dados

./build/quarkus-mongodb-jwt-1.0.0-SNAPSHOT-runner│   └── resources/

```│       ├── application.properties  # Configurações

│       └── META-INF/resources/     # Chaves JWT

## 📝 Notas Importantes└── test/                           # Testes

```

### Native Image - Reflection

Classes DTO usam `@RegisterForReflection` para funcionar no modo nativo com Jackson:## Funcionalidades implementadas

```java

@RegisterForReflection✅ Autenticação JWT com usuário/senha do .env  

public class LoginResponse { ... }✅ Endpoint protegido com @RolesAllowed("ADMIN")  

```✅ Salvamento reativo no MongoDB  

✅ Retorno do ID do documento salvo  

### Performance✅ API totalmente reativa e não-bloqueante  

- **Startup**: ~30-40ms (modo nativo)✅ Swagger UI para documentação  

- **Memória**: ~50-70MB RSS✅ Health check endpoint  

- **Build time**: ~3-4 minutos

## Configuração personalizada

### Segurança

- Todos os endpoints em `/api/*` requerem autenticação JWTEdite o arquivo `.env` para alterar as credenciais:

- Token expira em 1 hora (configurável em `JwtService`)```env

- Senha armazenada com BCryptADMIN_USERNAME=admin

ADMIN_PASSWORD=admin123

## 🐛 TroubleshootingJWT_SECRET=myjwtsecret123456789012345678901234567890

```
### Docker Desktop não responde
Reinicie o serviço:
```powershell
Restart-Service com.docker.service
```

### Build falha por falta de memória
Aumente a RAM do Docker Desktop para 8GB+ nas configurações.

### Erro de serialização JSON
Verifique se a classe DTO tem `@RegisterForReflection`.

## 📄 Licença

MIT
