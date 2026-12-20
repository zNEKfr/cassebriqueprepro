# Breakout — a brick-breaker game in JavaFX with network play

Team project (6 students), Bachelor's in Computer Science (L2), Université Paris Cité, 2024–2025.

This is a classic brick-breaker game. The player moves a paddle to bounce the ball and destroy every brick on the screen. It has several levels, bonuses and maluses, special bricks, a blaster, and a client/server network mode.

## Features

- **Gameplay**: paddle and ball physics, and collision detection between the ball, the bricks and the paddle.
- **Levels**: several levels, each with its own brick layout, and increasing difficulty.
- **Brick types**: standard bricks, unbreakable bricks, and bonus bricks that drop power-ups.
- **Bonus system**: several bonus and malus effects, including a blaster.
- **Interface**: main menu, game settings, sound effects, and smooth animations.
- **Network mode**: a TCP game server that handles each client in its own thread and broadcasts messages to all connected clients.

## Technical highlights

- **Java with JavaFX**, built with **Gradle**.
- **MVC architecture**:
  - `Model/` contains the ball, paddle, bricks, bonuses and levels;
  - `View/` contains the rendering and the menu;
  - `Controller/` contains the game engine, collisions, input, levels, bonuses, time and audio.
- **Brick hierarchy**: `Brick` is the parent class of `StandardBrick`, `UnbreakableBrick` and `BonusBrick`.
- **Networking**: `ServerSocket`, one thread per client, and broadcasting to all clients.

## Run

Requirements: JDK 17 or later. The Gradle wrapper is included.

```bash
cd Jeu/breakout
./gradlew run          # on Windows: gradlew.bat run
```

## Team

Leny Sokou, Anistan Antony Amalathas, Rayane Kacemi, Thanus Nanthagopalan, Kenz Bounzou, Kenny Penelope. Original repository hosted on the university's GitLab.
