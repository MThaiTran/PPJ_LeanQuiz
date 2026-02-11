### FE project structure

src/
│
├── assets/ # Static Assets
│ ├── images/ # Logos, Avatars
│ ├── audio/ # Correct.mp3, Wrong.mp3, Background.mp3
│ └── styles/ # Global CSS/SCSS (Tailwind imports)
│
├── components/ # UI Components
│ ├── common/ # Dumb/Reusable (Button, Input, Modal, Loader)
│ ├── layout/ # Wrappers (Sidebar, Navbar, AuthLayout)
│ │
│ └── features/ # Domain-Specific Components (The "Meat")
│ ├── auth/ # LoginForm, RegisterForm
│ ├── lms/ # UnitMap, LessonCard, QuestionRenderer
│ ├── game/ # HealthBar, Timer, MatchLobby, OpponentCard
│ └── economy/ # GemCounter, ShopItem, ChestAnimation
│
├── config/ # Constants & Env Variables
│ ├── api.ts # API Base URL
│ └── routes.ts # Route Paths (/login, /arena, /shop)
│
├── hooks/ # Custom Logic (Reusable)
│ ├── useAuth.ts # Check login status
│ ├── useWebSocket.ts # Game Socket Logic (Connect/Disconnect)
│ └── useSound.ts # Audio Player wrapper
│
├── pages/ # Full Screen Views (Router Destinations)
│ ├── auth/ # Login, Register
│ ├── dashboard/ # Main Landing (Subject Map)
│ ├── learn/ # Lesson Runner (The actual quiz interface)
│ ├── arena/ # Matchmaking & Battle Room
│ ├── shop/ # Shop & Inventory
│ └── profile/ # User Stats & History
│
├── services/ # API Calls (Axios)
│ ├── api.ts # Axios Instance (Interceptors for JWT)
│ ├── auth.service.ts # Login/Register API
│ ├── lms.service.ts # Fetch Subjects, Submit Answers
│ └── match.service.ts # Match History, ELO
│
├── store/ # State Management (Zustand)
│ ├── useAuthStore.ts # User Token, Role
│ ├── useGameStore.ts # Current Match State (Score, Time)
│ └── useUIStore.ts # Modals, Toasts, Theme
│
├── types/ # TypeScript Interfaces (DTOs)
│ ├── user.types.ts
│ ├── course.types.ts
│ └── match.types.ts
│
├── utils/ # Helpers
│ ├── date.ts # Date Formatting
│ └── validators.ts # Email/Password Regex
│
├── App.tsx # Routing Logic (React Router)
└── main.tsx # Entry Point
