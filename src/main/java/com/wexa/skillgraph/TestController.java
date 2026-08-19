package com.wexa.skillgraph;

import java.util.List;
import java.util.Map;

import org.neo4j.driver.Driver;
import org.neo4j.driver.Session;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    private final Driver driver;

    public TestController(Driver driver) {
        this.driver = driver;
    }

    @GetMapping("/recommendations")
    public List<Map<String, Object>> getRecommendations(
            @RequestParam String personName) {

        try (Session session = driver.session()) {

            String query = """
                MATCH (p:Person {name: $personName})
                      -[:HAS_SKILL]->(s:Skill)
                      <-[:REQUIRES_SKILL]-(j:Job)

                WITH p, j, count(DISTINCT s) AS matchedSkills

                MATCH (j)-[:REQUIRES_SKILL]->(required:Skill)

                WITH j, matchedSkills,
                     count(DISTINCT required) AS requiredSkills

                RETURN
                    j.title AS job,
                    matchedSkills,
                    requiredSkills,
                    100.0 * matchedSkills / requiredSkills AS matchPercentage

                ORDER BY matchPercentage DESC
                """;

            return session.run(
                    query,
                    org.neo4j.driver.Values.parameters(
                            "personName", personName
                    )
            ).list(record -> record.asMap());

        } catch (Exception e) {

            return List.of(
                    Map.of(
                            "error",
                            "Failed to get recommendations: "
                                    + e.getMessage()
                    )
            );
        }
    }
}