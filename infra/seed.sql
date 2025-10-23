USE shopease;
SET FOREIGN_KEY_CHECKS=0;
START TRANSACTION;



-- Usuarios
INSERT INTO usuarios (nombre, email, telefono, direccion, contraseñxa) VALUES
('Juan Pérez', 'juan@example.com', '3101234567', 'Calle 123, Bogotá', '123456'),
('María López', 'admininicial@gmail.com', '3119876543', 'Carrera 45, Medellín', '$2a$10$hZGHpIZM/Zkx1rj3YEX4pux8xl2zc4JprVDwZt5k37n0nTcbVYbkS'),
('Carlos Gómez', 'carlos@example.com', '3124567890', 'Av. 7, Cali', 'password');

-- Proveedores
INSERT INTO proveedores (nombre) VALUES
('Proveedor A'),('Proveedor B'),('Proveedor C');

-- Productos (si la BD está vacía, los IDs 1,2,3 existen para proveedores)
INSERT INTO productos (nombre, descripcion, precio, stock, id_proveedor, imagen_url) VALUES
('Camiseta Deportiva', 'Camiseta de algodón para deporte', 25000, 50, 1, 'https://example.com/camiseta.jpg'),
('Pantalón Jeans', 'Pantalón azul clásico', 80000, 30, 2, 'https://example.com/jeans.jpg'),
('Zapatillas Running', 'Zapatillas cómodas para correr', 120000, 20, 1, 'https://example.com/zapatillas.jpg'),
('Gorra Casual', 'Gorra unisex ajustable', 20000, 40, 3, 'https://example.com/gorra.jpg'),
('Chaqueta Impermeable', 'Chaqueta para lluvia, color negro', 150000, 15, 2, 'https://example.com/chaqueta.jpg');

-- Pedidos
INSERT INTO pedidos (id_usuario, total, estado, direccion_envio) VALUES
(1, 145000, 'Pendiente', 'Calle 123, Bogotá'),
(2, 20000, 'Enviado', 'Carrera 45, Medellín');

-- Detalles de Pedido
INSERT INTO detalles_pedido (id_pedido, id_producto, cantidad, precio_unitario) VALUES
(1, 1, 2, 25000),
(1, 2, 1, 80000),
(2, 4, 1, 20000);

-- Medios de Pago
INSERT INTO medios_pago (nombre_medio, descripcion, activo) VALUES
('Tarjeta de Crédito', 'Visa, Mastercard y Amex', TRUE),
('Transferencia Bancaria', 'Transferencia a cuentas bancarias locales', TRUE),
('Pago contra entrega', 'Pago en efectivo al recibir', TRUE);

-- Pagos
INSERT INTO pagos (id_pedido, monto, id_medio_pago) VALUES
(1, 145000, 1),
(2, 20000, 3);

-- Envíos
INSERT INTO envios (id_pedido, fecha_envio, empresa_envio, numero_seguimiento) VALUES
(2, NOW(), 'Servientrega', 'ABC123XYZ');

-- Opiniones
INSERT INTO opiniones (id_producto, id_usuario, calificacion, comentario) VALUES
(1, 1, 5, 'Muy buena calidad'),
(2, 2, 4, 'Cómodo pero un poco caro'),
(4, 3, 5, 'Excelente gorra, me encantó');

-- Carrito de Compras
INSERT INTO carrito_compras (id_usuario, id_producto, cantidad) VALUES
(1, 3, 1),
(2, 5, 2);

COMMIT;
SET FOREIGN_KEY_CHECKS=1;
