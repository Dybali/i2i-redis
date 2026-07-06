# i2i Redis Homework

This project is a simple Java application that demonstrates how to use Redis as an in-memory cache. It creates 10,000 sample `Person` objects, stores them in Redis, reads them back, and prints a few example records to the console.

## Features

- Connects to Redis using Jedis
- Clears the current Redis database before inserting new data
- Inserts 10,000 sample records
- Reads the same records back from Redis
- Measures and prints insert/read durations

## Technologies

- Java 17
- Maven
- Redis
- RedisInsight
- Docker
- Jedis
- Gson

## Prerequisites

Make sure you have the following installed:

- Docker
- Java 17
- Maven

## Start Redis with Docker

Run the following commands in the project root:

```bash
docker network create i2i-network
docker run --name i2i-redis --network i2i-network -p 6379:6379 -d redis:latest
docker run --name i2i-redisinsight --network i2i-network -p 5540:5540 -d redis/redisinsight:latest
```

You can open RedisInsight at http://localhost:5540.

## Run the Java Application

### Option 1: Run locally

If Redis is running on your machine at the default port:

```bash
mvn clean compile exec:java -Dexec.mainClass=com.i2i.redis.RedisCacheApp
```

### Option 2: Run from a Docker container

If Redis is running inside the Docker network, use the container host name:

```bash
docker run --rm --network i2i-network -e REDIS_HOST=i2i-redis -v "${PWD}:/app" -w /app maven:3.9.9-eclipse-temurin-17 mvn exec:java "-Dexec.mainClass=com.i2i.redis.RedisCacheApp"
```

## What the App Does

When the application starts, it:

1. Connects to Redis
2. Clears the current database
3. Inserts 10,000 `Person` entries
4. Reads them back from Redis
5. Prints the first 5 results and timing information

## Notes

- The application uses the default Redis host `localhost` and port `6379` if no environment variables are provided.
- You can override them with:

```bash
REDIS_HOST=localhost REDIS_PORT=6379 mvn exec:java -Dexec.mainClass=com.i2i.redis.RedisCacheApp
```