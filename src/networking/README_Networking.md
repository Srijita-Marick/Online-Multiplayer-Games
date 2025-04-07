# Networking

The networking package encompasses all classes that create and communicate with the server and all classes that write and read the database.

## File Descriptions

### AbstractDatabaseManager
- Filename: AbstractDatabaseManager.java
- Location: `src/networking/AbstractDatabaseManager.java` <br>
- Description: All common functions and values used throughout MatchDatabaseManager, ProfileDatabaseManager and QueueDatabaseManager as well as general database manipulation and reading.

### ProfileDatabaseManager
- Filename: ProfileDatabaseManager.java
- Location: `src/networking/ProfileDatabaseManager.java` <br>
- Description: Methods for the reading and writing of all profile information from/to the database.

### MatchDatabaseManager
- Filename: MatchDatabaseManager.java
- Location: `src/networking/MatchDatabaseManager.java` <br>
- Description: Methods for the reading and writing of all match/player game stats information from/to the database. 

### QueueDatabaseManager
- Filename: QueueDatabaseManager.java
- Location: `src/networking/QueueDatabaseManager.java` <br>
- Description: Methods for the reading and writing of all current queue information from/to the database.

## References

| Package Name                 | Purpose                                   |
|------------------------------|-------------------------------------------|
| `java.io`                    | File handling (reading/writing files)     |
| `java.util`                  | Arrays and ArrayLists                     |
| `java.util.concurrent.locks` | File read and write locks                 |
| `match_making.Game`          | Game Enum for match game type and sorting |

## Contributors
- Owen Hills      (owen.hills1@ucalgary.ca)
- Rojina Dayhimi (rojina.dayhimi@ucalgary.ca)
- Saw Daniel Aung Khant Moe (sawdanielaungkhant.m@ucalgary.ca)
- Dhruv Pujara (dhruv.pujara1@ucalgary.ca)
- Henis Patel (henis.patel@ucalgary.ca)
- Elina Pachhai (elina.pachhai@ucalgary.ca)