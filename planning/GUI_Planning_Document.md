# GUI Team Planning Document

## Overview
This document outlines the planning details for the GUI team before P2, including use case diagrams, interface designs, and system structure.

---

## **Use Case Descriptions**
- The system features a leaderboard to view top-ranked players that are shown when a game is selected, and track personal and friends' rankings. Players get notifications for match invitations and can accept or decline. Users can access personal stats like ELO, win/loss ratio, and compare with friends. The matchmaking system helps players start or join matches with similar ELO ratings. Games like Tic Tac Toe, Chess, and Connect 4 have interactive, turn-based mechanics. A chat system supports in-game communication with message notifications and session-based history. The game menu lets users browse, view descriptions, and join/create matches.
---

## **Diagrams**
### **Use Case Diagram**
### **Class Structure Diagram**

---

## **Interface Design**

### **Profile**
- Be able to create an account and sign into the account

### **Main Menu**
- Provides access to the games and player stats
- Displays notifications for match invites.

### **Leaderboard Display**
- Shows top-ranked players for the selected game based on ELO. 
- Displays personal ranking.

### **Chat Interface**
- Enables in-game communication.
- Provides notifications for match invites.

---

## **Tasks & Responsibilities**
### **GUI Team**
- Implement a way to display the top player rankings based on data from the leaderboard.
- Develop a notification system for match invitations.
- Ensure integration with matchmaking and leaderboard data.
- Work with the leaderboard team to retrieve player stats efficiently.

### **Leaderboard & Matchmaking Teams**
- Provide data for top player rankings.
- Ensure ELO updates are correctly reflected in the leaderboard.
- Pass match invitation data to the GUI for notifications.

---

## **Completion Date**
- The GUI implementation mentioned above should be completed before Iteration 2.
