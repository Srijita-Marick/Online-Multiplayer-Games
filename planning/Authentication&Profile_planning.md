# Authentication & Profile Team's
## Overview
To ensure users have the best possible experience with our gaming platform, we need to make sure that the authentication experience is simple and effective. When they first open the application, they have the option to either login or sign-up. We collect basic information from them such as email, username, and password. All of these values are verified to ensure they are valid entries. These, along with other preferences -- such as notification and privacy settings -- can be confirmed and edited under the user profile. This is also where the user can edit their friendlist by either adding or removing friends, and blocking players they no longer want to interact with. This document outlines our initial planning of these details.

## Core Responsibilities
1. **User Authentication**
- Implement secure login and registration.
  - SignUp
    - Username (Unique)
    - Email
    - Password
    - Confirm Password
    - Date of Birth
    - Are you human? (Emoji with multiple choice)
  - Login
    - Username
    - Password
    - Stay logged in option
    - Contact Us
    - Forgot Password
    - FAQ
- Support authentication via email/password
- Potentially enforce security measures like password hashing and account lockout after multiple failed attempts.

2. **User Profile HomePage**
- Enable users to create and edit their profiles.
- Store and display user stats, such as total games played, win/loss record, ranking, and favorite games.
- Provide visibility into other users' profiles for community engagement.
- Allow Friends list to be public or private.

3. **Profile Privacy & Settings**
- Username
- Password
- Location
- Personal details
  - Contact information (email)
  - Date of Birth
  - Account created on
- Avatar (Choose from options provided)
- Privacy Settings/ Preferences
  - Account visibility (public/private)
  - Friends list (hide/show/edit)
  - Game Inventory
  - Game details (match with friends only/match with anyone)
  - Visibility controls for match history and ranking
- Language 
- Help

4. **Game History & Statistics**
- Track and store match history, including opponents, results, and timestamps.
- Allow users to view past games – (Optional).
- Sync profile stats with the leaderboard system.

5. **Friend & Social Features**
- Implement a friend system where users can add/remove friends.
- Show online/offline status and current game playing status of friends.
- Allow players to challenge friends to matches.

6. **Session & Security Management**
- Implement session management (logout, session expiration, remember-me functionality).
- Ensure security best practices, including password principles (alphanumeric, minimum of 8 characters, upper and lowercase, symbols, etc.).
- Provide account recovery options (password reset via email).

7. **Integration with Other Teams**
- **Leaderboard & Matchmaking Team**: Sync player statistics, rankings and matchmaking settings.
- **Game Logic Team**: Retrieve and update match results for profiles.
- **Networking Team**: Ensure user is correctly validated and can access the network for all game sessions.
- **GUI Team**: Provide UI elements for profile pages, settings, signup and login.