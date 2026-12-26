<<<<<<< HEAD
# Concert Graph: artist recommendations by hops

A small full-stack project. The backend builds a graph of artists (edges = shared genre or shared listener) and runs BFS to find artists within N hops of a favorite. The React frontend shows the results grouped by hop distance.

## Run it in VS Code

Prerequisites: Java 17+, Maven, Node.js 18+.

1. Open the `concert-graph` folder in VS Code.
2. Terminal 1 (backend):
   cd backend
   mvn spring-boot:run
   Wait for "Started ConcertGraphApplication" on port 8080.
3. Terminal 2 (frontend):
   cd frontend
   npm install
   npm run dev
4. Open http://localhost:5173

Quick API check: http://localhost:8080/api/recommendations?artist=Radiohead&hops=2

## Project layout

backend/   Spring Boot API, graph + BFS
frontend/  Vite + React UI (proxies /api to port 8080)
=======
# Next-Show

Find artists close to your favorite, and the shows they play nearby.

Next Show treats artists as a graph. Two artists are connected when they share a genre or a listener. Pick an artist you love, choose how many hops away to search, and the app uses breadth-first search (BFS) to list every artist within that distance, starting with the closest.

## Features

- Builds an artist graph from genres and shared listeners
- Runs BFS from a chosen artist, up to 4 hops away
- Shows each result with the artist it connects through and why (shared genre or listeners)
- Spring Boot REST API with a React frontend

## Tech stack

- **Backend:** Java 17+, Spring Boot 3.2, Maven
- **Frontend:** React 18, Vite

## Getting started

Prerequisites: Java 17+, Maven, Node.js 18+.

### 1. Start the backend

```bash
cd backend
mvn spring-boot:run
```

Wait for `Started ConcertGraphApplication`. The API runs at http://localhost:8080.

### 2. Start the frontend

```bash
cd frontend
npm install
npm run dev
```

Open http://localhost:5173.

## API

| Endpoint | Description |
| --- | --- |
| `GET /api/artists` | List all artist names |
| `GET /api/recommendations?artist=Coldplay&hops=2` | Artists within N hops (1 to 4) |

## Project structure

```
backend/
  src/main/java/com/example/concertgraph/
    graph/      Artist graph and BFS
    catalog/    Sample artist data
    web/        REST controller
frontend/
  src/          React UI
```

## Sample data

The artists, genres, and listener IDs are made up for demonstration. The results don't reflect real listening habits.

## Roadmap

- Weight edges by the number of shared listeners
- Load artist data from a database or a music API (Spotify, Last.fm)
- Show upcoming concerts from a ticketing API (Ticketmaster, Bandsintown)
- Add unit tests for the BFS logic
>>>>>>> 96592a05a1e6ac17bc4188bc39204760f955ad86
