CREATE TABLE sessions (
    id            BIGINT       NOT NULL AUTO_INCREMENT,
    refresh_token VARCHAR(512) NOT NULL,
    last_used_at  DATETIME(6)  NOT NULL,
    user_id       BIGINT       NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_sessions_refresh_token UNIQUE (refresh_token),
    CONSTRAINT fk_sessions_user FOREIGN KEY (user_id) REFERENCES users (id)
);
