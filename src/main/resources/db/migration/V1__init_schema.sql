-- users
CREATE TABLE IF NOT EXISTS _user (
    id          SERIAL PRIMARY KEY,
    firstname   VARCHAR(100)        NOT NULL,
    lastname    VARCHAR(100)        NOT NULL,
    email       VARCHAR(255)        NOT NULL UNIQUE,
    password    VARCHAR(255)        NOT NULL,
    role        VARCHAR(50)         NOT NULL,
    created_at  TIMESTAMP           NOT NULL DEFAULT NOW()
);

-- tokens (from your security setup)
CREATE TABLE IF NOT EXISTS token (
    id          SERIAL PRIMARY KEY,
    token       VARCHAR(512)        NOT NULL UNIQUE,
    token_type  VARCHAR(50)         NOT NULL,
    expired     BOOLEAN             NOT NULL DEFAULT FALSE,
    revoked     BOOLEAN             NOT NULL DEFAULT FALSE,
    user_id     INTEGER             NOT NULL REFERENCES _user(id) ON DELETE CASCADE
);

-- exercises
CREATE TABLE IF NOT EXISTS exercise (
    id              SERIAL PRIMARY KEY,
    name            VARCHAR(255)    NOT NULL UNIQUE,
    description     TEXT,
    category        VARCHAR(50)     NOT NULL,
    muscle_group    VARCHAR(50)     NOT NULL
);

-- workout plans
CREATE TABLE IF NOT EXISTS workout_plan (
    id              SERIAL PRIMARY KEY,
    name            VARCHAR(255)    NOT NULL,
    description     TEXT,
    comments        TEXT,
    status          VARCHAR(50)     NOT NULL DEFAULT 'PENDING',
    scheduled_at    TIMESTAMP,
    created_by      VARCHAR(255)    NOT NULL,
    last_modified_by VARCHAR(255),
    created_at      TIMESTAMP       NOT NULL DEFAULT NOW(),
    updated_at      TIMESTAMP       NOT NULL DEFAULT NOW()
);

-- workout exercises (join table enriched with sets/reps/weight)
CREATE TABLE IF NOT EXISTS workout_exercise (
    id              SERIAL PRIMARY KEY,
    workout_plan_id INTEGER         NOT NULL REFERENCES workout_plan(id) ON DELETE CASCADE,
    exercise_id     INTEGER         NOT NULL REFERENCES exercise(id),
    sets            INTEGER         NOT NULL,
    reps            INTEGER         NOT NULL,
    weight_kg       DOUBLE PRECISION,
    order_index     INTEGER         NOT NULL
);

-- workout logs
CREATE TABLE IF NOT EXISTS workout_log (
    id              SERIAL PRIMARY KEY,
    workout_plan_id INTEGER         NOT NULL REFERENCES workout_plan(id),
    completed_at    TIMESTAMP       NOT NULL,
    notes           TEXT,
    created_by      VARCHAR(255)    NOT NULL,
    last_modified_by VARCHAR(255),
    created_at      TIMESTAMP       NOT NULL DEFAULT NOW()
);

-- log entries
CREATE TABLE IF NOT EXISTS log_entry (
    id              SERIAL PRIMARY KEY,
    workout_log_id  INTEGER         NOT NULL REFERENCES workout_log(id) ON DELETE CASCADE,
    exercise_id     INTEGER         NOT NULL REFERENCES exercise(id),
    sets_done       INTEGER         NOT NULL,
    reps_done       INTEGER         NOT NULL,
    weight_kg       DOUBLE PRECISION,
    notes           TEXT
);

-- indexes
CREATE INDEX IF NOT EXISTS idx_workout_plan_created_by
    ON workout_plan(created_by);

CREATE INDEX IF NOT EXISTS idx_workout_plan_status
    ON workout_plan(status);

CREATE INDEX IF NOT EXISTS idx_workout_plan_scheduled_at
    ON workout_plan(scheduled_at);

CREATE INDEX IF NOT EXISTS idx_workout_plan_created_by_status
    ON workout_plan(created_by, status);

CREATE INDEX IF NOT EXISTS idx_workout_log_created_by
    ON workout_log(created_by);

CREATE INDEX IF NOT EXISTS idx_workout_log_completed_at
    ON workout_log(completed_at);

CREATE INDEX IF NOT EXISTS idx_workout_log_created_by_completed_at
    ON workout_log(created_by, completed_at);

CREATE INDEX IF NOT EXISTS idx_workout_log_workout_plan_id
    ON workout_log(workout_plan_id);

CREATE INDEX IF NOT EXISTS idx_log_entry_workout_log_id
    ON log_entry(workout_log_id);

CREATE INDEX IF NOT EXISTS idx_log_entry_exercise_id
    ON log_entry(exercise_id);

CREATE INDEX IF NOT EXISTS idx_workout_exercise_workout_plan_id
    ON workout_exercise(workout_plan_id);