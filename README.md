"# beerstock-eventkafka-service"  
<!-- BADGES PRINCIPAIS -->
<p align="center">
  <!-- Linguagem / Runtime -->
  <img src="https://img.shields.io/badge/Java-17-007396?logo=openjdk&logoColor=white" alt="Java 17" />
  <img src="https://img.shields.io/badge/Spring_Boot-3.3.x-6DB33F?logo=springboot&logoColor=white" alt="Spring Boot 3" />
  <img src="https://img.shields.io/badge/Spring_Kafka-3.x-6DB33F?logo=apachekafka&logoColor=white" alt="Spring Kafka" />
  
  <!-- Mensageria / Infra -->
  <img src="https://img.shields.io/badge/Apache_Kafka-3.7-231F20?logo=apachekafka&logoColor=white" alt="Apache Kafka" />
  <img src="https://img.shields.io/badge/Docker-2496ED?logo=docker&logoColor=white" alt="Docker" />
  <img src="https://img.shields.io/badge/Docker_Compose-2496ED?logo=docker&logoColor=white" alt="Docker Compose" />
  
  <!-- Banco / Build / Testes -->
  <img src="https://img.shields.io/badge/MySQL-005C84?logo=mysql&logoColor=white" alt="MySQL" />
  <img src="https://img.shields.io/badge/Maven-3.x-C71A36?logo=apachemaven&logoColor=white" alt="Maven" />
  <img src="https://img.shields.io/badge/JUnit_5-25A162?logo=junit5&logoColor=white" alt="JUnit 5" />
  <img src="https://img.shields.io/badge/Mockito-000000?logo=mockito&logoColor=white" alt="Mockito" />

  <!-- Qualidade / CI-CD -->
  <img src="https://img.shields.io/github/actions/workflow/status/SEU_USUARIO/SEU_REPOSITORIO/ci.yml?label=CI%2FCD&logo=githubactions&logoColor=white" alt="CI/CD" />
  <img src="https://img.shields.io/badge/Clean_Code-On-00C853?logo=sonarlint&logoColor=white" alt="Clean Code" />
  
  <!-- Status / License -->
  <img src="https://img.shields.io/badge/Status-Production_Ready-00C853" alt="Status: Production Ready" />
  <img src="https://img.shields.io/badge/License-MIT-blue" alt="MIT License" />
</p>


🚀 Visão Geral do Projeto

O BeerStock Kafka Application é uma aplicação distribuída que integra Spring Boot, Apache Kafka, Docker, JUnit, Mockito e banco de dados relacional para realizar:

Envio de alertas de estoque em tempo real

Consumo de mensagens Kafka com listener resiliente

Persistência de dados (estoque, alertas, histórico)

API REST para consulta dos alertas recebidos

Orquestração via Docker

Observabilidade mínima via Kafka UI / Kafdrop

Este projeto segue boas práticas de Clean Architecture, DDD, SOLID, logs estruturados e testes unitários.
┌─────────────────────────┐
│      Spring Boot        │
│  (Controllers / Service)│
└──────────────┬──────────┘
               │
     Produz Mensagens
               ▼
        ┌──────────────┐
        │   Kafka       │
        │ (broker+zoo)  │
        └──────┬────────┘
               │
    Consome Mensagens
               ▼
 ┌────────────────────────────┐
 │    Kafka Listener          │
 │ Armazena alertas recebidos │
 └──────────────┬─────────────┘
                │
         Exposição REST
                ▼
     /api/kafka/messages
🧩 Tecnologias Utilizadas
Tecnologia	Versão	Uso
Java 17	LTS	Linguagem principal
Spring Boot 3.3.x		Core da aplicação
Apache Kafka 3.7.x		Mensageria
Docker / Docker Compose		Infraestrutura local
Kafka UI (Provectus)		Observabilidade
JUnit 5		Testes unitários
Mockito		Mock de dependências
H2 / MySQL		Persistência
Maven		Gerenciamento de dependências
⚙️ Requisitos

Docker + Docker Compose

JDK 17+

Maven instalado

Porta 9092 livre p/ Kafka

Porta 8080/8081/8085 para API/UI

🐳 Subindo o ambiente com Docker
1️⃣ Subir Kafka + Zookeeper
docker-compose up -d

2️⃣ Subir Kafka UI (Observability)
docker run -d -p 8085:8080 \
-e KAFKA_CLUSTERS_0_NAME=local \
-e KAFKA_CLUSTERS_0_BOOTSTRAPSERVERS=host.docker.internal:9092 \
provectuslabs/kafka-ui


Kafka UI → http://localhost:8085

▶️ Rodando a Aplicação
mvn spring-boot:run


A aplicação sobe em:

http://localhost:8081

📨 Publicando mensagens no Kafka

Dentro do container Kafka:

docker exec -it kafka bash
kafka-console-producer --broker-list localhost:9092 --topic beer-stock-alerts

Recebendo mensagens via API

Endpoint da sua aplicação:

GET http://localhost:8081/api/kafka/messages


Retorno esperado:

[
  {
    "content": "Alerta de estoque: Cerveja Brahma baixa!",
    "timestamp": "2025-11-12T15:59:06"
  }
]

🧪 Testes Unitários (JUnit + Mockito)
Estrutura de testes:
src/test/java/com/dsa/beerstock/
 ├── service/
 │     └── BeerServiceTest.java
 ├── controller/
 │     └── KafkaControllerTest.java
 └── kafka/
       └── KafkaListenerTest.java

Exemplo — BeerServiceTest
@ExtendWith(MockitoExtension.class)
class BeerServiceTest {

    @Mock
    private BeerRepository repository;

    @InjectMocks
    private BeerService service;

    @Test
    void shouldReturnBeerById() {
        Beer beer = new Beer(1L, "Brahma", 10);
        when(repository.findById(1L)).thenReturn(Optional.of(beer));

        Beer result = service.getBeer(1L);

        assertEquals("Brahma", result.getName());
        verify(repository, times(1)).findById(1L);
    }
}

🧱 Padrões Utilizados

Controller → expõe REST

Service → regras de negócio

Repository → acesso a dados

DTOs → transporte limpo de informações

Listener → consumo Kafka desacoplado

Logs estruturados (SLF4J)

Thread-safe structures

📦 Estrutura do Projeto
beerstock-kafka-app/
 ├── src/main/java/com/dsa/beerstock/
 │   ├── controller/
 │   ├── kafka/
 │   ├── service/
 │   ├── model/
 │   ├── repository/
 │   └── BeerStockApiApplication.java
 ├── src/test/
 ├── pom.xml
 └── docker-compose.yml

🧑‍💻 Autora

Débora Martins
Backend Developer — Java | Spring Boot | Kafka | Docker | DevOps
GitHub: @Debora0Martins
LinkedIn: https//www.linkedin.com/in/d%C3%A9bora-martins-4bb8a236a?

⭐ Como Contribuir

Faça um fork do projeto

Crie uma branch: feature/nome-da-feature

Commit e push

Abra um Pull Request

📜 Licença

Este projeto é distribuído sob a licença MIT.
