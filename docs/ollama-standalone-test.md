# Task 1: Ollama tested independently of Spring

Date: 2026-12-24 10:41
Model: llama3.2:1b

## Installed models (ollama list)
```
NAME           ID              SIZE      MODIFIED      
llama3.2:1b    baf6a787fdff    1.3 GB    4 minutes ago
```

## Test 1: Ollama CLI
Command: ollama run llama3.2:1b "In two sentences, explain what a large language model is."
```
A large language model is a type of artificial intelligence (AI) that uses complex algorithms and massive amounts of data to learn the patterns and relationships within language, allowing it to generate human-like responses to a wide range of questions and prompts. These models can be trained on vast amounts of text data, including books, articles, and online conversations, and can be fine-tuned to understand specific topics and domains, enabling them to provide accurate and informative responses.
```

## Test 2: Ollama REST API (POST http://localhost:11434/api/generate)
Prompt: Name three uses of Java in backend development.
```
Here are three uses of Java in backend development:

1. **Spring Framework**: The Spring Framework is a popular open-source framework for building enterprise-level web applications in Java. It provides a comprehensive set of tools and libraries for architecture, security, and testing, making it an ideal choice for building complex web applications.

2. **Java API for Microservices (JAX-RS)**: The Java API for Microservices (JAX-RS) is a Java standard for building RESTful web services that can be used as a building block for microservices architectures. It provides a simple and intuitive way to define APIs and interact with them from client applications.

3. **Java-based Data Processing and Business Intelligence Tools**: Java is widely used in data processing and business intelligence applications, including data warehousing, data integration, and data visualization tools. Examples of such tools include Apache Hadoop, Apache Spark, and Informatica PowerCenter, which are built using Java and can leverage its robust data processing capabilities.
```

Conclusion: the model runs and answers on its own, so any later problem is in the Spring code or configuration, not in Ollama.
