# Project Kafka multi-consumer

## Prerequisites

- Docker
- Docker Compose
- Postman (optional, for API testing)

## Instructions to run the project

1. Clone the repository
2. Navigate to the project root directory
3. Run the following Docker Compose commands to build and start the services

docker compose build --no-cache
docker compose up

4. Test the Producer API using Postman or curl commands

curl --location 'localhost:8080/messages/many' --header 'Content-Type: application/json' --data '100'

5.  Tear down the services when done with volume cleanup

docker compose down --rmi all


## Kafka Useful Commands

kafka-topics --bootstrap-server localhost:9092 --list

docker exec -it kafka-broker kafka-topics --bootstrap-server kafka:9092  --describe --topic messages

docker exec -it kafka-broker kafka-consumer-groups --bootstrap-server kafka:9092  --describe --group consumer-group-1

docker exec -it kafka-broker kafka-run-class kafka.tools.GetOffsetShell --broker-list localhost:9092 --topic messages --time -1

## PENDINGs
- schema registry commands
- proto



