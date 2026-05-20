DROP TABLE IF EXISTS producto;
DROP TABLE IF EXISTS categoria;

CREATE TABLE categoria (
                           id BIGSERIAL PRIMARY KEY,
                           nombre VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE producto (
                          id BIGSERIAL PRIMARY KEY,
                          nombre VARCHAR(150) NOT NULL,
                          descripcion TEXT,
                          precio NUMERIC(10,2) NOT NULL CHECK (precio >= 0),
                          imagen VARCHAR(255),
                          stock INTEGER NOT NULL DEFAULT 0 CHECK (stock >= 0),
                          categoria_id BIGINT NOT NULL,
                          CONSTRAINT fk_producto_categoria
                              FOREIGN KEY (categoria_id)
                                  REFERENCES categoria(id)
                                  ON DELETE RESTRICT
                                  ON UPDATE CASCADE
);