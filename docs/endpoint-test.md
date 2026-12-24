# Task 5: testing the AI endpoint

Date: 2026-12-24 10:53
Application: http://localhost:8080 , model: llama3.2:1b

## GET with PowerShell (Invoke-RestMethod)
Question: Explain what Spring AI is in two sentences.
```
Spring AI is a software development framework that provides an open and extensible way to build, deploy, and manage enterprise-level applications, particularly in the context of big data and machine learning. It offers a comprehensive set of tools and features that enable developers to create scalable, maintainable, and secure software systems, making it a popular choice for large-scale applications.
```

## GET with curl
Command: curl.exe -s -G http://localhost:8080/api/ai/chat --data-urlencode "message=What is dependency injection in one sentence?"
```
Dependency injection is a software design pattern where an object depends on another object or interface rather than creating it itself, allowing for more flexibility and testability.
```

## POST with JSON body (Invoke-RestMethod)
Body: {"message":"Greet AAU software engineering students in one sentence."}
```
Welcome to our University of Software Engineering, where we empower students to design, develop, and implement innovative software solutions with a strong foundation in computer science fundamentals.
```
