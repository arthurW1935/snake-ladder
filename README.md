# 🐍 Snake & Ladder: A Low-Level Design Project

This project is a console-based implementation of the classic Snake & Ladder game, built from the ground up with a strong focus on **Object-Oriented Programming (OOP)** and **Low-Level Design (LLD)** principles. The primary goal was not just to create a functional game, but to architect a system that is robust, flexible, and easily extensible.

-----

## ✨ Key Features

* **Dynamic Game Setup:** Configure the board size, number of players, and number of dice at the start of each game.
* **Human & Bot Players:** Play against friends or challenge AI-controlled bot players.
* **Ranked Gameplay:** The game continues until only one player is left, providing a full ranking of all participants from 1st to last.
* **Unique Game Instances:** Each new game features a randomly generated set of snakes and ladders, ensuring no two games are exactly alike.

-----

## 🏗️ Low-Level Design & Architecture

This project serves as a practical demonstration of key LLD principles. The architecture was intentionally designed to be decoupled, cohesive, and maintainable.

### Core Principles

The design is centered around the **Separation of Concerns**, strictly dividing the application into three layers:

1.  **UI Layer (`Main.java`):** Responsible exclusively for handling console input and output. It has no knowledge of the game's internal rules.
2.  **Logic/Engine Layer (`GameSession.java`):** Encapsulates the complete state and rules of a single game. It orchestrates the game flow but is completely decoupled from the console.
3.  **Model Layer (`Player`, `Board`, `DiceSet`):** Represents the core entities of the game. These are plain Java objects that hold data and domain-specific behavior.

### Class Diagram

The following diagram illustrates the relationships between the key components of the system.
![classDiagram.png](classDiagram.png)
-----

## 🚀 How to Run

### Prerequisites

* Java 21 or higher
* Apache Maven

### Steps

1.  **Clone the repository:**
    ```sh
    git clone https://github.com/arthurW1935/snake-ladder.git
    ```
2.  **Navigate to the project directory:**
    ```sh
    cd snake-ladder
    ```
3.  **Compile and run the project using Maven:**
    ```sh
    mvn compile exec:java -Dexec.mainClass="com.sst.lld.Main"
    ```

-----

## 🎮 How to Play

1.  When the game starts, you will be prompted to enter the **board size**, the **number of players**, and the **number of dice**.
2.  For each player, you will specify if they are a **Human (H)** or a **Bot (B)** and provide a name.
3.  The game will then start, and players will take turns automatically or by pressing **Enter**.
4.  The first player to reach the final cell finishes in 1st place, and the game continues until all but one player have finished.
5.  A final ranking is displayed at the end.