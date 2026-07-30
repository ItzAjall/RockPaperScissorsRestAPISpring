# Rock Paper Scissors REST API 🎮

A simple Rock Paper Scissors REST API built with **Spring Boot**.

This project is a practice project for building REST APIs using Spring Boot with a clean Controller-Service architecture.

## Features

- Play Rock Paper Scissors against CPU
- Random CPU move generation
- Automatic winner calculation
- JSON API responses
- Clean separation between Controller and Service layers
- Dependency Injection using Spring

## Technologies

- Java 17+
- Spring Boot
- Spring Web
- Maven

## Project Structure

```
src/main/java/com/example/rockpaperscissorsrestapispring

├── restcontroller
│   └── GameController.java
│
├── service
│   └── GameService.java
│
├── model
│   ├── GameRequest.java
│   └── GameResponse.java
│
└── enums
    ├── Choice.java
    └── Winner.java
```

## API

### Play Game

**POST**

```
/api/play
```

### Request

```json
{
    "userChoice": "ROCK"
}
```

Available choices:

```
ROCK
PAPER
SCISSORS
```

### Response

```json
{
    "userChoice": "ROCK",
    "cpuChoice": "PAPER",
    "winner": "CPU",
    "time": "2026-07-30T03:39:17"
}
```

## Game Rules

| User Choice | CPU Choice | Result |
|------------|------------|--------|
| ROCK | SCISSORS | USER |
| PAPER | ROCK | USER |
| SCISSORS | PAPER | USER |
| Same choice | Same choice | DRAW |
| Other cases | | CPU |

## Running the Project

Clone the repository:

```bash
git clone https://github.com/ItzAjall/RockPaperScissorsRestAPISpring.git
```

Enter the project:

```bash
cd RockPaperScissorsRestAPISpring
```

Run:

```bash
./mvnw spring-boot:run
```

The API will be available at:

```
http://localhost:80
```

## Example cURL Request

```bash
curl -X POST http://localhost:8080/api/play \
-H "Content-Type: application/json" \
-d '{"userChoice":"ROCK"}'
```

## Future Improvements

- Add game history
- Store results in database
- Add player scores
- Add frontend interface
- Add authentication

## License

MIT License
