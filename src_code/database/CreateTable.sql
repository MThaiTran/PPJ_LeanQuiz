-- LeanQuiz DB
-- 1. Setup Extensions & Utilities
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

-- ========= A. AUTHENTICATION & USERS

CREATE TABLE role (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    name VARCHAR(100) NOT NULL UNIQUE,
    description TEXT,
    
    -- Base Columns
    created_at TIMESTAMP DEFAULT NOW(),
    updated_at TIMESTAMP DEFAULT NOW(),
    created_by UUID,
    updated_by UUID,
    is_deleted BOOLEAN DEFAULT FALSE,
    status VARCHAR(20) DEFAULT 'ACTIVE'
);

CREATE TABLE permission (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    name VARCHAR(100) NOT NULL UNIQUE,
    description TEXT,
    
    created_at TIMESTAMP DEFAULT NOW(),
    updated_at TIMESTAMP DEFAULT NOW(),
    created_by UUID,
    updated_by UUID,
    is_deleted BOOLEAN DEFAULT FALSE,
    status VARCHAR(20) DEFAULT 'ACTIVE'
);

CREATE TABLE role_permission (
    role_id UUID REFERENCES role(id),
    permission_id UUID REFERENCES permission(id),
    PRIMARY KEY (role_id, permission_id)
);

-- "user" but not user (quote "")
CREATE TABLE "user" (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    username VARCHAR(50) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL, -- Renamed from 'password' for security context
    role_id UUID REFERENCES role(id),
    avatar_url TEXT,
    
    -- Game Stats
    
    gem_balance INTEGER DEFAULT 0,
    streak_count INTEGER DEFAULT 0,
    
    
    -- Base Columns
    created_at TIMESTAMP DEFAULT NOW(),
    updated_at TIMESTAMP DEFAULT NOW(),
    created_by UUID,
    updated_by UUID,
    is_deleted BOOLEAN DEFAULT FALSE,
    status VARCHAR(20) DEFAULT 'ACTIVE' -- e.g., ACTIVE, BANNED
);

CREATE TABLE user_follow (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    follower_user_id UUID REFERENCES "user"(id),
    following_user_id UUID REFERENCES "user"(id),
    
    created_at TIMESTAMP DEFAULT NOW(),
    updated_at TIMESTAMP DEFAULT NOW(),
    is_deleted BOOLEAN DEFAULT FALSE
);

CREATE TABLE h2h_stat (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    user1_id UUID REFERENCES "user"(id),
    user2_id UUID REFERENCES "user"(id),
    h2h_score_user1 INTEGER DEFAULT 0,
    h2h_score_user2 INTEGER DEFAULT 0,
    
    created_at TIMESTAMP DEFAULT NOW(),
    updated_at TIMESTAMP DEFAULT NOW(),
    is_deleted BOOLEAN DEFAULT FALSE
);

-- ===========B. LEARNING SYSTEM (LMS)

CREATE TABLE subject (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    name VARCHAR(100) NOT NULL,
    description TEXT,
    icon_url TEXT,
    
    created_at TIMESTAMP DEFAULT NOW(),
    updated_at TIMESTAMP DEFAULT NOW(),
    created_by UUID,
    updated_by UUID,
    is_deleted BOOLEAN DEFAULT FALSE,
    status VARCHAR(20) DEFAULT 'ACTIVE'
);

CREATE TABLE course (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    subject_id UUID REFERENCES subject(id),
    name VARCHAR(255) NOT NULL,
    description TEXT,
    entry_score INTEGER DEFAULT 0, -- Condition to unlock
    exit_score INTEGER DEFAULT 0,  -- Target score to pass
    order_index INTEGER DEFAULT 0,
    
    created_at TIMESTAMP DEFAULT NOW(),
    updated_at TIMESTAMP DEFAULT NOW(),
    created_by UUID,
    updated_by UUID,
    is_deleted BOOLEAN DEFAULT FALSE,
    status VARCHAR(20) DEFAULT 'ACTIVE'
);

CREATE TABLE chapter (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    course_id UUID REFERENCES course(id),
    name VARCHAR(255) NOT NULL,
    description TEXT,
    order_index INTEGER DEFAULT 0,
    
    created_at TIMESTAMP DEFAULT NOW(),
    updated_at TIMESTAMP DEFAULT NOW(),
    created_by UUID,
    updated_by UUID,
    is_deleted BOOLEAN DEFAULT FALSE,
    status VARCHAR(20) DEFAULT 'ACTIVE'
);

CREATE TABLE lesson (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    chapter_id UUID REFERENCES chapter(id),
    name VARCHAR(255) NOT NULL,
    description TEXT,
    order_index INTEGER DEFAULT 0,
    pass_threshold INTEGER DEFAULT 80, -- Percent accuracy required
    gem_reward INTEGER DEFAULT 0,
    
    created_at TIMESTAMP DEFAULT NOW(),
    updated_at TIMESTAMP DEFAULT NOW(),
    created_by UUID,
    updated_by UUID,
    is_deleted BOOLEAN DEFAULT FALSE,
    status VARCHAR(20) DEFAULT 'ACTIVE'
);

CREATE TABLE question_type (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    name VARCHAR(50) NOT NULL,
    description TEXT,
    
    created_at TIMESTAMP DEFAULT NOW(),
    updated_at TIMESTAMP DEFAULT NOW(),
    created_by UUID,
    updated_by UUID,
    is_deleted BOOLEAN DEFAULT FALSE,
    status VARCHAR(20) DEFAULT 'ACTIVE'
);

CREATE TABLE question (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    lesson_id UUID REFERENCES lesson(id),
    question_type_id UUID REFERENCES question_type(id),
    content TEXT NOT NULL,
    difficulty_level INTEGER DEFAULT 1,
    explanation TEXT,
    
    created_at TIMESTAMP DEFAULT NOW(),
    updated_at TIMESTAMP DEFAULT NOW(),
    created_by UUID,
    updated_by UUID,
    is_deleted BOOLEAN DEFAULT FALSE,
    status VARCHAR(20) DEFAULT 'ACTIVE'
);

CREATE TABLE answer (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    question_id UUID REFERENCES question(id),
    content TEXT NOT NULL,
    is_correct BOOLEAN DEFAULT FALSE,
    
    created_at TIMESTAMP DEFAULT NOW(),
    updated_at TIMESTAMP DEFAULT NOW(),
    created_by UUID,
    updated_by UUID,
    is_deleted BOOLEAN DEFAULT FALSE
);

CREATE TABLE user_lesson_progress (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    user_id UUID REFERENCES "user"(id),
    lesson_id UUID REFERENCES lesson(id),
    score INTEGER,
    is_passed BOOLEAN DEFAULT FALSE,
    attempt_count INTEGER DEFAULT 0,
    
    created_at TIMESTAMP DEFAULT NOW(),
    updated_at TIMESTAMP DEFAULT NOW()
);

CREATE TABLE user_subject_progress (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    user_id UUID REFERENCES "user"(id),
    subject_id UUID REFERENCES subject(id),
    elo INTEGER DEFAULT 0,
    learning_score INTEGER DEFAULT 0,	
    -- Bookmarking (CRITICAL for Duolingo Map)
    current_course_id UUID REFERENCES course(id),
    current_lesson_id UUID REFERENCES lesson(id),
    
    created_at TIMESTAMP DEFAULT NOW(),
    updated_at TIMESTAMP DEFAULT NOW()
);

-- =============C. ECONOMY & ITEMS

CREATE TABLE item_type (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    name VARCHAR(100) NOT NULL,
    
    created_at TIMESTAMP DEFAULT NOW(),
    updated_at TIMESTAMP DEFAULT NOW(),
    created_by UUID,
    updated_by UUID,
    is_deleted BOOLEAN DEFAULT FALSE
);

CREATE TABLE item (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    item_type_id UUID REFERENCES item_type(id),
    name VARCHAR(100) NOT NULL,
    description TEXT,
    price INTEGER NOT NULL, -- Price in GEMs
    image_url TEXT,
    tier INTEGER DEFAULT 1,
    
    created_at TIMESTAMP DEFAULT NOW(),
    updated_at TIMESTAMP DEFAULT NOW(),
    created_by UUID,
    updated_by UUID,
    is_deleted BOOLEAN DEFAULT FALSE,
    status VARCHAR(20) DEFAULT 'ACTIVE'
);

-- User Items (Inventory)
CREATE TABLE user_item (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    user_id UUID REFERENCES "user"(id),
    item_id UUID REFERENCES item(id),
    quantity INTEGER DEFAULT 1,
    is_equipped BOOLEAN DEFAULT FALSE,
    
    created_at TIMESTAMP DEFAULT NOW(),
    updated_at TIMESTAMP DEFAULT NOW()
);

CREATE TABLE chest (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    name VARCHAR(100) NOT NULL,
    description TEXT,
    price INTEGER NOT NULL,
    total_drop_quantity INTEGER NOT NULL DEFAULT 1, -- Total items dropped when opened -- added for better control over drop rates
    
    created_at TIMESTAMP DEFAULT NOW(),
    updated_at TIMESTAMP DEFAULT NOW(),
    created_by UUID,
    updated_by UUID,
    is_deleted BOOLEAN DEFAULT FALSE,
    status VARCHAR(20) DEFAULT 'ACTIVE'
);

-- Chest Items (Drop Rates)
CREATE TABLE chest_item (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    chest_id UUID REFERENCES chest(id),
    item_id UUID REFERENCES item(id),
    drop_rate DOUBLE PRECISION NOT NULL, -- e.g., 0.05 for 5%
    min_drop_quantity INTEGER DEFAULT 1,
    max_drop_quantity INTEGER DEFAULT 1,
    
    created_at TIMESTAMP DEFAULT NOW(),
    updated_at TIMESTAMP DEFAULT NOW(),
    is_deleted BOOLEAN DEFAULT FALSE
);

-- ========= D. COMPETITIVE MODE (MATCHMAKING)

CREATE TABLE match_mode (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    name VARCHAR(100) NOT NULL,
    description TEXT,
    
    created_at TIMESTAMP DEFAULT NOW(),
    updated_at TIMESTAMP DEFAULT NOW(),
    created_by UUID, 
    updated_by UUID,
    is_deleted BOOLEAN DEFAULT FALSE
);

-- 20. Matches
CREATE TABLE match_room (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    match_mode_id UUID REFERENCES match_mode(id),
    start_time TIMESTAMP,
    room_status VARCHAR(20) DEFAULT 'WAITING', -- WAITING, IN_PROGRESS, FINISHED
    room_id VARCHAR(50), -- Redis Room ID reference
    room_level INTEGER DEFAULT 1, -- For future use (e.g., Beginner, Intermediate, Advanced)
    room_capacity INTEGER DEFAULT 2, -- Max participants
    room_elo INTEGER DEFAULT 0, -- Average ELO of participants for matchmaking
    number_of_questions INTEGER DEFAULT 5, -- Number of questions in the match
    
    created_at TIMESTAMP DEFAULT NOW(),
    updated_at TIMESTAMP DEFAULT NOW(),
    created_by UUID, -- Maybe the host for friendly matches
    updated_by UUID,
    is_deleted BOOLEAN DEFAULT FALSE
);

CREATE TABLE match_question (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    match_room_id UUID REFERENCES match_room(id),
    question_id UUID REFERENCES question(id),
    order_index INTEGER,
    
    created_at TIMESTAMP DEFAULT NOW(),
    updated_at TIMESTAMP DEFAULT NOW()
);

CREATE TABLE match_participant (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    match_room_id UUID REFERENCES match_room(id),
    user_id UUID REFERENCES "user"(id),
    score INTEGER DEFAULT 0,
    rank_position INTEGER, -- 1, 2, 3, 4
    elo_change INTEGER DEFAULT 0, -- +10, -3, etc.
    
    created_at TIMESTAMP DEFAULT NOW(),
    updated_at TIMESTAMP DEFAULT NOW()
);