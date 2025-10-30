# Pacman
A faithful recreation of the classic Pacman arcade game built entirely in Java.

## 🎮 Features

- **Classic Gameplay**: Faithful reproduction of original Pacman mechanics
- **Ghost AI**: All four ghosts with their unique behaviors (Blinky, Pinky, Inky, Clyde)
- **Power Pellets**: Temporary ghost vulnerability and scoring opportunities
- **Lives System**: Traditional 3-life system with extra lives at 10,000 points
- **Fruit Bonuses**: Appearing fruits for extra points
- **Score Tracking**: Real-time score display and high score persistence

## 🚀 Technologies Used

- **Java 25** - Core programming language
- **Java Swing** - GUI and rendering
- **Java AWT** - Event handling and graphics
- **Object-Oriented Design** - Clean, modular architecture

## 📋 Prerequisites

- Java JDK 25 or later
- Git (for cloning the repository)

## 🔧 Installation & Setup

1. **Clone the repository**
   ```bash
   git clone https://github.com/yourusername/pacman-clone-java.git
   cd pacman-clone-java
Compile the project

bash
javac -d bin src/**/*.java
Run the game

bash
java -cp bin com.pacman.Main
🎯 How to Play
Use Arrow Keys to control Pacman

Navigate through the maze eating dots

Avoid ghosts while they're dangerous

Eat Power Pellets to temporarily turn ghosts vulnerable

Eat vulnerable ghosts for bonus points

Collect fruits for extra points

Clear all dots to advance to the next level

🏗️ Project Structure
text
pacman-clone-java/
├── src/
│   ├── entities/
│   │   ├── Pacman.java
│   │   ├── Ghost.java
│   │   ├── Blinky.java
│   │   ├── Pinky.java
│   │   ├── Inky.java
│   │   └── Clyde.java
│   ├── game/
│   │   ├── GameEngine.java
│   │   ├── GameBoard.java
│   │   ├── CollisionDetector.java
│   │   └── ScoreManager.java
│   ├── graphics/
│   │   ├── GamePanel.java
│   │   ├── SpriteLoader.java
│   │   └── AnimationManager.java
│   └── Main.java
├── assets/
│   ├── sprites/
│   ├── sounds/
│   └── maps/
├── bin/
└── README.md
🎨 Screenshots
(Add your game screenshots here)

https://assets/screenshots/gameplay.png

🕹️ Controls
Key	Action
↑	Move Up
↓	Move Down
←	Move Left
→	Move Right
P	Pause Game
R	Restart Game
ESC	Quit Game
🔄 Future Enhancements
Multiple maze layouts

Custom level editor

Online high score leaderboard

Sound effects and background music

Mobile device support

Multiplayer mode

🤝 Contributing
Contributions are welcome! Please feel free to submit pull requests or open issues for bugs and feature requests.

Fork the project

Create your feature branch (git checkout -b feature/AmazingFeature)

Commit your changes (git commit -m 'Add some AmazingFeature')

Push to the branch (git push origin feature/AmazingFeature)

Open a Pull Request

📄 License
This project is licensed under the MIT License - see the LICENSE file for details.

🙏 Acknowledgments
Original Pacman game by Namco

Java community for excellent documentation and resources

Contributors and testers

Note: This project is for educational purposes. Pacman is a trademark of Bandai Namco Entertainment.
