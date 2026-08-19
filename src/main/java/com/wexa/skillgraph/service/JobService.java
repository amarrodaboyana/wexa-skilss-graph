package com.wexa.skillgraph.service;

import org.neo4j.driver.Driver;
import org.neo4j.driver.Session;
import org.springframework.stereotype.Service;

@Service
public class JobService {

    private final Driver driver;

    public JobService(Driver driver) {
        this.driver = driver;
    }

    public String createJob(String jobTitle) {

        try (Session session = driver.session()) {

            session.run(
                "CREATE (:Job {title: $title})",
                org.neo4j.driver.Values.parameters(
                    "title", jobTitle
                )
            );

            return "Job created successfully!";

        } catch (Exception e) {

            return "Failed to create job: " + e.getMessage();
        }
    }

    public String addSkillToJob(
            String jobTitle,
            String skillName) {

        try (Session session = driver.session()) {

            session.run(
                "MATCH (j:Job {title: $jobTitle}), " +
                "(s:Skill {name: $skillName}) " +
                "MERGE (j)-[:REQUIRES_SKILL]->(s)",

                org.neo4j.driver.Values.parameters(
                    "jobTitle", jobTitle,
                    "skillName", skillName
                )
            );

            return "Skill added to job successfully!";

        } catch (Exception e) {

            return "Failed to add skill to job: "
                    + e.getMessage();
        }
    }
}