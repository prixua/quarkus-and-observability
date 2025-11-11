# Quarkus MongoDB JWT - Native Mode# Quarkus MongoDB JWT - Native Mode# Quarkus MongoDB JWT Project



Aplicação Quarkus reativa com MongoDB e autenticação JWT, compilada em modo nativo com GraalVM, incluindo monitoramento completo com Prometheus, Grafana e Loki.



## 🚀 TecnologiasAplicação Quarkus reativa com MongoDB e autenticação JWT, compilada em modo nativo com GraalVM.Este é um projeto Quarkus com MongoDB reativo e autenticação JWT usando roles.



- **Quarkus 3.6.4** - Framework reativo Java para cloud native

- **Java 21** - LTS

- **MongoDB Reactive** - Banco de dados NoSQL com Panache## 🚀 Tecnologias## Tecnologias

- **JWT** - Autenticação com tokens e roles

- **GraalVM Native Image** - Compilação nativa (startup ~30-160ms)

- **Docker & Docker Compose** - Containerização

- **Prometheus** - Coleta de métricas- **Quarkus 3.6.4** - Framework reativo- **Quarkus Framework** - Framework Java nativo para cloud

- **Grafana** - Visualização de métricas e logs

- **Loki** - Agregação de logs- **Java 21** - LTS- **Java 21** - Versão LTS mais recente do Java

- **Promtail** - Coleta de logs dos containers

- **MongoDB Reactive** - Banco de dados NoSQL com Panache- **Gradle** - Sistema de build

## 📋 Recursos da Aplicação

- **JWT** - Autenticação com tokens- **MongoDB Reactive com Panache** - Database NoSQL reativo

### Autenticação e Segurança

- ✅ Login com JWT (endpoint público)- **GraalVM Native Image** - Compilação nativa (startup ~30ms)- **JWT Authentication** - Autenticação via tokens JWT

- ✅ Autenticação baseada em tokens

- ✅ Autorização com roles (ADMIN)- **Docker** - Containerização- **Security com roles** - Autorização baseada em roles (ADMIN)

- ✅ Endpoints protegidos e públicos



### API RESTful

- ✅ Health check público (`/health`)## 📋 Pré-requisitos## Pré-requisitos

- ✅ Autenticação (`/auth/login`)

- ✅ CRUD de dados com MongoDB

- ✅ Listagem paginada com ordenação customizável

- ✅ Validação de requisições- Docker Desktop (Windows com Hyper-V)- Java 21



### Monitoramento e Observabilidade- 8GB+ RAM disponível para Docker- Gradle

- ✅ Métricas HTTP (requests, latência, status codes)

- ✅ Métricas JVM (memória, threads, GC)- MongoDB rodando localmente na porta 27017

- ✅ Métricas MongoDB (operações, latência)

- ✅ Dashboards Grafana pré-configurados## ⚙️ Configuração

- ✅ Logs em tempo real com Loki

- ✅ Agregação e visualização de logs## Como executar



## 📦 Pré-requisitos### 1. Arquivo `.env` (na raiz do projeto)



- **Docker Desktop** (Windows com Hyper-V)1. **Instalar o MongoDB**:

- **8GB+ RAM** disponível para Docker

- **Git** (para clonar o repositório)```env   ```bash



## ⚙️ Configuração# MongoDB   # No Windows com Chocolatey



### Arquivo `.env` (na raiz do projeto)MONGO_INITDB_ROOT_USERNAME=admin   choco install mongodb



```envMONGO_INITDB_ROOT_PASSWORD=admin123   

# MongoDB

MONGO_INITDB_ROOT_USERNAME=adminMONGO_DATABASE=quarkusdb   # Ou baixar do site oficial: https://www.mongodb.com/try/download/community

MONGO_INITDB_ROOT_PASSWORD=admin123

MONGO_DATABASE=quarkusdb   ```



# JWT# JWT

JWT_SECRET=minha_chave_secreta_jwt_para_desenvolvimento_local_256_bits_completa

JWT_SECRET=minha_chave_secreta_jwt_para_desenvolvimento_local_256_bits_completa2. **Iniciar o MongoDB**:

# Credenciais da aplicação

ADMIN_USERNAME=admin   ```bash

ADMIN_PASSWORD=admin123

```# Credenciais da aplicação   mongod



## 🐳 Executar com DockerAPP_USERNAME=admin   ```



### Contexto do DockerAPP_PASSWORD=admin123

```bash

# Configurar contexto (executar uma vez)```3. **Configurar variáveis de ambiente**:

docker context use desktop-linux

```   - Edite o arquivo `.env` se necessário



### Build e Start Completo## 🐳 Executar com Docker   - Username padrão: `admin`

```bash

# Build da aplicação nativa + todos os serviços   - Password padrão: `admin123`

docker-compose build app-native

docker-compose up -d### Build e Start (Modo Nativo)

```

```bash4. **Executar o projeto**:

### Verificar Status

```bashdocker-compose up -d   ```bash

docker-compose ps

``````   ./gradlew quarkusDev



### Ver Logs   ```

```bash

# Logs da aplicação### Parar

docker-compose logs -f app-native

```bash   No Windows:

# Logs de todos os serviços

docker-compose logs -fdocker-compose down   ```cmd

```

```   gradlew.bat quarkusDev

### Parar Tudo

```bash   ```

docker-compose down

### Rebuild após mudanças no código

# Parar e remover volumes (limpar dados)

docker-compose down -v```bash## Endpoints da API

```

docker-compose build app-native

## 🌐 Acessar Serviços

docker-compose up -d### 1. Login

| Serviço | URL | Credenciais |

|---------|-----|-------------|```- **URL**: `POST /auth/login`

| **Aplicação** | http://localhost:8080 | - |

| **Swagger UI** | http://localhost:8080/swagger-ui | - |- **Body**:

| **Health Check** | http://localhost:8080/health | Público |

| **Métricas** | http://localhost:8080/metrics | Público |### Ver logs  ```json

| **Prometheus** | http://localhost:9090 | - |

| **Grafana** | http://localhost:3000 | admin / admin |```bash  {

| **Loki** | http://localhost:3100 | - |

| **MongoDB** | localhost:27017 | admin / admin123 |docker logs -f quarkus-app-native    "username": "admin",



## 📊 Monitoramento com Grafana```    "password": "admin123"



### Acessar Dashboards  }



1. Acesse http://localhost:3000## 📡 Endpoints  ```

2. Login: `admin` / `admin`

3. Menu lateral → **Dashboards**- **Response**:



### Dashboards Disponíveis### 1. Login (POST /auth/login)  ```json



#### 1. Quarkus MongoDB JWT Application (Métricas)```bash  {

- **HTTP Requests Rate** - Taxa de requisições por endpoint

- **HTTP Response Time (p99)** - Latência percentil 99curl -X POST http://localhost:8080/auth/login \    "token": "eyJ0eXAiOiJKV1QiLCJhbGc...",

- **JVM Memory Usage** - Uso de memória heap/non-heap

- **HTTP Status Codes** - Distribuição de status HTTP  -H "Content-Type: application/json" \    "message": "Login successful"

- **MongoDB Operations** - Operações no banco de dados

- **Active Threads** - Threads ativas da JVM  -d '{"username":"admin","password":"admin123"}'  }



#### 2. Quarkus Application Logs (Logs)```  ```

- **Application Logs** - Stream de logs em tempo real

- **Log Levels Over Time** - Gráfico de ERROR/WARN/INFO



### Visualizar Logs no Grafana**Resposta:**### 2. Salvar dados (Protegido - Role ADMIN)



#### Opção 1: Dashboard de Logs```json- **URL**: `POST /api/data`

1. Dashboards → **"Quarkus Application Logs"**

2. Logs aparecem automaticamente com atualização a cada 5s{- **Headers**: 



#### Opção 2: Explore (Busca Avançada)  "token": "eyJhbGciOiJIUzI1NiJ9...",  ```

1. Menu lateral → Ícone de **bússola** (Explore)

2. Selecione datasource **Loki** no topo  "message": "Login successful"  Authorization: Bearer {token}

3. Use queries:

   ```}  Content-Type: application/json

   # Todos os logs

   {container="quarkus-app-native"}```  ```

   

   # Apenas erros- **Body**:

   {container="quarkus-app-native"} |~ "ERROR"

   ### 2. Salvar Dados (POST /api/data)  ```json

   # Warnings

   {container="quarkus-app-native"} |~ "WARN"```bash  {

   

   # Filtrar por texto específicocurl -X POST http://localhost:8080/api/data \    "value": "Minha string para salvar"

   {container="quarkus-app-native"} |~ "MongoDB"

   ```  -H "Content-Type: application/json" \  }

4. Clique em **Run query**

  -H "Authorization: Bearer SEU_TOKEN_AQUI" \  ```

### Filtros e Pesquisas de Logs

  -d '{"value":"Meu dado reativo"}'- **Response**:

- **Por nível**: `|~ "ERROR"`, `|~ "WARN"`, `|~ "INFO"`

- **Por conteúdo**: `|~ "texto_para_buscar"````  ```json

- **Regex**: `|~ "pattern.*regex"`

- **Excluir**: `!~ "texto_para_excluir"`  {



### Métricas no Prometheus**Resposta:**    "id": "507f1f77bcf86cd799439011",



Acesse http://localhost:9090/graph e teste queries:```json    "message": "Data saved successfully"



```promql{  }

# Taxa de requisições HTTP

rate(http_server_requests_seconds_count[1m])  "id": "673b3f4d8e...",  ```



# Latência p99  "message": "Data saved successfully"

histogram_quantile(0.99, sum(rate(http_server_requests_seconds_bucket[5m])) by (le))

}### 3. Health Check

# Uso de memória JVM

jvm_memory_used_bytes```- **URL**: `GET /api/health`



# Operações MongoDB- **Response**: `"API is running"`

mongodb_driver_commands_seconds_count

```### 3. Swagger UI



## 🔐 Endpoints da APIAbra no navegador:## Exemplo de uso com curl



### Públicos (sem autenticação)```



#### Health Checkhttp://localhost:8080/q/swagger-ui1. **Fazer login**:

```bash

GET /health``````bash

```

curl -X POST http://localhost:8080/auth/login \

#### Login

```bash## 🏗️ Estrutura do Projeto  -H "Content-Type: application/json" \

POST /auth/login

Content-Type: application/json  -d '{"username":"admin","password":"admin123"}'



{``````

  "username": "admin",

  "password": "admin123"src/main/java/com/example/

}

├── config/          # Configurações (JWT, segurança)2. **Usar o token para salvar dados**:

# Resposta

{├── controller/      # Controllers REST```bash

  "token": "eyJhbGciOiJIUzI1NiJ9...",

  "message": "Login successful"├── dto/            # Data Transfer Objects (@RegisterForReflection)curl -X POST http://localhost:8080/api/data \

}

```├── model/          # Entidades MongoDB  -H "Content-Type: application/json" \



### Protegidos (requer token JWT)├── security/       # Identity Provider customizado  -H "Authorization: Bearer SEU_TOKEN_AQUI" \



#### Salvar Dados└── service/        # Lógica de negócio  -d '{"value":"Teste de string"}'

```bash

POST /api/data``````

Authorization: Bearer {token}

Content-Type: application/json



{## 🔧 Desenvolvimento Local (sem Docker)## Swagger UI

  "value": "Meu dado"

}

```

### Requisitos adicionaisAcesse a documentação interativa da API em: http://localhost:8080/q/swagger-ui/

#### Listar Dados (com paginação e ordenação)

```bash- GraalVM 21 ou Mandrel 21

GET /api/data?page=0&pageSize=10&sortField=createdAt&sortOrder=desc

Authorization: Bearer {token}- Gradle 8.5+## Estrutura do projeto



# Parâmetros:- MongoDB rodando localmente (porta 27017)

# - page: número da página (padrão: 0)

# - pageSize: itens por página (padrão: 10, máx: 100)```

# - sortField: campo para ordenar (createdAt, value, createdBy)

# - sortOrder: asc ou desc (padrão: desc)### Build nativo localsrc/

```

```bash├── main/

## 🧪 Testar a API

./gradlew clean quarkusBuild -Dquarkus.package.type=native│   ├── java/com/example/

### 1. Fazer Login

```bash```│   │   ├── controller/          # Controllers REST

curl -X POST http://localhost:8080/auth/login \

  -H "Content-Type: application/json" \│   │   ├── service/             # Lógica de negócio

  -d '{"username":"admin","password":"admin123"}'

```### Executar│   │   ├── model/               # Entidades do MongoDB



### 2. Copiar o Token da Resposta```bash│   │   └── dto/                 # DTOs para transferência de dados



### 3. Salvar Dados./build/quarkus-mongodb-jwt-1.0.0-SNAPSHOT-runner│   └── resources/

```bash

TOKEN="seu_token_aqui"```│       ├── application.properties  # Configurações



curl -X POST http://localhost:8080/api/data \│       └── META-INF/resources/     # Chaves JWT

  -H "Authorization: Bearer $TOKEN" \

  -H "Content-Type: application/json" \## 📝 Notas Importantes└── test/                           # Testes

  -d '{"value":"Teste de dados"}'

``````



### 4. Listar Dados### Native Image - Reflection

```bash

curl -X GET "http://localhost:8080/api/data?page=0&pageSize=10" \Classes DTO usam `@RegisterForReflection` para funcionar no modo nativo com Jackson:## Funcionalidades implementadas

  -H "Authorization: Bearer $TOKEN"

``````java



## 🔄 Desenvolvimento Local@RegisterForReflection✅ Autenticação JWT com usuário/senha do .env  



### Modo Dev (Hot Reload)public class LoginResponse { ... }✅ Endpoint protegido com @RolesAllowed("ADMIN")  

```bash

./gradlew quarkusDev```✅ Salvamento reativo no MongoDB  



# No Windows✅ Retorno do ID do documento salvo  

gradlew.bat quarkusDev

```### Performance✅ API totalmente reativa e não-bloqueante  



### Build Nativo Local- **Startup**: ~30-40ms (modo nativo)✅ Swagger UI para documentação  

```bash

./gradlew build -Dquarkus.package.type=native- **Memória**: ~50-70MB RSS✅ Health check endpoint  

```

- **Build time**: ~3-4 minutos

## 📁 Estrutura do Projeto

## Configuração personalizada

```

.### Segurança

├── src/main/java/com/example/

│   ├── config/          # Configurações (JWT reflection)- Todos os endpoints em `/api/*` requerem autenticação JWTEdite o arquivo `.env` para alterar as credenciais:

│   ├── controller/      # REST controllers

│   ├── dto/             # Data Transfer Objects- Token expira em 1 hora (configurável em `JwtService`)```env

│   ├── model/           # Entidades MongoDB

│   ├── security/        # Autenticação e autorização- Senha armazenada com BCryptADMIN_USERNAME=admin

│   └── service/         # Lógica de negócio

├── src/main/resources/ADMIN_PASSWORD=admin123

│   ├── application.properties

│   └── META-INF/        # Configurações para native image## 🐛 TroubleshootingJWT_SECRET=myjwtsecret123456789012345678901234567890

├── monitoring/

│   ├── prometheus.yml   # Config Prometheus```

│   ├── loki-config.yml  # Config Loki### Docker Desktop não responde

│   ├── promtail-config.yml  # Config PromtailReinicie o serviço:

│   └── grafana/```powershell

│       ├── dashboards/  # Dashboards JSONRestart-Service com.docker.service

│       └── provisioning/  # Datasources```

├── docker-compose.yml

├── Dockerfile.native### Build falha por falta de memória

└── README.mdAumente a RAM do Docker Desktop para 8GB+ nas configurações.

```

### Erro de serialização JSON

## 🐛 TroubleshootingVerifique se a classe DTO tem `@RegisterForReflection`.



### Docker não conecta## 📄 Licença

```bash

docker context use desktop-linuxMIT

```

### Erro de memória no build
- Aumente a RAM do Docker Desktop para 8GB+
- Settings → Resources → Memory

### Logs não aparecem no Grafana
1. Verifique se o Loki está rodando: `docker-compose ps`
2. Teste a conexão do datasource no Grafana
3. Gere alguns logs fazendo requisições na API
4. Aguarde ~10 segundos para os logs serem indexados

### Métricas não aparecem
1. Acesse http://localhost:9090/targets
2. Verifique se `app-native:8080` está **UP**
3. Teste http://localhost:8080/metrics diretamente

## 📝 Licença

Este projeto é open source e está disponível sob a licença MIT.

## 🤝 Contribuindo

Contribuições são bem-vindas! Sinta-se à vontade para abrir issues e pull requests.

---

**Desenvolvido com ❤️ usando Quarkus Native + GraalVM**
