<div align="center">

<img src="docs/banner.png" alt="Pac-Man Battle Royale" width="100%">

**A two-player, head-to-head Pac-Man game. Share one maze, grab the power pellet, eat your friend.**

![Java](https://img.shields.io/badge/Java-Swing-f89820?style=for-the-badge&logo=openjdk&logoColor=white)
![Players](https://img.shields.io/badge/Players-2-ffd600?style=for-the-badge)
![AP CS A](https://img.shields.io/badge/AP_CS_A-Q2_Project-3250ff?style=for-the-badge)

</div>

> [!NOTE]
> This README was generated with AI (Claude). The game's code was written by us.

<br>

<table>
  <tr>
    <td align="center"><img src="docs/title.png" width="260"><br><sub><b>Title screen</b></sub></td>
    <td align="center"><img src="docs/gameplay.png" width="260"><br><sub><b>In the maze</b></sub></td>
    <td align="center"><img src="docs/roundover.png" width="260"><br><sub><b>Round over and stats</b></sub></td>
  </tr>
</table>

## 🕹️ Quick start

You need Java 8 or newer. From the project folder:

```bash
javac *.java
```

```bash
java Runner
```

> [!NOTE]
> Start the game from the project folder. The font and everything in `images/` and `sounds/` are loaded with relative paths.
>
> The game needs an audio output device. Without one it prints a message and closes.

## 🎮 Controls

|  | 🟡 Player 1 | 🔵 Player 2 |
|:--|:--:|:--:|
| **Move** | <kbd>W</kbd> <kbd>A</kbd> <kbd>S</kbd> <kbd>D</kbd> | <kbd>↑</kbd> <kbd>←</kbd> <kbd>↓</kbd> <kbd>→</kbd> |

| Key | Action |
|:--:|:--|
| <kbd>Esc</kbd> | Close the Help or Settings menu |
| <kbd>9</kbd> | Debug: end the round (both players +3), or start the next one |

## 🍒 How to play

Both players start on opposite sides of the maze. Each round ends when someone gets eaten.

| | |
|:--:|:--|
| <img src="images/pellet.png" width="24"> | **Pellets** fill the maze and refill when they run out. |
| <img src="images/pelletBig.png" width="32"> | **Power pellets** make you big and a little faster. A big Pac-Man eats a small one on contact. Two big ones just bounce off each other. |
| <img src="images/cherry.png" width="32"> | **Fruit** pops up every few seconds: cherry, strawberry, orange, apple and melon. |
| <img src="images/ghostRed.png" width="32"> | **Ghosts** chase whoever is closest, each in its own way. Touch one while small and you lose the round. While big, you can eat them. An eaten ghost comes back somewhere else after 3 seconds. |

Every round gets harder: power-ups wear off sooner and fruit shows up more often.

## 🏆 Scoring

| Event | Points |
|:--|:--:|
| Your opponent gets caught by a ghost | **+3** |
| Eat your opponent | **+4** <sub>(3 for surviving, 1 bonus)</sub> |
| Eat a fruit | **+1** |
| Eat a ghost | **+1** |

**First to 25 points wins.** If both players finish on the same score, it is a tie.

## 🗂️ Project structure

```text
q2project/
├── Runner.java        Entry point, opens the 800x800 window
├── Screen.java        JPanel: keyboard input, painting and the game loop
├── PacMan.java        Game logic: rounds, movement, collisions, pellets, fruit, scoring
├── Player.java        One Pac-Man: position, speed, big mode, death animation, stats
├── Menu.java          Title, Help, Settings, Round Over and Game Over screens
├── Environment.java   One maze tile (16x16 grid of 50 px tiles)
├── Pellet.java        Pellets and power pellets
├── Fruit.java         Bonus fruit
├── Ghost.java         Ghosts: chasing, getting eaten and respawning
├── Stopwatch.java     Timer for rounds, fruit and power-ups
├── PacManFont.ttf     Pixel font for all on-screen text
├── images/            Maze, pellets, fruit, ghosts and the stats table
└── sounds/            Sound effects and music (WAV)
```

## 🚧 Roadmap

- [x] Two-player movement with wall collision and tunnel wrap
- [x] Pellets, power pellets and fruit
- [x] Player vs. player combat
- [x] Rounds, scoring, stats screen and game over
- [x] Ghosts: movement, drawing and pathfinding
- [x] Sound effects and music
- [ ] In-game score display

## 👾 Credits

Made by **Doggo252** and **Milodyno** for AP Computer Science A.
