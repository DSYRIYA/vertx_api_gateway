# Vert.x API Gateway

This project is a simple asynchronous API Gateway built using Vert.x.

## Features

- Receives HTTP requests on `/aggregate`
- Makes two external API calls in parallel using `WebClient`
- Combines the responses using `CompositeFuture`
- Returns a single JSON response
- Handles API errors gracefully
- Includes basic test cases

## Technologies Used

- Java 17
- Vert.x
- Vert.x Web
- Vert.x Web Client
- Maven
- JUnit 5

## API Endpoint

**GET** `/aggregate`

### Sample Response

```json
{
  "post_title": "sunt aut facere repellat provident occaecati excepturi optio reprehenderit",
  "author_name": "Leanne Graham"
}
```

## Run the Project

1. Clone the repository.
2. Open the project in IntelliJ IDEA.
3. Reload Maven dependencies.
4. Run `Main.java`.
5. Open Postman or a browser and call:

```
http://localhost:8080/aggregate
```

## Testing

Run `GatewayTest.java` to execute the basic test cases.
