package com.wexa.skillgraph;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.beans.factory.annotation.Value;
import org.neo4j.driver.AuthTokens;
import org.neo4j.driver.Driver;
import org.neo4j.driver.GraphDatabase;

@SpringBootApplication(exclude = {
        org.springframework.boot.autoconfigure.neo4j.Neo4jAutoConfiguration.class
})
public class SkillgraphApplication {

    @Bean
    public Driver neo4jDriver(
            @Value("${cognodb.uri}") String uri,
            @Value("${cognodb.username}") String username,
            @Value("${cognodb.password}") String password) {

        return GraphDatabase.driver(
                uri,
                AuthTokens.basic(username, password)
        );
    }

    public static void main(String[] args) {
        SpringApplication.run(SkillgraphApplication.class, args);
    }
}