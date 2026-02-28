CREATE TABLE usuarios (
    id BIGINT NOT NULL AUTO_INCREMENT,
    login VARCHAR(100) NOT NULL,
    clave VARCHAR(300) NOT NULL,
    PRIMARY KEY (id)
);

-- Insertamos un usuario de prueba (login: juan / clave: 123456 en BCrypt)
-- IMPORTANTE: En Security no guardamos texto plano, usamos BCrypt.
INSERT INTO usuarios (login, clave)
VALUES ('juan', '$2a$10$Y56qAyMo8WEbaBWtH3fO0e.8s7T7SIn.JmR.uK1uX.OIdvVqP/Dte');