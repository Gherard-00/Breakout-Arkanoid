# Breakout Arkanoid - Java Swing Game

## Overview
A classic Breakout/Arkanoid game built with Java Swing for a school project. The player controls a paddle to bounce a ball and destroy bricks.

## Project Structure
- `Main.java` - Contains all game classes:
  - `Main` - Entry point, creates the game window (JFrame)
  - `MapGenerator` - Generates and manages the brick grid
  - `Gameplay` - Main game logic, handles rendering, physics, and user input

## How to Run
```bash
javac Main.java && java Main
```

## Game Features
- **Lives System**: Start with 3 lives, lose one when ball falls
- **Level System**: Complete levels by destroying all bricks, speed increases each level
- **Score Counter**: Earn 5 points per brick destroyed
- **Controls**:
  - Left/Right Arrow Keys: Move paddle
  - Enter: Start game / Continue after losing life / Restart after game over

## Technical Details
- Built with Java Swing (javax.swing, java.awt)
- Uses Timer for game loop (ActionListener)
- KeyListener for player input
- Rectangle collision detection for ball-brick and ball-paddle interactions

## User Preferences
- No comments in code (as requested)
- Spanish language for in-game text
- Object-oriented programming approach

## Recent Changes
- Initial setup of Java Swing Breakout game
