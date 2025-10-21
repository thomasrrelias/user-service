CREATE TABLE users (
                        user_id UUID PRIMARY KEY,
                        name VARCHAR(255) NOT NULL,
                        cpf VARCHAR(20) NOT NULL UNIQUE,
                        email VARCHAR(255) NOT NULL UNIQUE,
                        phone VARCHAR(20) NOT NULL UNIQUE,
                        user_type VARCHAR(50) NOT NULL,
                        created_at TIMESTAMP WITHOUT TIME ZONE NOT NULL,
                        owner_id UUID,

                        CONSTRAINT fk_user_owner FOREIGN KEY (owner_id)
                            REFERENCES users(user_id)
                            ON DELETE SET NULL
);

CREATE TABLE location (
                          location_id UUID PRIMARY KEY,
                          location_type VARCHAR(50) NOT NULL,
                          postal_code VARCHAR(20) NOT NULL,
                          street VARCHAR(255) NOT NULL,
                          number BIGINT NOT NULL,
                          complement VARCHAR(255),
                          neighborhood VARCHAR(255) NOT NULL,
                          city VARCHAR(255) NOT NULL,
                          state VARCHAR(100) NOT NULL,
                          country VARCHAR(100) NOT NULL,
                          owner_id UUID NOT NULL,

                          CONSTRAINT fk_location_owner FOREIGN KEY (owner_id)
                              REFERENCES users(user_id)
                              ON DELETE CASCADE
);

