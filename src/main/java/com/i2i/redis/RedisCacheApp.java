package com.i2i.redis;

import com.google.gson.Gson;
import redis.clients.jedis.Jedis;

public class RedisCacheApp {

    private static final String REDIS_HOST = System.getenv().getOrDefault("REDIS_HOST", "localhost");
    private static final int REDIS_PORT = 6379;
    private static final int TOTAL_PERSON_COUNT = 10000;

    public static void main(String[] args) {

        Gson gson = new Gson();

        try (Jedis jedis = new Jedis(REDIS_HOST, REDIS_PORT)) {

            System.out.println("Connected to Redis successfully.");

            jedis.flushDB();
            System.out.println("Old Redis data cleared.");

            long insertStartTime = System.currentTimeMillis();

            for (int i = 1; i <= TOTAL_PERSON_COUNT; i++) {
                Person person = new Person(
                        i,
                        "Person_" + i,
                        18 + (i % 50)
                );

                String key = "person:" + person.getId();
                String personJson = gson.toJson(person);

                jedis.set(key, personJson);
            }

            long insertEndTime = System.currentTimeMillis();

            System.out.println(TOTAL_PERSON_COUNT + " Person objects inserted into Redis.");
            System.out.println("Insert duration: " + (insertEndTime - insertStartTime) + " ms");

            long readStartTime = System.currentTimeMillis();

            for (int i = 1; i <= TOTAL_PERSON_COUNT; i++) {
                String key = "person:" + i;
                String personJson = jedis.get(key);

                Person person = gson.fromJson(personJson, Person.class);

                if (i <= 5) {
                    System.out.println(person);
                }
            }

            long readEndTime = System.currentTimeMillis();

            System.out.println(TOTAL_PERSON_COUNT + " Person objects retrieved from Redis.");
            System.out.println("Read duration: " + (readEndTime - readStartTime) + " ms");

        } catch (Exception exception) {
            System.out.println("Redis connection or operation failed.");
            exception.printStackTrace();
        }
    }
}