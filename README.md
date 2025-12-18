# Spring for Apache Kafka Implementation

Apache Kafka integration implementation with Spring Boot and Spring for Apache Kafka

## Technologies
- Java 17
- Maven
- Spring Boot
- [Apache Kafka](https://kafka.apache.org/)
- [Spring for Apache Kafka](https://spring.io/projects/spring-kafka)
- [Kafka UI](https://github.com/provectus/kafka-ui)

## Running the Application

1. Clone repository
```
git clone https://github.com/sevketbuyukdemir/spring-for-apache-kafka.git
```
2. Run Apache Kafka via Docker Desktop
- Create and start container for the first time:
```
docker-compose up -d
```
- Start an existing container:
```
docker-compose start
```
- Stop the running container:
```
docker-compose stop
```
- Perform a clean restart (stops containers and removes volumes):
```
docker-compose down -v
```
3. Run Spring Boot application
4. You can check Kafka cluster from [Kafka UI](http://localhost:8080)