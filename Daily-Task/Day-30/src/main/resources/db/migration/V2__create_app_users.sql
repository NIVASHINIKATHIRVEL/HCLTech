CREATE TABLE app_users (
    user_id BIGINT NOT NULL AUTO_INCREMENT,
    username VARCHAR(80) NOT NULL,
    password_hash VARCHAR(100) NOT NULL,
    user_role VARCHAR(10) NOT NULL,
    PRIMARY KEY (user_id),
    CONSTRAINT uk_app_users_username UNIQUE (username),
    CONSTRAINT chk_app_users_role CHECK (user_role IN ('USER', 'ADMIN'))
) ENGINE=InnoDB;
