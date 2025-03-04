# Use Case Descriptions (Leaderboard)
1. [See Personal Statistics](#use-case-see-personal-statistics)
2. [Find a Match Automatically](#use-case-find-a-match-automatically)
3. [Select a Match to Join](#use-case-select-a-match-to-join)
4. [Host a Match](#use-case-host-a-match)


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