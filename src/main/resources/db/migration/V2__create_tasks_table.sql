CREATE TABLE tasks (
                       id BIGINT NOT NULL AUTO_INCREMENT,

                       user_id BIGINT NOT NULL,

                       title VARCHAR(255) NOT NULL,
                       description TEXT,

                       xp_reward INT NOT NULL DEFAULT 10,
                       gold_reward INT NOT NULL DEFAULT 0,

                       status VARCHAR(50) NOT NULL DEFAULT 'PENDING',

                       due_date TIMESTAMP NULL,

                       created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                       completed_at TIMESTAMP NULL,

                       PRIMARY KEY (id),

                       INDEX idx_tasks_user (user_id),
                       INDEX idx_tasks_status (status),

                       CONSTRAINT fk_tasks_user
                           FOREIGN KEY (user_id)
                               REFERENCES users(id)
                               ON DELETE CASCADE
);