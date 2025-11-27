# Breakout Arkanoid - Java Swing Game

## Overview
A classic Breakout/Arkanoid game built with Java Swing for a school project using professional OOP architecture.

## Project Structure (Arquitectura POO)
```
├── Main.java        - Entry point, creates JFrame
├── Entidad.java     - Abstract base class for all game entities
├── Pelota.java      - Ball class (extends Entidad)
├── Barra.java       - Paddle class (extends Entidad)
├── Bloque.java      - Brick class (extends Entidad)
└── GamePanel.java   - Main game panel, handles Timer, collisions, rendering
```

### Class Hierarchy
- **Entidad (Abstract)**: Base class with x, y, width, height, velX, velY properties and abstract update(), draw() methods
  - **Pelota**: Ball with physics, collision detection, speed management
  - **Barra**: Paddle with keyboard movement methods
  - **Bloque**: Brick with Color and destroyed boolean
- **GamePanel**: JPanel that manages Timer, ArrayList of entities, collisions, and game states

## How to Run
```bash
javac *.java && java Main
```

## Game Features
- **Lives System**: Start with 3 lives, lose one when ball falls
- **Level System**: Complete levels by destroying all bricks, speed increases each level
- **Score Counter**: Earn 10 points per brick multiplied by level number
- **Visual Improvements**: Gradient colors for paddle and ball, colored brick rows, anti-aliasing
- **Screens**: Start, Game Over, Level Completed, Life Lost
- **Controls**:
  - Left/Right Arrow Keys: Move paddle
  - Enter: Start game / Continue after losing life / Restart after game over

## Technical Details
- Java Swing (javax.swing, java.awt)
- Timer for game loop (ActionListener)
- KeyListener for player input
- Rectangle collision detection
- Graphics2D with RenderingHints for smoother graphics
- GradientPaint for visual effects
- ArrayList for managing Bloque objects

## User Preferences
- No comments in code
- Spanish language for in-game text
- Professional OOP architecture with inheritance
- Knowledge level: OOP, structured programming (C++), programming fundamentals

## Recent Changes
- Refactored to multi-file OOP architecture
- Created abstract Entidad class
- Separated Pelota, Barra, Bloque into individual classes
- GamePanel manages all game logic and entities
- Main only initializes JFrame
