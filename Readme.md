# 🎮 Chinese Chess Game System

A feature-rich Chinese Chess (Xiangqi) game system developed as a course project for **CS109 at Southern University of Science and Technology (SUSTech)**.

This project was selected as **one of only two showcased projects** in a class of **150+ students**, recognizing its completeness, user experience, and implementation quality.

## 📖 Overview

Chinese Chess Game System is an interactive Xiangqi application that supports account login, game saving and loading, replay playback, and multiple gameplay modes. The project aims to provide a complete local Chinese Chess experience with clear rule validation, smooth user interaction, and practical AI gameplay.

## ✨ Features

### 👤 Account System

- 👤 User registration and login
- 🎮 Personalized access to saved games and replay records

### 🎯 Multiple Gameplay Modes

- ⏱️ **Timed Mode**  
  Play Chinese Chess under time constraints.

- 🤖 **Human vs AI Mode**  
  Play against an AI opponent implemented with a greedy algorithm.

- 🔥 **Hot-seat Mode**  
  Two players can play against each other on the same device.

- 📚 **Classic Endgames Mode**  
  Practice classic Xiangqi endgame scenarios.

### 💾 Save and Load

- 💾 Save unfinished games
- 🎯 Load previous game states and continue playing

### 🎬 Replay System

- 🎥 Record moves during gameplay
- ▶️ Replay completed games step by step
- 🔍 Review previous matches for analysis and demonstration

### ✅ Piece Rule Validation

- ♞ Implemented movement logic for different Xiangqi pieces
- 🚫 Prevents illegal moves based on Chinese Chess rules
- ✅ Ensures valid gameplay flow

### 🎨 User Interface

- 🎯 Designed an intuitive and interactive game interface
- 🎨 Provides clear board visualization and piece movement feedback
- ⚡ Improves overall usability and gameplay experience

## 👨‍💻 My Contributions

I was mainly responsible for:

- 🎨 UI design and implementation
- ♟️ Chinese Chess piece movement rule logic
- 🎬 Replay module design and development
- 🔗 Integration of user interactions with core gameplay logic

## 🤖 AI Strategy

The Human-vs-AI mode uses a greedy algorithm. The AI evaluates available moves based on immediate board advantage, such as capturing valuable opponent pieces and improving the current game state.

## ⭐ Project Highlights

- 🎓 Developed as a **CS109 course project at Southern University of Science and Technology**
- 🏆 Selected as **one of two showcased projects** among **150+ students**
- 🎮 Implemented a complete Chinese Chess game workflow, including login, gameplay, save/load, and replay
- 🚀 Designed and implemented key gameplay logic and UI modules
- 🎯 Supported four different gameplay modes for a richer user experience
## 📁 Project Structure

```text
Chinese-Chess-Game/
├── src/main/
│   ├── xiangqi/                    # Main application package
│   │   ├── XiangqiApplication.java # Application entry point
│   │   ├── LoginFrame.java         # Login interface
│   │   ├── ReplayFrame.java        # Replay/Save management interface
│   │   ├── SaveRepo.java           # Save/Load game state
│   │   ├── UserRepository.java     # User authentication
│   │   │
│   │   ├── audio/
│   │   │   └── MusicManager.java   # Background music management
│   │   │
│   │   ├── frame/                  # UI Panels
│   │   │   ├── RootFrame.java      # Main window
│   │   │   ├── CompePanel.java     # Game mode selection
│   │   │   ├── ExplorePanel.java   # Explore/Tutorial panel
│   │   │   └── SettingsPanel.java  # Settings panel
│   │   │
│   │   ├── Game/                   # Game logic
│   │   │   ├── GameFrame.java      # Base game window
│   │   │   ├── HotSeatFrame.java   # Two-player mode
│   │   │   ├── LimitGame.java      # Timed game mode
│   │   │   ├── VScomputer.java     # Human vs AI mode
│   │   │   └── LoadingMode.java    # Endgame mode
│   │   │
│   │   ├── model/                  # Core game logic
│   │   │   ├── ChessBoardModel.java    # Board state & rules
│   │   │   ├── MoveRecorder.java      # Move history for display
│   │   │   ├── ReplayRecorder.java    # Replay system
│   │   │   ├── Huifang.java           # Replay playback
│   │   │   │
│   │   │   ├── ai/
│   │   │   │   ├── AiPlayer.java           # AI base class
│   │   │   │   ├── GreedyAiPlayer.java     # Greedy algorithm AI
│   │   │   │   ├── RandomAiPlayer.java     # Random move AI
│   │   │   │   └── Move.java               # Move representation
│   │   │   │
│   │   │   └── piece/               # Piece definitions
│   │   │       ├── AbstractPiece.java
│   │   │       ├── GeneralPiece.java
│   │   │       ├── AdvisorPiece.java
│   │   │       ├── ElephantPiece.java
│   │   │       ├── HorsePiece.java
│   │   │       ├── ChariotPiece.java
│   │   │       ├── CannonPiece.java
│   │   │       └── SoldierPiece.java
│   │   │
│   │   └── ui/                  # UI Components
│   │       ├── ChessBoardPanel.java     # Board rendering
│   │       ├── BackgroundPanel.java     # Background image
│   │       ├── MenuButton.java
│   │       ├── RoundButton.java
│   │       ├── CardButton.java
│   │       ├── MoveTagColumn.java       # Move list display
│   │       ├── RoundMoveLabel.java
│   │       ├── PauseOverlay.java        # Game pause menu
│   │       ├── PauseOverlay2.java       # Alternative pause menu
│   │       └── RulesImageDialog.java    # Rules display
│   │
│   └── resources/
│       ├── images/
│       │   ├── Mainpicture/         # Main menu background
│       │   ├── menuPicture/         # Button images
│       │   ├── Classical/           # Endgame scenario images
│       │   ├── 1001/               # Game pieces
│       │   ├── env/                # Environment images
│       │   └── save-and-load/      # Save/load UI images
│       └── sounds/                 # Background music files
│
├── src/test/java/                 # Unit tests
├── pom.xml                        # Maven configuration
├── user.txt                       # User credentials file
├── password.txt                   # Password storage
├── saves/                         # Saved game files
├── README.md
└── ...
```

## 🚀 Getting Started

### 📋 Prerequisites

- 📦 **Java Development Kit (JDK)** 8 or higher
- 🔧 **Maven** 3.6+ (for building)

### ⬇️ Installation

Clone the repository:

```bash
git clone https://github.com/your-username/chinese-chess-game.git
cd Chinese-Chess-Game
```

### ▶️ Run the Project

**Method 1: Using Maven**

```bash
# Compile and run
mvn clean compile
mvn exec:java -Dexec.mainClass="xiangqi.XiangqiApplication"
```

**Method 2: Direct Compilation and Execution**

```bash
# Compile
javac -encoding UTF-8 -d target/classes -sourcepath src/main/xiangqi $(find src/main/xiangqi -name "*.java")

# Run
java -cp target/classes xiangqi.XiangqiApplication
```

### 📂 Game Files

- **user.txt** - Stores registered usernames
- **password.txt** - Stores user passwords (plaintext, for educational purposes)
- **saves/** - Directory containing saved game files

## 🕹️ How to Play

1. **Register/Login** 🔑 - Create an account or log in with existing credentials
2. **Select Game Mode** 🎮:
   - ⏱️ **Timed Mode** - Play with time constraints
   - 🤖 **Human vs AI** - Challenge the greedy algorithm AI
   - 🔥 **Hot-seat Mode** - Two-player local multiplayer
   - 📚 **Classic Endgames** - Practice famous endgame scenarios
3. **Save/Load** 💾 - Save your progress and resume later from the main menu
4. **Replay** 🎬 - Review completed games move by move

## 📸 Screenshots

Game interface screenshots:

| Main Menu | Game Board | Settings |
|-----------|-----------|-----------|
| ![Main Menu Background](src/main/resources/images/Mainpicture/bg.png) | ![Game Mode - Robot](src/main/resources/images/Mainpicture/robot.png) | ![Settings](src/main/resources/images/Mainpicture/gear.png) |

| Hot-seat Mode | Tutorial | Save/Load |
|-----------|-----------|-----------|
| ![Hot-seat Mode](src/main/resources/images/Mainpicture/hotseat.png) | ![Tutorial](src/main/resources/images/Mainpicture/tutorial.jpg) | ![Save/Load Interface](src/main/resources/images/Mainpicture/img.png) |

## 🔮 Future Improvements

- 🧠 Improve AI strategy with minimax and alpha-beta pruning
- 🌐 Add online multiplayer support
- ⏩ Enhance replay controls with faster forward/backward
- 🎚️ Add difficulty levels for AI mode
- ✨ Improve UI animations and visual effects
- 🔊 Add sound effects for game events
- 🔐 Implement a more secure user authentication system

## 📜 License

This project is for educational purposes.
You may modify the license section according to your needs.