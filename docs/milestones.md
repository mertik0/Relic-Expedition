# 22 November 2026

1. Created the github repo.
2. Created folders src and docs.
3. Added the options 1 (start new game), 2 (exit) to Main.java
4. Created class ResultStore in ResultStore.java
5. Declared and initialized private variables in Expedition.java and created public Expedition()
6. Wrote the milestones.txt file.

# 6 December, 2026

1. Added getter methods in Expedition.java.
2. Added startNewGame method in Expedition.java that sets variables before the game.
3. Added methods for ResultStore.java.
4. Added placeTile() method in Expedition.java.
5. Added renderMap() method in Expedition.java.
5. Added move() method in Expedition.java.
6. Finished game loop in Main.java

## 13 December, 2026
1. Added getMap() method.

## 27 December, 2026
1. Added execute() method on Expedition.java.
2. Updated ResultStore.java (appendResult(), isValidName(), isValidOutcome(), isValidScore, highestwinningscore(), loadRecords() method).
3. File i/o on Main.java.

# Known problems:
1. If the user inputs ' 1' instead of '1' the program doesn't understand that the player actually wants to start a new game.

# A Design decision:
1. I decided that in order to prevent crashing when the program asks the user to input 1 and 2, and the user gives a non-numerical input such as 'abc', I made the scanner get a string value since strings can hold numerical and string values.

# Assistance:
1. I used Claude for walking me through the PDF, describing in detail that what I should do for each stage/method, helping me spot my mistakes, occasionally helping me with code lines which I used as an example. All relevant assistances will be submitted in the final report.
