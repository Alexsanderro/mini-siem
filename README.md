# Mini-SIEM

Mini-SIEM que permite verificar logs de sistemas. Feito por estudante.

> 🚧 Em desenvolvimento: o básico já funciona, mas ainda há mudanças pela frente.

## Funcionalidades
- Criar logs e Buscar logs (POST E GET)

## Como rodar
Pré-requisito: Java e Docker instalados.

```bash
git clone https://github.com/Alexsanderro/mini-siem
docker compose up -d
./mvnw spring-boot:run
```

## Roadmap

### Etapa 1: Base da API (em andamento)
- [x] Projeto Spring Boot com PostgreSQL em Docker Compose
- [x] `POST /events` e `GET /events`
- [X] Camada service
- [X] Validação da entrada e respostas de erro 400
- [X] IP de origem do evento, data/hora em um só campo e tipo como enum
- [X] Testes com JUnit, Mockito e Testcontainers
- [X] CI com GitHub Actions

### Etapa 2: Ingestão de logs
- [ ] Container SSH gerando o `auth.log`
- [ ] Coletor que lê e normaliza cada linha do log
- [ ] Publicação e consumo dos eventos via Kafka

### Etapa 3: Detecção e alertas
- [ ] Regra de força bruta: N falhas do mesmo IP em X minutos
- [ ] Regra de login com sucesso após várias falhas
- [ ] Alertas salvos com severidade e status

### Etapa 4: Dashboard e segurança
- [ ] Login com Spring Security e papéis de analista e admin
- [ ] Tela de alertas com filtros e gráfico

### Ideias futuras
- [ ] Métricas com Actuator, Prometheus e Grafana
- [ ] Deploy na AWS

## Tecnologias
Java, Spring Boot, PostgreSQL, Docker e GitHub Actions

## Licença
MIT
