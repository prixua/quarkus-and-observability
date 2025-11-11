# Monitoramento com Prometheus e Grafana

## Componentes

### Prometheus
- **URL**: http://localhost:9090
- **Função**: Coleta e armazena métricas da aplicação Quarkus
- **Intervalo de scrape**: 5 segundos

### Grafana
- **URL**: http://localhost:3000
- **Usuário**: admin
- **Senha**: admin
- **Função**: Visualização de métricas com dashboards

## Dashboard Disponível

### Quarkus MongoDB JWT Application
Dashboard customizado com os seguintes painéis:

1. **HTTP Requests Rate** - Taxa de requisições HTTP por endpoint
2. **HTTP Response Time (p99)** - Tempo de resposta percentil 99
3. **JVM Memory Usage** - Uso de memória da JVM
4. **HTTP Status Codes** - Distribuição de códigos de status HTTP
5. **MongoDB Operations** - Operações no MongoDB
6. **Active Threads** - Número de threads ativas

## Como Usar

### Subir todos os serviços
```bash
docker-compose up -d
```

### Acessar Grafana
1. Abra http://localhost:3000
2. Login: admin / admin
3. O dashboard "Quarkus MongoDB JWT Application" estará disponível automaticamente

### Acessar Prometheus
1. Abra http://localhost:9090
2. Navegue para Status > Targets para ver se a aplicação está sendo monitorada

### Ver métricas raw
```bash
curl http://localhost:8080/metrics
```

## Métricas Disponíveis

### HTTP Server
- `http_server_requests_seconds_count` - Contador de requisições
- `http_server_requests_seconds_sum` - Soma dos tempos de resposta
- `http_server_requests_seconds_bucket` - Histograma de latência

### JVM
- `jvm_memory_used_bytes` - Memória utilizada
- `jvm_memory_max_bytes` - Memória máxima
- `jvm_threads_live_threads` - Threads ativas
- `jvm_gc_pause_seconds` - Pausas do Garbage Collector

### MongoDB
- `mongodb_driver_commands_seconds_count` - Operações no MongoDB
- `mongodb_driver_commands_seconds_sum` - Tempo total das operações

## Personalização

Para adicionar novos painéis ao dashboard:
1. Edite `monitoring/grafana/dashboards/quarkus-dashboard.json`
2. Reinicie o Grafana: `docker-compose restart grafana`

Para modificar a configuração do Prometheus:
1. Edite `monitoring/prometheus.yml`
2. Reinicie o Prometheus: `docker-compose restart prometheus`
