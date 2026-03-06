    create table topicos(
            id BIGINT NOT NULL AUTO_INCREMENT,
            titulo VARCHAR(100) NOT NULL,
            mensaje TEXT NOT NULL,
            fecha_creacion DATE NOT NULL,
            estado ENUM('ABIERTO', 'RESPONDIDO', 'SOLUCIONADO', 'CERRADO'),
            autor_id BIGINT NOT NULL,
            curso_id BIGINT NOT NULL,

            PRIMARY KEY (id),
            FOREIGN KEY (autor_id) REFERENCES usuarios(id),
            FOREIGN KEY (curso_id) REFERENCES cursos(id)
    );