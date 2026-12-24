# Spring AI Lab: Ollama with ChatClient

A small Spring Boot application that sends a question to a local Ollama model through Spring AI and returns the answer over a REST endpoint.

Branch: `spring-ai`. Model: `llama3.2:1b`.

## Where each task is

| Task | Where |
|---|---|
| 1. Run and test an Ollama model independently of Spring | `docs/ollama-standalone-test.md` |
| 2. Spring Boot project with the Spring AI Ollama starter | `pom.xml` |
| 3. Explain ChatModel, OllamaChatModel, ChatClient and auto-configuration | this file, section "Concepts" |
| 4. Constructor injection into a ChatClient-backed service | `AiService.java` |
| 5. REST endpoint tested with PowerShell and curl | `AiController.java`, `docs/endpoint-test.md` |

## How to run

1. Install Ollama and start it (it listens on http://localhost:11434).
2. Pull the model: `ollama pull llama3.2:1b`
3. Start the application: `.\mvnw.cmd spring-boot:run` (it listens on port 8080).

## How to test

PowerShell:

    Invoke-RestMethod -Uri "http://localhost:8080/api/ai/chat?message=Hello"
    Invoke-RestMethod -Method Post -Uri http://localhost:8080/api/ai/chat -ContentType "application/json" -Body '{"message":"Hello"}'

curl:

    curl.exe -s -G http://localhost:8080/api/ai/chat --data-urlencode "message=Hello"

Postman: send GET to `http://localhost:8080/api/ai/chat?message=Hello`, or POST to `http://localhost:8080/api/ai/chat` with a raw JSON body `{"message": "Hello"}`.
## Concepts

### ChatModel
`ChatModel` is the core Spring AI interface for talking to a chat-style language model. Its main method takes a `Prompt` (the messages and options) and returns a `ChatResponse`. Because the application codes against this interface, the same code can work with Ollama, OpenAI or another provider by changing the dependency and the configuration.

### OllamaChatModel
`OllamaChatModel` is the implementation of `ChatModel` for Ollama. It uses a low-level client (`OllamaApi`) to send HTTP requests to the Ollama server, converts the Spring AI messages into the format Ollama expects and converts the reply back into a `ChatResponse`. Its defaults (model name, temperature and so on) come from the `spring.ai.ollama.*` properties.

### ChatClient
`ChatClient` is a higher-level, fluent API built on top of a `ChatModel`. Instead of building a `Prompt` by hand, you write `chatClient.prompt().user(message).call().content()`. A `ChatClient.Builder` lets you set defaults such as a system prompt, and ChatClient also supports streaming, structured output and advisors. `ChatModel` is the engine and `ChatClient` is the convenient front end.

### Spring Boot auto-configuration
The Ollama starter (`spring-ai-starter-model-ollama`) lists auto-configuration classes in its `META-INF/spring/org.springframework.boot.autoconfigure.AutoConfiguration.imports` file. When `@SpringBootApplication` starts, Spring Boot reads those files and, if the conditions match (the classes are on the classpath and the properties allow it), it creates the beans for us. Here that means an `OllamaApi` and an `OllamaChatModel` built from `spring.ai.ollama.base-url` and `spring.ai.ollama.chat.model`, and a `ChatClient.Builder` bean built on that model. We never write `new OllamaChatModel(...)`. We only add the dependency and the properties.

### Constructor injection
`AiService` declares the `ChatClient.Builder` as a constructor parameter, and `AiController` declares the `AiService` the same way. Spring sees the single constructor and supplies the beans, so `@Autowired` is not needed. The fields are `final`, so the object cannot be used half-built, and the classes are easy to test because a mock can be passed in.

## Project structure

    src/main/java/com/craft/springai/
        SpringAiLabApplication.java   entry point (@SpringBootApplication)
        service/AiService.java        ChatClient-backed service
        controller/AiController.java  REST endpoint /api/ai/chat
    src/main/resources/application.properties
    docs/                             evidence of the tests