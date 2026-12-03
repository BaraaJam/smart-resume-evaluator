# Smart Resume Evaluator

A Spring Boot and Spring AI workshop project for Lexicon G62. The API compares a plain-text resume with a job description and returns a match score, supported strengths, requirements not shown in the resume, and suggestions. It gives feedback, not hiring decisions.

## Run locally

You need **JDK 25** and an **OpenAI API key**. Set `OPENAI_API_KEY` in your IntelliJ application run configuration, then run `SmartResumeEvaluatorApplication`. Do not put the key in the source code or commit it to Git.

On Windows, you can also run the app from the project root with the Maven wrapper after setting the environment variable:

```powershell
.\mvnw.cmd spring-boot:run
```

## Try the API

Send `POST http://localhost:8080/api/v1/resume-evaluations` with `Content-Type: application/json`. Use fake data when testing.

**Request**

```json
{
  "resume": "Built a REST API using Java and Spring Boot.",
  "jobDescription": "Requires Spring Boot and Docker."
}
```

**Example response — `200 OK`**

```json
{
  "score": 50,
  "strengths": ["Spring Boot: built a REST API using Java and Spring Boot."],
  "missingSkills": ["Docker experience is not shown in the resume."],
  "feedback": "If you have Docker experience, add a specific example."
}
```

The score and wording can vary. A missing or blank input returns `400 Bad Request` without calling OpenAI.

## Tests

Run `.\mvnw.cmd test` on Windows. Set `OPENAI_API_KEY` as above for Spring startup; the live OpenAI smoke test is disabled by default so normal test runs do not use API credits.
