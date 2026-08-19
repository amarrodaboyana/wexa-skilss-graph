package com.wexa.skillgraph.service;

import org.neo4j.driver.Driver;
import org.neo4j.driver.Session;
import org.springframework.stereotype.Service;

@Service
public class PersonService {

    private final Driver driver;

    public PersonService(Driver driver) {
        this.driver = driver;
    }

    // =========================
    // CREATE PERSON
    // =========================

    public String createPerson(String personName) {

        try (Session session = driver.session()) {

            session.run(
                    "MERGE (p:Person {name: $name})",
                    org.neo4j.driver.Values.parameters(
                            "name",
                            personName
                    )
            );

            return "Person created successfully!";

        } catch (Exception e) {

            return "Failed to create person: "
                    + e.getMessage();
        }
    }

    // =========================
    // ASSIGN SKILL TO PERSON
    // =========================

    public String assignSkill(
            String personName,
            String skillName) {

        try (Session session = driver.session()) {

            session.run(
                    "MATCH (p:Person {name: $personName}) " +
                    "MATCH (s:Skill {name: $skillName}) " +
                    "MERGE (p)-[:HAS_SKILL]->(s)",

                    org.neo4j.driver.Values.parameters(
                            "personName",
                            personName,
                            "skillName",
                            skillName
                    )
            );

            return "Skill assigned successfully!";

        } catch (Exception e) {

            return "Failed to assign skill: "
                    + e.getMessage();
        }
    }
}