![Banner](resources/images/OMG-banner.png)

# Objective
OMG (Online Multiplayer board Game platform) is a multiplayer gaming platform inspired by Steam, made specifically 
for classic board games. Designed to bring users together through competitive games and community interactions, 
OMG allows users to create profiles, join matches, challenge friends, track their game history, and climb the 
leaderboard. The platform features an ocean-themed design with stylized game pieces, and currently supports 
Chess, Connect 4, and Tic-Tac-Toe. 

# How to Run
- Step 1: Prerequisites
  - Java JDK 23.0.1
  - IntelliJ
  - javamail
    - In intelli:
      1. Go to "Project Structure"
      1. Under "Project Settings"
      1. To add the library use the "+" button
      1. Enter `com.sun.mail.:javax.mail:1.6.2` in the text box and press "Ok"
  - Junit
    1. Go to "Project Structure"
    1. Under "Project Settings"
    1. To add the library use the "+" button
    1. Enter `org.junit.jupiter:junit-jupiter:5.9.1` in the text box and press "Ok"
- Step 2: Installation
  - Download the code
- Step 3: Run Main.java
- Step 4: SignUp
- Step 5: Navigation
  - Games
  - Profile Page
  - Community Tab
  - Settings

# Project Structure
    seng300-project             # GitLab repository (for project)
    ├── Iteration_1             # Iteration 1 deliverables
    ├── resources               # Images used (for GUI elements)
    ├── /src                    # Source folder (for all code packages)
    |   ├── /game               # Game logic (for chess, connect4 and tic-tac-toe)
    |   ├── /GUI                # User Interface (for entire program)
    |   ├── /leaderboard        # Leaderboard Calculations
    |   ├── /match_making       # Matchmaking Logic (for pairing players)
    |   ├── /networking         # Server and Database Logic (connecting the platform from Client and Server side)
    |   ├── /profile            # Profile and Authentication Logic (for each user)
    |   ├── Main.java           # Main file to be run
    ├── /tests                  # Testing folder (using JUnit Jupiter)
    |   ├── /game               # Testing for game logic code
    |   ├── /leaderboard        # Testing for leaderboard code
    |   ├── /match_making       # Testing for matchmaking code
    |   ├── /networking         # Testing for server and database code
    |   ├── /profile            # Testing for profile and authentication code
    ├── README.md               # Instructions on how to use the program
    ├── team.md                 # List of contributors (team members)

# Team Members
Look for list of contributors in `team.md`
