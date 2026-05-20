INSERT INTO categoria (nombre) VALUES
                                   ('Tecnología'),
                                   ('Ropa'),
                                   ('Hogar'),
                                   ('Accesorios');

INSERT INTO producto (nombre, descripcion, precio, imagen, stock, categoria_id) VALUES
                                                                                    ('Mouse inalámbrico', 'Mouse ergonómico con conexión USB.', 12.99, 'mouse.jpg', 25, 1),
                                                                                    ('Teclado mecánico', 'Teclado mecánico con iluminación LED.', 39.99, 'teclado.jpg', 15, 1),
                                                                                    ('Camiseta básica', 'Camiseta de algodón disponible en varias tallas.', 9.50, 'camiseta.jpg', 40, 2),
                                                                                    ('Taza personalizada', 'Taza de cerámica ideal para regalos.', 6.75, 'taza.jpg', 30, 3),
                                                                                    ('Mochila urbana', 'Mochila resistente para uso diario.', 24.99, 'mochila.jpg', 20, 4);