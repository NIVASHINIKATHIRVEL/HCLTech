CREATE TABLE refresh_tokens (
    token_id VARCHAR(36) NOT NULL,
    username VARCHAR(80) NOT NULL,
    expires_at TIMESTAMP(6) NOT NULL,
    revoked BOOLEAN NOT NULL DEFAULT FALSE,
    PRIMARY KEY (token_id),
    INDEX idx_refresh_tokens_username (username)
) ENGINE=InnoDB;
