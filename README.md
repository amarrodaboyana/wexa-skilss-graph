# Wexa Skill Graph

## Project Overview

Wexa Skill Graph is a Spring Boot application that uses Neo4j as a graph database to represent relationships between people, skills, and jobs.

The application recommends suitable jobs for a person based on the skills they currently have.

## Technology Stack

- Java 17
- Spring Boot 3.5.13
- Neo4j
- CognoDB
- Neo4j Java Driver
- Maven
- HTML
- CSS
- JavaScript

## Graph Structure

The application uses three main node types:

- Person
- Skill
- Job

Relationships:

Person → HAS_SKILL → Skill

Job → REQUIRES_SKILL → Skill

Example:

TestUser → HAS_SKILL → Java

Java Developer → REQUIRES_SKILL → Java

## Job Recommendation Logic

The recommendation system:

1. Finds the skills of a person.
2. Finds jobs requiring those skills.
3. Counts matched skills.
4. Counts total required skills.
5. Calculates the match percentage.

Formula:

Match Percentage =
(Matched Skills / Required Skills) × 100

## Example Result

For TestUser:

| Job | Matched Skills | Required Skills | Match |
|---|---:|---:|---:|
| Java Developer | 1 | 1 | 100% |
| Java Backend Developer | 1 | 3 | 33.33% |
| Full Stack Developer | 1 | 5 | 20% |

## API

### Job Recommendation API

GET:

/recommendations?personName=TestUser

Example:

http://localhost:8082/recommendations?personName=TestUser

The API returns job recommendations with:

- Job title
- Matched skills
- Required skills
- Match percentage

## Frontend

The application provides a simple web interface where the user enters a person's name and receives recommended jobs.

Frontend URL:

http://localhost:8082/

## Project Structure

src/main/java/com/wexa/skillgraph

- SkillgraphApplication.java
- TestController.java

src/main/java/com/wexa/skillgraph/service

- SkillService.java
- PersonService.java
- JobService.java

src/main/resources

- application.properties
- static/index.html

## Conclusion

The project demonstrates how graph databases can be used to model relationships between people, skills, and jobs and provide skill-based job recommendations.
## Screenshots

### Job Recommendation UI
![Job Recommendation UI](./screenshots/recommendation-ui.png.png)

### Neo4j Skill Graph
![Neo4j Skill Graph](./screenshots/neo4j-graph.png.png)

### Recommendation Query Result
![Recommendation Query Result](./screenshots/recommendation-query.png.png)

### Required Skills Query
![Required Skills Query](./screenshots/required-skills.png.png)