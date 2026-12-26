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
