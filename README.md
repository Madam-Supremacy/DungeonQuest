# Project structure

src/main/java
└── supremacy/dungeon
    ├── App.java                 // Spring Boot application
    ├── server
    │   ├── GameController.java // REST controller
    │   └── services
    │       └── DungeonService.java
    ├── command                  // Commands updated
    │   ├── AttackCommand.java
    │   ├── GoCommand.java
    │   ├── LookCommand.java
    │   ├── TakeCommand.java
    │   └── InvalidCommand.java
    ├── protocol                 // Request/Response classes
    │   ├── Request.java
    │   └── Response.java
    └── world                    // Game world
        ├── Dungeon.java
        ├── Item.java
        ├── Monster.java
        ├── Player.java
        └── Room.java

# To run it 
