# Barbell Plate Calculator
A lightweight Java desktop application that calculates the exact weight plates needed per side of a barbell for any target lift weight.

## The Problem
Loading a barbell at the gym requires quick mental math—subtracting the bar weight, dividing by two, and figuring out which combination of plates to grab. This project eliminates manual gym math with a fast, offline desktop calculator that supports both pounds and kilograms.

## How It Works
The user enters a target lift weight and barbell weight (or uses the saved default from `config.txt`) and selects either `lbs` or `kg`. The Swing GUI validates the input and passes it to `PlateCalculator`, which subtracts the bar weight, divides the remainder by two, and runs a greedy algorithm from heaviest to lightest standard plates to display the exact breakdown per side.

https://youtu.be/Hm0ltA0mmx8 (YOUTUBE LINK)

![System Diagram](docs/SystemDiagram.jpg)

## Tech Stack
* **Language:** Java (JDK 8+)
* **GUI & Libraries:** `javax.swing.*`, `java.awt.*`, `java.util.*`
* **IDE:** Visual Studio Code
* **Data Storage:** Local plain-text file (`config.txt`) for persisting default bar weight

## Setup & Usage

### Prerequisites
* Java Development Kit (JDK 8 or higher) installed and available in your PATH.

### Run Locally
1. Clone the repository:
   ```bash
   git clone [https://github.com/Snowdtc/barbell-plate-calculator.git](https://github.com/Snowdtc/barbell-plate-calculator.git)
   cd barbell-plate-calculator