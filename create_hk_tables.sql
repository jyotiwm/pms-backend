-- Housekeeping Tables for PMSDEV.db

CREATE TABLE IF NOT EXISTS hk_staff (
    staff_id        INTEGER PRIMARY KEY AUTOINCREMENT,
    hotel_id        INTEGER NOT NULL,
    employee_code   VARCHAR(20) NOT NULL UNIQUE,
    first_name      VARCHAR(50) NOT NULL,
    last_name       VARCHAR(50),
    gender          VARCHAR(10),
    phone           VARCHAR(20),
    email           VARCHAR(100),
    role            VARCHAR(30) NOT NULL,
    employment_type VARCHAR(20),
    hire_date       TEXT,
    status          VARCHAR(20) DEFAULT 'ACTIVE',
    created_at      TEXT,
    updated_at      TEXT
);

CREATE TABLE IF NOT EXISTS hk_zone (
    zone_id     INTEGER PRIMARY KEY AUTOINCREMENT,
    hotel_id    INTEGER NOT NULL,
    zone_name   VARCHAR(50) NOT NULL,
    description TEXT,
    active      BOOLEAN DEFAULT 1,
    created_at  TEXT
);

CREATE TABLE IF NOT EXISTS hk_staff_zone (
    zone_assignment_id INTEGER PRIMARY KEY AUTOINCREMENT,
    staff_id           INTEGER NOT NULL,
    zone_id            INTEGER NOT NULL,
    floor_id           INTEGER,
    effective_date     TEXT NOT NULL,
    active             BOOLEAN DEFAULT 1,
    FOREIGN KEY (staff_id) REFERENCES hk_staff(staff_id) ON DELETE CASCADE,
    FOREIGN KEY (zone_id)  REFERENCES hk_zone(zone_id)
);

CREATE TABLE IF NOT EXISTS hk_staff_shift (
    shift_id        INTEGER PRIMARY KEY AUTOINCREMENT,
    staff_id        INTEGER NOT NULL,
    shift_name      VARCHAR(50) NOT NULL,
    start_time      TEXT NOT NULL,
    end_time        TEXT NOT NULL,
    working_minutes INTEGER,
    created_at      TEXT,
    FOREIGN KEY (staff_id) REFERENCES hk_staff(staff_id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS hk_staff_skill (
    skill_id   INTEGER PRIMARY KEY AUTOINCREMENT,
    staff_id   INTEGER NOT NULL,
    skill_type VARCHAR(50) NOT NULL,
    certified  BOOLEAN DEFAULT 0,
    created_at TEXT,
    FOREIGN KEY (staff_id) REFERENCES hk_staff(staff_id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS hk_staff_productivity (
    productivity_id      INTEGER PRIMARY KEY AUTOINCREMENT,
    staff_id             INTEGER NOT NULL,
    rooms_per_shift      INTEGER,
    minutes_per_shift    INTEGER,
    max_workload_minutes INTEGER,
    experience_level     VARCHAR(20),
    FOREIGN KEY (staff_id) REFERENCES hk_staff(staff_id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS hk_staff_device (
    device_id     INTEGER PRIMARY KEY AUTOINCREMENT,
    staff_id      INTEGER NOT NULL,
    device_type   VARCHAR(30),
    device_uuid   VARCHAR(100),
    last_login    TEXT,
    registered_at TEXT,
    FOREIGN KEY (staff_id) REFERENCES hk_staff(staff_id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS hk_staff_documents (
    document_id   INTEGER PRIMARY KEY AUTOINCREMENT,
    staff_id      INTEGER NOT NULL,
    document_type VARCHAR(50),
    file_url      TEXT,
    expiry_date   TEXT,
    uploaded_at   TEXT,
    FOREIGN KEY (staff_id) REFERENCES hk_staff(staff_id) ON DELETE CASCADE
);

-- Indexes
CREATE INDEX IF NOT EXISTS idx_hk_staff_hotel       ON hk_staff(hotel_id);
CREATE INDEX IF NOT EXISTS idx_hk_staff_status      ON hk_staff(status);
CREATE INDEX IF NOT EXISTS idx_hk_staff_role        ON hk_staff(role);
CREATE INDEX IF NOT EXISTS idx_hk_zone_hotel        ON hk_zone(hotel_id);
CREATE INDEX IF NOT EXISTS idx_hk_staff_zone_staff  ON hk_staff_zone(staff_id);
CREATE INDEX IF NOT EXISTS idx_hk_staff_zone_zone   ON hk_staff_zone(zone_id);
CREATE INDEX IF NOT EXISTS idx_hk_staff_zone_date   ON hk_staff_zone(effective_date);
CREATE INDEX IF NOT EXISTS idx_hk_shift_staff       ON hk_staff_shift(staff_id);
CREATE INDEX IF NOT EXISTS idx_hk_skill_staff       ON hk_staff_skill(staff_id);
CREATE INDEX IF NOT EXISTS idx_hk_productivity_staff ON hk_staff_productivity(staff_id);
CREATE INDEX IF NOT EXISTS idx_hk_device_staff      ON hk_staff_device(staff_id);
CREATE INDEX IF NOT EXISTS idx_hk_document_staff    ON hk_staff_documents(staff_id);
CREATE INDEX IF NOT EXISTS idx_hk_document_expiry   ON hk_staff_documents(expiry_date);
