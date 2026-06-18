CREATE TABLE users (
                       id BIGINT NOT NULL AUTO_INCREMENT,

                       oauth_id VARCHAR(255),
                       provider VARCHAR(50) NOT NULL,

                       name VARCHAR(255),
                       email VARCHAR(255),
                       avatar_url TEXT,
                       updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,

                       level INT NOT NULL DEFAULT 1,
                       xp INT NOT NULL DEFAULT 0,
                       gold INT NOT NULL DEFAULT 0,
                       streak INT NOT NULL DEFAULT 0,

                       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

                       PRIMARY KEY (id),

                       UNIQUE KEY uk_users_email (email),
                       INDEX idx_users_oauth (oauth_id),
                       INDEX idx_users_provider (provider)
);