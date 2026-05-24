CREATE TABLE users (
                       id         BIGINT AUTO_INCREMENT PRIMARY KEY,
                       email      VARCHAR(255) NOT NULL UNIQUE,
                       name       VARCHAR(255),
                       provider   VARCHAR(50),        -- 'google' or 'github'
                       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);