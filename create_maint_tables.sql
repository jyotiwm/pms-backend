-- Maintenance Tables for PMSDEV.db

CREATE TABLE IF NOT EXISTS maint_technician (
    technician_id   INTEGER PRIMARY KEY AUTOINCREMENT,
    hotel_id        INTEGER NOT NULL,
    staff_id        INTEGER,
    employee_code   VARCHAR(20) NOT NULL UNIQUE,
    first_name      VARCHAR(50) NOT NULL,
    last_name       VARCHAR(50),
    trade           VARCHAR(30),
    license_number  VARCHAR(50),
    license_expiry  TEXT,
    phone           VARCHAR(20),
    email           VARCHAR(100),
    status          VARCHAR(20) DEFAULT 'ACTIVE',
    hire_date       TEXT,
    onboarding_status        VARCHAR(20) DEFAULT 'PENDING',
    onboarding_completed_at  TEXT,
    notes           TEXT,
    created_at      TEXT,
    updated_at      TEXT
);

CREATE TABLE IF NOT EXISTS maint_technician_skill (
    skill_id          INTEGER PRIMARY KEY AUTOINCREMENT,
    technician_id     INTEGER NOT NULL,
    skill_category    VARCHAR(50),
    skill_name        VARCHAR(100),
    proficiency_level VARCHAR(20),
    certified         BOOLEAN DEFAULT 0,
    cert_number       VARCHAR(50),
    cert_expiry       TEXT,
    created_at        TEXT,
    FOREIGN KEY (technician_id) REFERENCES maint_technician(technician_id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS maint_technician_capacity (
    capacity_id          INTEGER PRIMARY KEY AUTOINCREMENT,
    technician_id        INTEGER NOT NULL,
    max_hours_per_day    REAL DEFAULT 8.0,
    max_jobs_per_day     INTEGER DEFAULT 10,
    avg_travel_buffer_min INTEGER DEFAULT 15,
    effective_from       TEXT NOT NULL,
    effective_to         TEXT,
    created_at           TEXT,
    FOREIGN KEY (technician_id) REFERENCES maint_technician(technician_id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS maint_technician_schedule (
    schedule_id       INTEGER PRIMARY KEY AUTOINCREMENT,
    technician_id     INTEGER NOT NULL,
    work_date         TEXT NOT NULL,
    shift_start       TEXT,
    shift_end         TEXT,
    available_minutes INTEGER,
    status            VARCHAR(20) DEFAULT 'SCHEDULED',
    notes             TEXT,
    created_at        TEXT,
    FOREIGN KEY (technician_id) REFERENCES maint_technician(technician_id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS maint_onboarding_step (
    step_id          INTEGER PRIMARY KEY AUTOINCREMENT,
    hotel_id         INTEGER NOT NULL,
    step_name        VARCHAR(100) NOT NULL,
    step_description TEXT,
    required         BOOLEAN DEFAULT 1,
    step_order       INTEGER,
    active           BOOLEAN DEFAULT 1
);

CREATE TABLE IF NOT EXISTS maint_onboarding_progress (
    progress_id   INTEGER PRIMARY KEY AUTOINCREMENT,
    technician_id INTEGER NOT NULL,
    step_id       INTEGER NOT NULL,
    status        VARCHAR(20) DEFAULT 'PENDING',
    completed_at  TEXT,
    completed_by  VARCHAR(100),
    notes         TEXT,
    FOREIGN KEY (technician_id) REFERENCES maint_technician(technician_id) ON DELETE CASCADE,
    FOREIGN KEY (step_id)       REFERENCES maint_onboarding_step(step_id)
);

CREATE TABLE IF NOT EXISTS maint_asset (
    asset_id        INTEGER PRIMARY KEY AUTOINCREMENT,
    hotel_id        INTEGER NOT NULL,
    asset_code      VARCHAR(20) UNIQUE,
    asset_name      VARCHAR(100) NOT NULL,
    asset_type      VARCHAR(50),
    location_type   VARCHAR(20),
    location_ref    VARCHAR(50),
    manufacturer    VARCHAR(100),
    model_number    VARCHAR(100),
    serial_number   VARCHAR(100),
    install_date    TEXT,
    warranty_expiry TEXT,
    last_serviced_at TEXT,
    next_service_due TEXT,
    status          VARCHAR(20) DEFAULT 'OPERATIONAL',
    notes           TEXT,
    created_at      TEXT,
    updated_at      TEXT
);

CREATE TABLE IF NOT EXISTS maint_work_order (
    work_order_id    INTEGER PRIMARY KEY AUTOINCREMENT,
    hotel_id         INTEGER NOT NULL,
    wo_number        VARCHAR(20) UNIQUE,
    source           VARCHAR(20),
    reported_by      VARCHAR(100),
    asset_id         INTEGER,
    location_type    VARCHAR(20),
    location_ref     VARCHAR(50),
    issue_category   VARCHAR(50),
    title            VARCHAR(200) NOT NULL,
    description      TEXT,
    priority         VARCHAR(10) DEFAULT 'NORMAL',
    status           VARCHAR(20) DEFAULT 'OPEN',
    assigned_to      INTEGER,
    assigned_at      TEXT,
    assigned_by      VARCHAR(100),
    scheduled_date   TEXT,
    scheduled_start  TEXT,
    started_at       TEXT,
    completed_at     TEXT,
    time_spent_minutes INTEGER,
    resolution_notes TEXT,
    verified_by      VARCHAR(100),
    verified_at      TEXT,
    sla_due_at       TEXT,
    created_at       TEXT,
    updated_at       TEXT,
    FOREIGN KEY (asset_id)    REFERENCES maint_asset(asset_id),
    FOREIGN KEY (assigned_to) REFERENCES maint_technician(technician_id)
);

CREATE TABLE IF NOT EXISTS maint_work_order_skill_req (
    req_id         INTEGER PRIMARY KEY AUTOINCREMENT,
    work_order_id  INTEGER NOT NULL,
    skill_category VARCHAR(50) NOT NULL,
    min_proficiency VARCHAR(20),
    required       BOOLEAN DEFAULT 1,
    FOREIGN KEY (work_order_id) REFERENCES maint_work_order(work_order_id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS maint_pm_schedule (
    schedule_id           INTEGER PRIMARY KEY AUTOINCREMENT,
    hotel_id              INTEGER NOT NULL,
    asset_id              INTEGER,
    asset_type_target     VARCHAR(50),
    schedule_name         VARCHAR(200) NOT NULL,
    description           TEXT,
    required_skill        VARCHAR(50),
    frequency_type        VARCHAR(20),
    frequency_value       INTEGER,
    day_of_week           VARCHAR(10),
    day_of_month          INTEGER,
    estimated_duration_min INTEGER,
    preferred_technician_id INTEGER,
    requires_blockout     BOOLEAN DEFAULT 0,
    blockout_hours        INTEGER DEFAULT 2,
    active                BOOLEAN DEFAULT 1,
    last_executed_at      TEXT,
    next_due_date         TEXT,
    created_at            TEXT,
    FOREIGN KEY (asset_id) REFERENCES maint_asset(asset_id)
);

CREATE TABLE IF NOT EXISTS maint_pm_checklist_item (
    item_id     INTEGER PRIMARY KEY AUTOINCREMENT,
    schedule_id INTEGER NOT NULL,
    step_number INTEGER,
    instruction TEXT NOT NULL,
    required    BOOLEAN DEFAULT 1,
    active      BOOLEAN DEFAULT 1,
    FOREIGN KEY (schedule_id) REFERENCES maint_pm_schedule(schedule_id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS maint_pm_execution (
    execution_id        INTEGER PRIMARY KEY AUTOINCREMENT,
    schedule_id         INTEGER NOT NULL,
    hotel_id            INTEGER NOT NULL,
    assigned_to         INTEGER NOT NULL,
    planned_date        TEXT NOT NULL,
    actual_start        TEXT,
    actual_end          TEXT,
    time_spent_minutes  INTEGER,
    status              VARCHAR(20) DEFAULT 'PLANNED',
    checklist_completed BOOLEAN DEFAULT 0,
    overall_result      VARCHAR(20),
    notes               TEXT,
    approved_by         VARCHAR(100),
    approved_at         TEXT,
    created_at          TEXT,
    FOREIGN KEY (schedule_id) REFERENCES maint_pm_schedule(schedule_id),
    FOREIGN KEY (assigned_to) REFERENCES maint_technician(technician_id)
);

CREATE TABLE IF NOT EXISTS maint_pm_checklist_result (
    result_id    INTEGER PRIMARY KEY AUTOINCREMENT,
    execution_id INTEGER NOT NULL,
    item_id      INTEGER NOT NULL,
    completed    BOOLEAN DEFAULT 0,
    result_notes TEXT,
    photo_url    TEXT,
    FOREIGN KEY (execution_id) REFERENCES maint_pm_execution(execution_id) ON DELETE CASCADE,
    FOREIGN KEY (item_id)      REFERENCES maint_pm_checklist_item(item_id)
);

CREATE TABLE IF NOT EXISTS maint_calendar_block (
    block_id       INTEGER PRIMARY KEY AUTOINCREMENT,
    hotel_id       INTEGER NOT NULL,
    block_type     VARCHAR(20),
    room_number    VARCHAR(10),
    asset_id       INTEGER,
    area_ref       VARCHAR(50),
    blocked_from   TEXT NOT NULL,
    blocked_to     TEXT NOT NULL,
    reason         VARCHAR(200),
    work_order_id  INTEGER,
    pm_execution_id INTEGER,
    status         VARCHAR(20) DEFAULT 'ACTIVE',
    blocked_by     VARCHAR(100),
    created_at     TEXT,
    updated_at     TEXT,
    FOREIGN KEY (asset_id)        REFERENCES maint_asset(asset_id),
    FOREIGN KEY (work_order_id)   REFERENCES maint_work_order(work_order_id),
    FOREIGN KEY (pm_execution_id) REFERENCES maint_pm_execution(execution_id)
);

CREATE TABLE IF NOT EXISTS maint_parts_request (
    request_id      INTEGER PRIMARY KEY AUTOINCREMENT,
    work_order_id   INTEGER,
    pm_execution_id INTEGER,
    part_name       VARCHAR(200) NOT NULL,
    part_number     VARCHAR(100),
    quantity_needed REAL NOT NULL,
    unit            VARCHAR(20),
    cost_estimate   REAL,
    status          VARCHAR(20) DEFAULT 'REQUESTED',
    requested_by    INTEGER,
    approved_by     VARCHAR(100),
    created_at      TEXT,
    FOREIGN KEY (work_order_id)   REFERENCES maint_work_order(work_order_id),
    FOREIGN KEY (pm_execution_id) REFERENCES maint_pm_execution(execution_id)
);

CREATE TABLE IF NOT EXISTS maint_sla_rule (
    rule_id            INTEGER PRIMARY KEY AUTOINCREMENT,
    hotel_id           INTEGER NOT NULL,
    priority           VARCHAR(10) NOT NULL,
    issue_category     VARCHAR(50),
    response_minutes   INTEGER NOT NULL,
    resolution_minutes INTEGER NOT NULL,
    escalate_to        VARCHAR(100),
    active             BOOLEAN DEFAULT 1
);

-- Indexes
CREATE INDEX IF NOT EXISTS idx_maint_tech_hotel    ON maint_technician(hotel_id);
CREATE INDEX IF NOT EXISTS idx_maint_tech_status   ON maint_technician(status);
CREATE INDEX IF NOT EXISTS idx_maint_asset_hotel   ON maint_asset(hotel_id);
CREATE INDEX IF NOT EXISTS idx_maint_wo_hotel      ON maint_work_order(hotel_id);
CREATE INDEX IF NOT EXISTS idx_maint_wo_status     ON maint_work_order(status);
CREATE INDEX IF NOT EXISTS idx_maint_wo_assigned   ON maint_work_order(assigned_to);
CREATE INDEX IF NOT EXISTS idx_maint_pm_hotel      ON maint_pm_schedule(hotel_id);
CREATE INDEX IF NOT EXISTS idx_maint_exec_schedule ON maint_pm_execution(schedule_id);
CREATE INDEX IF NOT EXISTS idx_maint_exec_status   ON maint_pm_execution(status);
CREATE INDEX IF NOT EXISTS idx_maint_cal_hotel     ON maint_calendar_block(hotel_id);
