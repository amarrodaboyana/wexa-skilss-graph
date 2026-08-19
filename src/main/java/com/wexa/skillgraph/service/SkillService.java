package com.wexa.skillgraph.service;

import java.util.List;

import org.neo4j.driver.Driver;
import org.neo4j.driver.Session;
import org.springframework.stereotype.Service;

@Service
public class SkillService {

    private final Driver driver;

    public SkillService(Driver driver) {
        this.driver = driver;
    }

    // =========================
    // CREATE SKILL
    // =========================

    public String createSkill(String skillName) {

        try (Session session = driver.session()) {

            session.run(
                    "CREATE (:Skill {name: $name})",
                    org.neo4j.driver.Values.parameters(
                            "name",
                            skillName
                    )
            );

            return "Skill created successfully!";

        } catch (Exception e) {

            return "Failed to create skill: " + e.getMessage();
        }
    }

    // =========================
    // GET ALL SKILLS
    // =========================

    public List<String> getSkills() {

        try (Session session = driver.session()) {

            return session.run(
                    "MATCH (s:Skill) RETURN s.name AS name"
            ).list(
                    record -> record.get("name").asString()
            );

        } catch (Exception e) {

            return List.of();
        }
    }

    // =========================
    // SERVICE TEST
    // =========================

    public String testService() {

        return "Skills service is working!";
    }

    // =========================
    // ADD SKILL TO PERSON
    // =========================

    public String addSkillToPerson(
            String personName,
            String skillName) {

        try (Session session = driver.session()) {

            session.run(

                    "MATCH (p:Person {name: $personName}), " +
                    "(s:Skill {name: $skillName}) " +
                    "MERGE (p)-[:HAS_SKILL]->(s)",

                    org.neo4j.driver.Values.parameters(
                            "personName",
                            personName,
                            "skillName",
                            skillName
                    )
            );

            return "Skill assigned to person successfully!";

        } catch (Exception e) {

            return "Failed to assign skill: "
                    + e.getMessage();
        }
    }
}