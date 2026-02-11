### Backend project structure

com.leanquiz
├── config/ # Global Configs (Security, CORS, Swagger)
├── common/ # Shared Utilities (BaseEntity, GlobalExceptionHandler)
│
└── modules/ # FEATURE MODULES
. ├── auth/ # Login, Registration, JWT
. ├── user/ # User Profile, Stats
. │ ├── dtos/ # DTOs specific to User
. │ ├── User.java # Entity
..│ └── UserController.java
. │
. ├── lms/ # Learning Management System
. │ ├── subject/ # Subject Logic
. │ ├── course/ # Course Logic
..│ └── lesson/ # Lesson Logic
. │
. ├── match/ # Matchmaking & WebSocket Logic
. └── economy/ # Shop, Items, Inventory
