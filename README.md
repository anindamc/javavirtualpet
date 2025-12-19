# Virtual Pet 

## Overview
This project is a **Virtual Pet** written in Java.  
The player adopts a pet and must take care of it by feeding, playing, cleaning, and letting it rest.  
Over time, the pet’s stats change automatically, and neglect may cause the pet to die.

The project demonstrates object-oriented programming concepts such as:
- inheritance
- abstract classes
- interfaces
- packages
- polymorphism

The game currently runs text mode via the terminal.

---
## Project Structure
src/
├─ game/
│ ├─ Game.java
│ └─ Menu.java
├─ pets/
│ ├─ Pet.java
│ ├─ Dog.java
│ └─ Cat.java
└─ interfaces/
  ├─ Actions.java
  └─ MoodDisplay.java

After compilation, the following structure is generated:
out/
├─ game/
├─ pets/
└─ interfaces/


---

## Requirements

- Java Development Kit (JDK) **8 or higher**
- Command line access (CMD, PowerShell, Terminal)

---

## How to Compile

From the **project root directory**, run the following command:

### Windows (CMD / PowerShell)
javac -d out -sourcepath src src\interfaces\*.java src\pets\*.java src\game\*.java 

This will:
- compile all source files
- generate `.class` files in the `out/` directory
- automatically create package folders

---

## How to Run

After successful compilation, run:
java -cp out game.Game


---

## Gameplay Instructions

1. Choose a pet type (Dog or Cat)
2. Name your pet
3. Use the menu to:
   - Feed
   - Play
   - Clean
   - Sleep
   - Hear the pet’s sound
4. Each action affects the pet’s stats
5. Stats decay over time
6. If *hunger reaches 100* or *energy reaches 0*, the pet dies and the game ends

---

## Object-Oriented Design

- `Pet` is an **abstract class** defining shared attributes and behavior
- `Dog` and `Cat` extend `Pet`
- `Actions` interface defines actions that can be performed on a pet
- `MoodDisplaya` interface provides mood-related output
- Packages are used to separate concerns (`game`, `pets`, `interfaces`)

---

## Possible Extensions

- Graphical interface 
- Pet evolution system
- Save/load game state







