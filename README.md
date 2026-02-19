Ghost Traffic Controller 🚦
A high-concurrency, real-time traffic simulation system built to demonstrate advanced backend synchronization and asynchronous data streaming. This project moves beyond standard CRUD applications by implementing a continuous server-side heartbeat and a tri-state traffic logic engine.

🚀 Overview
Developed in early 2026, the Ghost Traffic Controller manages a complex bi-directional 4-way junction. The system utilizes a 100ms heartbeat to calculate vehicle coordinates and push live state updates to a dynamic frontend visualization via WebSockets.

🛠️ Tech Stack
Language: Java 21

Framework: Spring Boot

Communication: WebSockets (STOMP + SockJS)

Concurrency: ConcurrentHashMap for thread-safe state management

Frontend: HTML5 Canvas API & JavaScript

✨ Key Features
Real-Time Simulation Engine: A dedicated @Scheduled task calculates and broadcasts vehicle positions every 100 milliseconds.

Bi-Directional 4-Way Junction: Manages 20+ unique vehicle entities moving in opposite directions across horizontal and vertical roads.

Tri-State Traffic Logic: A synchronized state machine controlling:

Horizontal Flow: East-West green phase.

Vertical Flow: North-South green phase.

Pedestrian Mode: An "all-red" signal that triggers a "WALK" indicator for ghost pedestrians.

Collision Avoidance: Intelligent stopping logic ensures vehicles respect signal phases and lane boundaries to prevent gridlock.

🏗️ Architecture
The system is built on a clean, decoupled architecture:

Model: Defines Vehicle (ID, coordinates, velocity, lane) and TrafficLight entities.

Service (The Brain): The TrafficEngine manages the simulation loop, handles concurrency, and broadcasts the global "City State."

Visualization: A Canvas-based frontend interprets JSON payloads and renders neon-styled "Ghost" visuals with real-time glow effects.

🚦 Getting Started
Prerequisites: Ensure you have Java 21 and Maven installed.

Clone the Repository: git clone https://github.com/JanardhanPavan/GhostTrafficController.git

Run the Application: Execute TrafficControllerApplication.java from your IDE (Eclipse).

View Simulation: Open your browser to http://localhost:8080/index.html.

📈 Roadmap
Emergency Vehicle Logic: Implement high-priority vehicles (Police/Ambulance) that override signal states.

Persistence Layer: Integrate PostgreSQL or Redis to log traffic patterns and performance metrics.

Author: Pavan
Initial Project Start: January 29, 2026
