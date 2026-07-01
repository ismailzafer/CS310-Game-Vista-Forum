# CS310 - Game Vista Forum

The term project for the CS310 - Mobile Application Development course taken at 2023-2024 fall term. This repository contains the source code for the project, which has been coded with Java, using Spring Tool Suite and MongoDB.

## About

**Game Forum** (internally named GameVista) is a REST API backend for a game discussion forum. Users can register, create posts about specific games, reply to posts, and browse discussions filtered by user or by game.

## Features

- **Users**: registration with username/password/email/gender, duplicate-username validation.
- **Posts**: create posts tied to a game and a user, list all posts, list posts by user, list posts by game, delete posts.
- **Replies**: reply to a post, list replies by post, list replies by user, delete a reply by ID.
- **Bulk operations**: delete all posts / all replies.
- All write operations return a `Notification` object with a status message and timestamp.

## Tech Stack

- Java 17
- Spring Boot 3.0.6 (`spring-boot-starter-web`, `spring-boot-starter-data-mongodb`)
- MongoDB
- Maven (with the Maven Wrapper)
- Developed with Spring Tool Suite (STS)

## Running the project

1. Make sure a local MongoDB instance is running on `localhost:27017` (see `src/main/resources/application.properties`; the app connects to a database named `GameVista`).
2. Build and run with the Maven wrapper:

```bash
./mvnw spring-boot:run
```

The API is served under the `/GameVistaService/gamevista` context path, e.g. `GET /GameVistaService/gamevista/getAllPost`.

## API Overview

| Method | Endpoint | Description |
|---|---|---|
| GET | `/gamevista/users` | List all users |
| POST | `/gamevista/insertUser` | Register a new user |
| GET | `/gamevista/getAllPost` | List all posts |
| POST | `/gamevista/insertPost` | Create a post |
| GET | `/gamevista/getAllPostsOfaUser/{userName}` | List posts by user |
| GET | `/gamevista/getAllPostsbyGame/{game}` | List posts by game |
| DELETE | `/gamevista/deletePost/{id}` | Delete a post |
| DELETE | `/gamevista/deleteAllPosts` | Delete all posts |
| GET | `/gamevista/getAllReplies` | List all replies |
| POST | `/gamevista/insertReply` | Reply to a post |
| GET | `/gamevista/getAllRepliessbyPost/{postid}` | List replies by post |
| GET | `/gamevista/getAllRepliesOfaUser/{userName}` | List replies by user |
| DELETE | `/gamevista/deleteReplybyId/{replyId}` | Delete a reply |
| DELETE | `/gamevista/deleteAllReplies` | Delete all replies |
