# Rubik's Cube Solver using IDA*

A full-stack web application that solves scrambled Rubik's Cube configurations using the **Iterative Deepening A\*** (**IDA\***) search algorithm and visualizes the solution process through an interactive user interface.

## Features

- Solve arbitrary Rubik's Cube configurations using the IDA* search algorithm.
- Efficient heuristic-based search for reduced memory usage compared to traditional A*.
- Interactive cube visualization and move playback.
- REST API communication between frontend and backend.
- Step-by-step solution generation and display.

## Tech Stack

### Frontend
- React.js
- JavaScript
- CSS

### Backend
- Java
- Spring Boot
- REST APIs

### Algorithms
- IDA* Search Algorithm
- Heuristic Evaluation Functions
- Cube State Representation and Move Generation

## Project Structure

```text
Rubix_Proj/
│
├── rubikFront/      # React frontend
├── rubiksolver/     # Spring Boot backend
└── .github/
```

## How It Works

1. The user provides a scrambled cube state.
2. The backend converts the cube into an internal state representation.
3. The IDA* algorithm performs iterative deepening searches using heuristic estimates.
4. Once a solution path is found, the move sequence is returned through REST APIs.
5. The frontend visualizes each move and displays the solving process.

## Running Locally

### Backend

```bash
cd rubiksolver
./mvnw spring-boot:run
```

### Frontend

```bash
cd rubikFront
npm install
npm run dev
```

## Future Improvements

- Support for larger cube sizes (4x4, 5x5).
- Multiple solving algorithms for comparison.
- Move count optimization.
- Scramble generator and benchmarking tools.

## Author

Rachamallu Nikhil Reddy

GitHub: `rachamalluNikhil`
