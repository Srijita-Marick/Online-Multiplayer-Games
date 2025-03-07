# Use Case Descriptions (Leaderboard)
1. [See Personal Statistics](#use-case-see-personal-statistics)
2. [Find a Match Automatically](#use-case-find-a-match-automatically)
3. [Select a Match to Join](#use-case-select-a-match-to-join)
4. [Host a Match](#use-case-host-a-match)
5. [Manual Change of Leaderboard](#use-case-manual-change-of-leaderboard-use-case)
6. [View Personal Leaderboards](#use-case-view-personal-leaderboards)
7. [View Friend's List Leaderbaord](#use-case-view-friends-list-leaderboard)
8. [View Top Player Leaderboards](#use-case-view-top-player-leaderboards)
9. [Auto Deletion of Inactive Server](#use-case-auto-deletion-of-inactive-server)
10. [Manual Leaderboard Reset](#use-case-manual-leaderboard-reset)


<div style="page-break-after: always;"></div>


## Use Case: See Personal Statistics

**Iteration:** 1

**Primary Actor:** Player

**Goal in context:** A player views their statistics for a specific game

**Preconditions:**
1. The player is logged in
2. The player is viewing their profile

**Trigger:** The player decides to look at their game statistics

**Scenario:**
1. The player enters the leaderboard view in their profile
2. The player selects a game in their library
3. The app displays the portion of the leaderboard for that game around where the user is in the rankings, alongside the player's personal statistics and those of their friends.

**Post conditions:**

**Exceptions:**
1. The player has not previously played the game they selected

**Priority:** High. This is a core system requirement.

**When available:** Third Iteration

**Frequency of use:** Once a day.

**Channel to actor:** Interaction with user profile menu.

**Secondary actors:** None

**Channel to secondary actors:** N/A

**Open issues:**
1. How to view the statistics of a specific friend


<div style="page-break-after: always;"></div>


## Use Case: Find a Match Automatically

**Iteration:** 1

**Primary Actor:** Player

**Goal in context:** Find a match with an opponent of similar skill level.

**Preconditions:**
1. The player is logged in
2. The player has selected a game they wish to play

**Trigger:** The player decides they want to play a match.

**Scenario:**
1. The app displays a button for "Auto Match" with a checkbox for choosing to restrict matchmaking to friends
2. The player selects the "Auto Match" button
3. The app displays a waiting screen
4. Upon finding a suitable opponent, the app displays the game board in a match with the selected opponent

**Post conditions:**
The use can play a match against the chosen opponent

**Exceptions:**
1. A suitable opponent is not found

**Priority:** High. This is an important function since this would be the easiest way to enter a match.

**When available:** Third Iteration

**Frequency of use:** Several times a day.

**Channel to actor:** Interaction with game selection menu.

**Secondary actors:** None

**Channel to secondary actors:** N/A

**Open issues:** None


<div style="page-break-after: always;"></div>


## Use Case: Select a Match to Join

**Iteration:** 1

**Primary Actor:** Player

**Goal in context:** Select a match from the list of available ones.

**Preconditions:**
1. The player is logged in
2. The player has selected the game they wish to play
3. Another player has created a match

**Trigger:** The player decides they want to play in a specific match.

**Scenario:**
1. The app displays a "Join Match" button
2. The player selects the "Join Match" button
3. The app displays a list of matches available to join
4. The use selects a match of interest from the list
5. The user presses the "Join Match" button
6. The app displays a message telling the player to wait while the host approves them joining
7. If the host of the match approves the player joining the system places both players in a match, otherwise the player is brought back to the list of games

**Post conditions:**

**Exceptions:**
1. The host of a match does not approve of the player joining their game

**Priority:** Medium. This is an important function but automatically finding a match is more important.

**When available:** Third Iteration

**Frequency of use:** Several times a day.

**Channel to actor:** Interaction with game selection menu.

**Secondary actors:** None

**Channel to secondary actors:** N/A

**Open issues:** None


<div style="page-break-after: always;"></div>


## Use Case: Select a Match to Join

**Iteration:** 1

**Primary Actor:** Player

**Goal in context:** Select a match from the list of available ones.

**Preconditions:**
1. The player is logged in
2. The player has selected the game they wish to play
3. Another player has created a match

**Trigger:** The player decides they want to play in a specific match.

**Scenario:**
1. The app displays a "Join Match" button
2. The player selects the "Join Match" button
3. The app displays a list of matches available to join
4. The player selects a match of interest from the list
5. The player presses the "Join Match" button associated with the match
6. The app displays a message telling the player to wait while the host approves them joining
7. If the host of the match approves the player joining the system places both players in a match, otherwise the player is brought back to the list of games

**Post conditions:**

**Exceptions:**
1. The host of a match does not approve of the player joining their game

**Priority:** Medium. This is an important function but automatically finding a match is more important.

**When available:** Third Iteration

**Frequency of use:** Several times a day.

**Channel to actor:** Interaction with game selection menu.

**Secondary actors:** None

**Channel to secondary actors:** N/A

**Open issues:** None


<div style="page-break-after: always;"></div>


## Use Case: Host a Match

**Iteration:** 1

**Primary Actor:** Host

**Goal in context:** Host a match to be shown on the list of available ones.

**Preconditions:**
1. The host is logged in
2. The host has selected the game they wish to play

**Trigger:** The player decides they want to play in a specific match.

**Scenario:**
1. The app displays a "Host Match" button
2. The player selects the "Host Match" button
3. The app displays a waiting message until another player chooses to join the hosted match
4. When another player joins the match the app displays a message asking for the host to approve the other host joining the match

**Post conditions:**

**Exceptions:**
1. The host of a match does not approve of the player joining their game

**Priority:** Medium. This is an important function but automatically finding a match is more important.

**When available:** Third Iteration

**Frequency of use:** Several times a day.

**Channel to actor:** Interaction with game selection menu.

**Secondary actors:** None

**Channel to secondary actors:** N/A

**Open issues:** None


<div style="page-break-after: always;"></div>

## Use Case: Manual Change of Leaderboard Use Case

**Iteration:** 1

**Description** Staff manual change of elo and leaderboard due to cheating allegation or from previous match appeal

**Primary Actor:** A customer service representative

**Goal in context:** Allow the staff to manually change the elo and update teh leaderboard standing

**Preconditions:**
1. The player ID is required
2. The change elo program is running
3. The program is connected to the internet
4. Authentication requirements are met

**Trigger:** Revert the elo changes and update the leaderboard

**Scenario:**
1. The staff open their management software
2. The staff log into their account with authentication
3. The staff will get the player ID in teh appeal and judge whether any fould play was in use
4. The staff then enter teh player ID into the system
5. The staff will navigate through different matches and find teh appealed one
6. The staff will click the revert elo button
7. The leaderboard with get an update trigger which will update teh main leaderboard database

**Post conditions:**

**Exceptions:**
1. Authetication failed
2. Interuption with server
3. Player ID not found
4. Match ID not found

**Priority:** Medium. This is not a required within the core system of the game but rather a feature to help maintain community integrity

**When available:** Third Iteration

**Frequency of use:** Dependent on the player base and frequency of reports

**Channel to actor:**  Via the managing software or the console

**Secondary actors:** None

**Channel to secondary actors:** N/A

**Open issues:** None


<div style="page-break-after: always;"></div>

## Use Case: View personal leaderboards

**Iteration:** 3

**Description** Make a like of 50 players that are above and below the players current rank and pass the list to GUI

**Primary Actor:** Player

**Goal in context:** A player wants to view where they are in relation to player at the same skill level

**Preconditions:**
1. The player opens the game
2. The game is connection to the internet
3. The player is log in
4. The game is connected to the internet
5. The player navigated to their profile

**Trigger:** Make a sorted list of 50 players that are directly ranked abive and below them

**Scenario:**
1. The player logs in
2. The player navigated to their profile
2. The player wants to check their standing with players of similar elo

**Exceptions:**
1. Communication with the server is interrupted

**Priority:** Low. This is a quality-of-life feature that will encourage plaers, and help them to be mroe engagin with the game

**Frequency of use:** How ever often the player wants to know their rank

**When available:** Iteration 3

**Channel to actor:** Interaction with game UI

**Secondary actors:** None

**Channel to secondary actors:** N/A

**Open issues:** Have not picked a data type to pass to GUI


<div style="page-break-after: always;"></div>

## Use Case: View Friend's List

**Iteration:** 3

**Description** Returns a sorted list of all the other players that have been firneded and sorted them by elo

**Primary Actor:** Player

**Goal in context:** To view the player elo in their friend's list

**Preconditions:**
1. The player opens the game
2. The game is connection to the internet
3. The player is loged in
4. The game is connected to the internet
5. The player navigates to the friend's list

**Trigger:** Gives an up to date list of all their friends sorted by their elo

**Scenario:**
1. The player logs in
2. The player navigate to the firend's list
3. The player wants to check where they stand in elo ranking to their friends

**Exceptions:**
1. Interuption with server

**Priority:** Low. This is a quality-of-life feature that boost the competitiveness of the player and encourage interactions with the game

**Frequency of use:** Dependent on how serious the player is about the game, ranging from after every match to once per day.

**When available:** Iteration 3

**Channel to actor:** Interaction with game UI.

**Secondary actors:** None

**Channel to secondary actors:** N/A

**Open issues:** coordinating with GUI


<div style="page-break-after: always;"></div>

## Use Case: View top player leaderboards

**Iteration:** 2

**Description** Provides a list of global player base sorted by elo

**Primary Actor:** Player

**Goal in context:** To have a list of the top 500 players sorted by elo

**Preconditions:**
1. The player opens the game
2. The game is connection to the internet
3. The player logs in
5. The player navigate to the leaderboard

**Trigger:** Show the leaderboard with the top 500 players

**Scenario:**
1. The player logs in
2. The player selects the leaderboard button
3. The game will show a list of teh top 500 players that the player can scroll through

**Exceptions:**
1. Interruption with server

**Priority:** Low. This is a quality-of-life feature that can be implemented later

**When available:** Iteration 3

**Frequency of use:** Low, once per day

**Channel to actor:** Interaction with game UI.

**Secondary actors:** None

**Channel to secondary actors:** N/A

**Open issues:** coordinating with GUI


<div style="page-break-after: always;"></div>

