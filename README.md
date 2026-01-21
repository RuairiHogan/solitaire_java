# Patience (Solitaire) - Java Console Game

A **console-based Patience/Solitaire game** built in **Java**.  
This project simulates the classic card game logic using an object-oriented design, focusing on **deck shuffling, lane/tableau moves, and foundation building**.

## Features
- Creates and shuffles a full deck of playing cards
- Deals cards into **7 lanes/tableau columns**
- Uses **4 foundation piles** (one per suit)
- Supports moving cards:
  - **Deck → Lane/Foundation** (single card moves)
  - **Lane → Lane** (can move multiple cards depending on legality)
- Includes **move validation** (only legal moves are allowed)
- Basic scoring / game loop structure

## How It Works
1. The deck is created and shuffled  
2. Cards are dealt into the 7 lanes (tableau)  
3. Foundations start empty  
4. The player inputs moves in a simple coded format (e.g. selecting a lane/card and a destination)  
5. The game checks if the move is valid and applies it if legal

## Project Structure
Typical classes include:
- `Deck` – creates/shuffles the deck and handles drawing cards
- `Table` – manages the 7 lanes/tableau
- `Foundation` – tracks suit-based foundation piles
- `Patience` – main game loop + input handling
- `Utility` – helper functions (printing, parsing input, validation, etc.)

## Tech Used
- **Java**
- Object-Oriented Programming (classes, methods, encapsulation)
- Console I/O

## Why This Project?
This was built to demonstrate:
- Clean OOP design in Java
- Implementation of real game rules & move legality checks
- Working with collections/arrays and program flow (game loop)

## Run Instructions
1. Open the project in IntelliJ / any Java IDE
2. Run the `Patience` (main) class
3. Follow the console prompts to play

---
