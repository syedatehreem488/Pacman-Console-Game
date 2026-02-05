# Pacman Game (Java Console)

A simple **Pacman-inspired console game** built in **Java** using **OOP principles** such as **abstraction, inheritance, and polymorphism**.  
The game runs in the terminal and allows the player to control Pacman while avoiding ghosts.

---

## Features
- **Pacman Movement**: Controlled via keyboard input (`U`, `D`, `L`, `R`, `Q`).
- **Ghosts**: Random walkers that move unpredictably.
- **Maze**: Walls (`#`), food (`.`), and open paths.
- **Scoring System**: +10 points for each food pellet eaten.
- **Lives System**: Pacman starts with 3 lives.
- **Win/Lose Conditions**:
  - Win: Eat all food pellets.
  - Lose: Collide with ghosts 3 times.

---

## Controls
- `U` → Move Up  
- `D` → Move Down  
- `L` → Move Left  
- `R` → Move Right  
- `Q` → Quit Game  

---

## Technologies Used
- **Java** (JDK 8+)
- **Object-Oriented Programming**
  - Abstraction (`Walker` base class)
  - Inheritance (`RandomWalker`, `DirectedWalker`)
  - Polymorphism (different `move()` implementations)
- **Console Rendering** (ASCII maze)

---

## Getting Started

### Prerequisites
- Install **Java JDK 8+**
- Any IDE IntelliJ

---

## Future Improvements
- Add multiple difficulty levels.
- Implement smarter ghost AI.
- Add power-ups (e.g., Pacman can eat ghosts).
- Save high scores to a file.
