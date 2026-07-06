# i2i Academy Redis Homework

This project demonstrates how to use Redis as an in-memory cache with a Java client.

## Technologies

- Java 17
- Maven
- Redis
- RedisInsight
- Docker
- Jedis
- Gson

## Project Description

In this project, Redis and RedisInsight are started locally using Docker.

The Java application connects to Redis, creates 10,000 dummy Person objects, converts them to JSON, and stores them in Redis with unique keys.

After the insertion process, the same objects are retrieved from Redis and a few sample records are printed to the console.

## Docker Commands

```bash
docker network create i2i-network
docker run --name i2i-redis --network i2i-network -p 6379:6379 -d redis:latest
docker run --name i2i-redisinsight --network i2i-network -p 5540:5540 -d redis/redisinsight:latest