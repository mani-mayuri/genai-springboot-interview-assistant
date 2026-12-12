# GenAI Interview Assistant — Spring Boot + Generative AI

A simple Generative AI application built with **Java, Spring Boot,
REST APIs, and Google Gemini**. It helps freshers prepare for
interviews and improve their resumes.

## Features

- **AI Chat** — ask any question and get a Generative AI answer
- **Interview Questions** — generate questions with model answers for
  a role and skill set
- **Resume Feedback** — compare a resume with a job description and
  get strengths, missing skills, and improvement suggestions
- Runs in demo mode without an API key

## Tech Stack

- Java 17
- Spring Boot 3 (Spring Web, Validation)
- REST APIs
- Google Gemini API (Generative AI)
- Maven

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/ai/health` | Check the app is running |
| POST | `/api/ai/chat` | Ask any prompt |
| POST | `/api/ai/interview-questions` | Generate interview questions |
| POST | `/api/ai/resume-feedback` | Get resume feedback |

### Example: Interview Questions

Request:

```http
POST http://localhost:8080/api/ai/interview-questions
Content-Type: application/json
```

```json
{
  "role": "Java Developer",
  "skills": "Core Java, OOP, SQL, Spring Boot",
  "level": "fresher"
}
```

### Example: AI Chat

```json
{
  "prompt": "Explain OOP in simple words with a real-time example"
}
```

### Example: Resume Feedback

```json
{
  "resumeText": "Paste resume text here",
  "jobDescription": "Paste job description here"
}
```

## How It Works

1. The user sends a request to a Spring Boot REST API.
2. The controller builds a clear prompt for the task.
3. The service layer sends the prompt to Google Gemini.
4. Gemini generates the answer, and the API returns it as JSON.

## Run Locally

Requirements: JDK 17 and Maven.

```bash
git clone <your-github-repo-link>
cd genai-springboot-interview-assistant
mvn spring-boot:run
```

Then open `http://localhost:8080/api/ai/health` or test the POST
endpoints in Postman.

## Enable Generative AI

Get a Gemini API key from Google AI Studio and set it as an
environment variable. **Never commit your API key to GitHub.**

Windows (PowerShell):

```powershell
$env:GEMINI_API_KEY="your_api_key_here"
mvn spring-boot:run
```

macOS / Linux:

```bash
export GEMINI_API_KEY="your_api_key_here"
mvn spring-boot:run
```

Without a key, the app still starts and returns a demo-mode message.

## Project Structure

```text
src/main/java/com/manimayuri/genai/
├── GenAiApplication.java
├── controller/AiController.java
├── service/GeminiService.java
└── dto/
    ├── AiRequest.java
    ├── AiResponse.java
    ├── InterviewRequest.java
    └── ResumeRequest.java
```

## Future Improvements

- Add a simple web page (HTML/CSS/JavaScript)
- Save chat history in MySQL
- Add Swagger/OpenAPI documentation
- Deploy the application online

## Author

Mani Mayuri Yerrabilla
