# Rest Clients Demo - Spring Boot

This project demonstrates how to use **Spring Boot 3+** with different REST client approaches (`RestClient` and `WebClient`) to interact with an external REST API — in this case, [JSONPlaceholder](https://jsonplaceholder.typicode.com).

It exposes a simple REST API (`/api/v1/posts`) that proxies CRUD operations (`GET`, `POST`, `PUT`, `DELETE`) to the external service.

---

## 🚀 Features

* **Spring Boot 3+** application
* Demonstrates both:

    * `RestClient` (synchronous, blocking style)
    * `WebClient` (reactive, non-blocking style with declarative HTTP interface)
* CRUD endpoints for `Post` entity
* Configurable base URL for external API
* Error handling for client and server errors

---

## 📦 Project Structure

```
src/main/java/org/spring/restclientsdemo
│
├── controller
│   └── PostController.java   # REST controller exposing endpoints
│
├── rest/client
│   └── PostSyncService.java  # Service using RestClient directly
│
├── jsonplaceholder
│   └── JsonPlaceholderService.java # Declarative client interface
│
├── config
│   └── JsonPlaceholderConfig.java # Configures RestClient + WebClient beans
│
└── model
    └── Post.java             # DTO for posts
```

---

## ⚙️ Configuration

Set the base URL of the external API in `application.yml` or `application.properties`:

```yaml
rest-client:
  url: https://jsonplaceholder.typicode.com
```

---

## ▶️ Running the Application

1. Clone the repository.
2. Build with Maven or Gradle:

   ```bash
   ./mvnw spring-boot:run
   ```

   or

   ```bash
   ./gradlew bootRun
   ```
3. The app will start on [http://localhost:8080](http://localhost:8080).

---

## 🌐 API Endpoints

Base URL: `/api/v1/posts`

| Method | Endpoint | Description             |
| ------ | -------- | ----------------------- |
| GET    | `/`      | Fetch all posts         |
| GET    | `/{id}`  | Fetch post by ID        |
| POST   | `/`      | Create a new post       |
| PUT    | `/{id}`  | Update an existing post |
| DELETE | `/{id}`  | Delete a post           |

---

## 📖 Example Usage

### Get All Posts

```bash
curl http://localhost:8080/api/v1/posts
```

### Get Post by ID

```bash
curl http://localhost:8080/api/v1/posts/1
```

### Create a Post

```bash
curl -X POST http://localhost:8080/api/v1/posts \
  -H "Content-Type: application/json" \
  -d '{"title": "Hello", "body": "World", "userId": 1}'
```

### Update a Post

```bash
curl -X PUT http://localhost:8080/api/v1/posts/1 \
  -H "Content-Type: application/json" \
  -d '{"title": "Updated", "body": "Text", "userId": 1}'
```

### Delete a Post

```bash
curl -X DELETE http://localhost:8080/api/v1/posts/1
```

---

## 🔄 Switching Between Clients

* By default, `PostController` uses the **WebClient-based** `JsonPlaceholderService` bean (`@Qualifier("web-client")`).
* You can switch to the `RestClient`-based implementation (`@Qualifier("rest-client")`) by changing the qualifier in `PostController`.

---

## ⚖️ RestClient vs WebClient

| Feature             | RestClient 🧱 (Blocking)                             | WebClient ⚡ (Non-blocking)                         |
| ------------------- | ---------------------------------------------------- | -------------------------------------------------- |
| **Style**           | Synchronous, blocking                                | Reactive, asynchronous                             |
| **Thread Usage**    | One thread per request                               | Few threads handle many requests                   |
| **Best for**        | Simpler apps, synchronous flows, legacy integrations | High-concurrency apps, streaming, microservices    |
| **Learning Curve**  | Low (familiar if used RestTemplate)                  | Higher (requires Reactor / reactive understanding) |
| **Error Handling**  | Straightforward, exceptions propagate                | Reactive error handling (`onError*`)               |
| **Performance**     | Fine for low/medium concurrency                      | Scales better under load                           |
| **Replacement for** | `RestTemplate`                                       | `AsyncRestTemplate` (deprecated)                   |

✅ **Use `RestClient`** if you’re writing a **traditional blocking Spring MVC app** or need straightforward synchronous code.
✅ **Use `WebClient`** if you’re building a **reactive WebFlux app**, or need **non-blocking, high-performance I/O** (like APIs under heavy load, SSE, WebSockets).

---

## ✅ Tech Stack

* Java 17+
* Spring Boot 3+
* Spring Web / WebFlux
* Lombok
* JSONPlaceholder API (mock REST API for testing)

---

## 📌 Notes

* `RestClient` is the **new synchronous client** introduced in Spring Framework 6 (replacement for `RestTemplate`).
* `WebClient` provides **non-blocking, reactive HTTP calls** and integrates with Project Reactor.
* Both approaches are showcased in this project for comparison.

---