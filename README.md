


# 🚗 Top-View Car Racing Game (Java Swing)

A simple and fun **top-view car racing game** built entirely using **Java Swing**, with no external images or assets.
The player controls a car and avoids enemy cars by switching between lanes.
The game features smooth animations, collision detection, scoring, difficulty scaling, and keyboard controls.

---

## ✨ Features

* 🎮 **Three-lane racing gameplay**
* ⏱️ **Smooth 60 FPS game loop using Swing Timer**
* 🧱 **Collision detection using bounding boxes**
* 🚗 **Player lane-switching with left / right keys**
* 🟥 **Random enemy car spawning**
* 📈 **Score + increasing difficulty over time**
* ⏸️ **Pause & resume (P key)**
* 🔄 **Restart (R key)**
* ❌ **No external images or assets required**
* ✔️ Works in any IDE (IntelliJ / Eclipse / VS Code)

---

## 🧩 Project Structure

```
car-racing-game/
│
├── src/
│   └── racing/
│       ├── Main.java
│       ├── GameFrame.java
│       ├── GamePanel.java
│       ├── PlayerCar.java
│       ├── EnemyCar.java
│
├── README.md
└── .gitignore
```

---

## 🎯 Controls

| Key   | Action         |
| ----- | -------------- |
| **←** | Move Left      |
| **→** | Move Right     |
| **P** | Pause / Resume |
| **R** | Restart Game   |

---

## 🚀 How to Run

### **Using IntelliJ / Eclipse / VS Code**

1. Clone or download the project
2. Open the folder in your IDE
3. Make sure the source is inside:
   `src/racing/`
4. Run `Main.java`

### **Using Command Line**

```
cd src
javac racing/*.java
java racing.Main
```

---

## 🛠️ Technologies Used

* **Java 8+**
* **Swing (JFrame, JPanel, Timer)**
* **OOP (classes for player/enemy/game)**

---

## 📈 Gameplay Logic

* Player car stays at bottom; only horizontal movement allowed
* Enemy cars spawn randomly at the top
* Score increases every time an enemy passes off-screen
* Difficulty increases when score grows (faster enemies + quicker spawns)
* Collision ends the game and shows a restart prompt

---

## 📦 Future Enhancements (Optional)

* Add image sprites for cars & road
* Add sound effects (crash, engine)
* Add main menu + game over screen UI
* Add nitro boost or power-ups
* Add multiplayer mode (WASD vs arrow keys)


