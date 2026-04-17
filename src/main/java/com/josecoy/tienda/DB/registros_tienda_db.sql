#Estos son algunos registros hechos para probar la aplicación.
#Nota: Estas contraseñas no estan encriptadas, se encriptaran cuando el usuario se crea desde la web o los datos son editados.

INSERT INTO usuario (nombre_usuario, apellido_usuario, edad_usuario, correo_usuario, password) VALUES
('Juan', 'Perez', 25, 'juan@a.com', '123456'),
('Maria', 'Lopez', 30, 'maria@a.com', 'abcdef'),
('Carlos', 'Ramirez', 22, 'carlos@a.com', 'qwerty'),
('Ana', 'Gomez', 28, 'ana@a.com', '123abc'),
('Luis', 'Martinez', 35, 'luis@a.com', 'pass12');

INSERT INTO categoria (nombre_categoria, descripcion_categoria) VALUES
('Electrónica', 'Dispositivos electrónicos'),
('Ropa', 'Prendas de vestir'),
('Hogar', 'Artículos para el hogar'),
('Deportes', 'Equipos deportivos'),
('Libros', 'Libros y educación');

INSERT INTO producto (nombre_producto, precio_producto, stock, id_categoria) VALUES
('Laptop', 7500.00, 10, 1),
('Audífonos', 250.00, 50, 1),
('Camiseta', 120.00, 100, 2),
('Sofá', 3000.00, 5, 3),
('Balón', 80.00, 40, 4),
('Libro Java', 200.00, 20, 5);

INSERT INTO pedido (fecha_pedido, total_pedido, id_usuario) VALUES
('2026-04-10', 7750.00, 1),
('2026-04-11', 120.00, 2),
('2026-04-12', 3080.00, 3),
('2026-04-13', 200.00, 4),
('2026-04-14', 250.00, 5);

INSERT INTO detalle_pedido (cantidad, precio_unitario, id_pedido, id_producto) VALUES
(1, 7500.00, 1, 1),
(1, 250.00, 1, 2),
(1, 120.00, 2, 3),
(1, 3000.00, 3, 4),
(1, 80.00, 3, 5),
(1, 200.00, 4, 6),
(1, 250.00, 5, 2);