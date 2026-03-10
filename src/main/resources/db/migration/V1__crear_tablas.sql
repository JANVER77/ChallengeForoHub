CREATE TABLE usuarios (
                          id BIGINT AUTO_INCREMENT PRIMARY KEY,
                          nombre VARCHAR(100) NOT NULL,
                          correoelectronico VARCHAR(100) NOT NULL UNIQUE,
                          contrasena VARCHAR(255) NOT NULL
);

CREATE TABLE perfiles (
                          id BIGINT AUTO_INCREMENT PRIMARY KEY,
                          nombre VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE usuario_perfil (
                                usuario_id BIGINT NOT NULL,
                                perfil_id BIGINT NOT NULL,
                                PRIMARY KEY (usuario_id, perfil_id),
                                FOREIGN KEY (usuario_id) REFERENCES usuarios(id) ON DELETE CASCADE,
                                FOREIGN KEY (perfil_id) REFERENCES perfiles(id) ON DELETE CASCADE
);

CREATE TABLE cursos (
                        id BIGINT AUTO_INCREMENT PRIMARY KEY,
                        nombre VARCHAR(100) NOT NULL,
                        categoria VARCHAR(100) NOT NULL
);

CREATE TABLE topicos (
                         id BIGINT AUTO_INCREMENT PRIMARY KEY,
                         titulo VARCHAR(200) NOT NULL,
                         mensaje TEXT NOT NULL,
                         fechacreacion DATETIME NOT NULL,
                         status VARCHAR(20) NOT NULL,
                         usuario_id BIGINT NOT NULL,
                         curso_id BIGINT NOT NULL,
                         FOREIGN KEY (usuario_id) REFERENCES usuarios(id) ON DELETE CASCADE,
                         FOREIGN KEY (curso_id) REFERENCES cursos(id) ON DELETE RESTRICT
);

CREATE TABLE respuestas (
                            id BIGINT AUTO_INCREMENT PRIMARY KEY,
                            mensaje TEXT NOT NULL,
                            fechacreacion DATETIME NOT NULL,
                            solucion BOOLEAN DEFAULT FALSE,
                            topico_id BIGINT NOT NULL,
                            usuario_id BIGINT NOT NULL,
                            FOREIGN KEY (topico_id) REFERENCES topicos(id) ON DELETE CASCADE,
                            FOREIGN KEY (usuario_id) REFERENCES usuarios(id) ON DELETE CASCADE
);