CREATE TABLE usuario (
                          id BIGINT AUTO_INCREMENT PRIMARY KEY,
                          nombre VARCHAR(100) NOT NULL,
                          correo VARCHAR(100) NOT NULL UNIQUE,
                          contrasena VARCHAR(255) NOT NULL
);

CREATE TABLE perfil (
                          id BIGINT AUTO_INCREMENT PRIMARY KEY,
                          perfil VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE usuario_perfil (
                                usuario_id BIGINT NOT NULL,
                                perfil_id BIGINT NOT NULL,
                                PRIMARY KEY (usuario_id, perfil_id),
                                FOREIGN KEY (usuario_id) REFERENCES usuario(id) ON DELETE CASCADE,
                                FOREIGN KEY (perfil_id) REFERENCES perfil(id) ON DELETE CASCADE
);

CREATE TABLE curso (
                        id BIGINT AUTO_INCREMENT PRIMARY KEY,
                        nombre VARCHAR(100) NOT NULL,
                        categoria VARCHAR(100) NOT NULL
);

CREATE TABLE topico (
                         id BIGINT AUTO_INCREMENT PRIMARY KEY,
                         titulo VARCHAR(200) NOT NULL,
                         mensaje TEXT NOT NULL,
                         fechacreacion DATETIME NOT NULL,
                         status VARCHAR(20) NOT NULL,
                         autor BIGINT NOT NULL,
                         curso BIGINT NOT NULL,
                         FOREIGN KEY (autor) REFERENCES usuario(id) ON DELETE CASCADE,
                         FOREIGN KEY (curso) REFERENCES curso(id) ON DELETE RESTRICT
);

CREATE TABLE respuesta (
                            id BIGINT AUTO_INCREMENT PRIMARY KEY,
                            mensaje TEXT NOT NULL,
                            fechacreacion DATETIME NOT NULL,
                            estado BOOLEAN DEFAULT FALSE,
                            topico BIGINT NOT NULL,
                            autor BIGINT NOT NULL,
                            FOREIGN KEY (topico) REFERENCES topico(id) ON DELETE CASCADE,
                            FOREIGN KEY (autor) REFERENCES usuario(id) ON DELETE CASCADE
);