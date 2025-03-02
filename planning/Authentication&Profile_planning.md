# Authentication & Profile Team - Draft Planning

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
- Support authentication via email/password and potential third-party authentication (OAuth, Google, etc.).
- Potentially enforce security measures like password hashing and account lockout after multiple failed attempts.

2. **User Profile Management**
- Enable users to create and edit their profiles (avatar, username, bio, preferences).
- Store and display user stats, such as total games played, win/loss record, ranking, and favorite games.
- Provide visibility into other users' profiles for community engagement.

3. **Profile Privacy & Settings**
- Allow users to set privacy preferences (public, friends-only, private).
- Implement profile visibility controls for match history and ranking.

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
- Ensure security best practices, including JWT token handling (Or any other method of authenticating with server for login, updating profile, joining match, etc.).
- Provide account recovery options (password reset via email).

7. **Integration with Other Teams**
- **Leaderboard & Matchmaking Team**: Sync player statistics, rankings and matchmaking settings.
- **Game Logic Team**: Retrieve and update match results for profiles.
- **Networking Team**: Ensure user is correctly validated and can access the network for all game sessions.
- **GUI Team**: Provide UI elements for profile pages, settings, signup and login.