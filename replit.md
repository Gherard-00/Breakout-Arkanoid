# Breakout Arkanoid - Java Swing Game

## Overview
A classic Breakout/Arkanoid game built with Java Swing for a school project. The player controls a paddle to bounce a ball and destroy bricks.

## Project Structure
- `Main.java` - Contains all game classes:
  - `Main` - Entry point, creates the game window (JFrame)
  - `MapGenerator` - Generates and manages the brick grid with colored rows
  - `Gameplay` - Main game logic, handles rendering, physics, and user input

## How to Run
```bash
javac Main.java && java Main
```

## Game Features
- **Lives System**: Start with 3 lives, lose one when ball falls (fixed bug where lives decreased continuously)
- **Level System**: Complete levels by destroying all bricks, speed increases each level
- **Score Counter**: Earn 10 points per brick multiplied by level number
- **Visual Improvements**: Gradient colors for paddle and ball, colored brick rows, anti-aliasing
- **Start Screen**: Welcome screen with instructions before game starts
- **Controls**:
  - Left/Right Arrow Keys: Move paddle
  - Enter: Start game / Continue after losing life / Restart after game over

## Technical Details
- Built with Java Swing (javax.swing, java.awt)
- Uses Timer for game loop (ActionListener)
- KeyListener for player input
- Rectangle collision detection for ball-brick and ball-paddle interactions
- State management with boolean flags (gameStarted, waitingToContinue, gameOver, levelComplete)
- Graphics2D with RenderingHints for smoother graphics
- GradientPaint for visual effects

## User Preferences
- No comments in code (as requested)
- Spanish language for in-game text
- Object-oriented programming approach
- Knowledge level: OOP, structured programming (C++), programming fundamentals

## Recent Changes
- Fixed critical bug: lives no longer decrease continuously when ball falls
- Added state management to properly handle game states
- Added start screen with instructions
- Improved graphics with gradients and colors
- Enhanced collision detection
- Ball direction changes based on paddle hit position
- Smoother paddle movement
