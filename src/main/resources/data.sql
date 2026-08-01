INSERT INTO proyecto (nombre, descripcion, tecnologia, estado)
SELECT 'Sistema de Inventario', 'Sistema para el control y gestión de inventarios en tiempo real.', 'Java, Spring Boot, SQL Server', 'EN DESARROLLO'
WHERE NOT EXISTS (SELECT 1 FROM proyecto WHERE nombre = 'Sistema de Inventario');

INSERT INTO proyecto (nombre, descripcion, tecnologia, estado)
SELECT 'Portal de Ventas', 'Portal web para la gestión de ventas, clientes y facturación.', 'Java, Spring Boot, REST API', 'EN PRODUCCIÓN'
WHERE NOT EXISTS (SELECT 1 FROM proyecto WHERE nombre = 'Portal de Ventas');

INSERT INTO proyecto (nombre, descripcion, tecnologia, estado)
SELECT 'Aplicación de Glucometría', 'Aplicación para el registro y monitoreo de niveles de glucosa.', 'Java, Spring Boot, SQL Server', 'EN DESARROLLO'
WHERE NOT EXISTS (SELECT 1 FROM proyecto WHERE nombre = 'Aplicación de Glucometría');

INSERT INTO proyecto (nombre, descripcion, tecnologia, estado)
SELECT 'Dashboard Administrativo', 'Dashboard con indicadores y reportes para la toma de decisiones.', 'Java, Spring Boot, JPA', 'EN PRUEBAS'
WHERE NOT EXISTS (SELECT 1 FROM proyecto WHERE nombre = 'Dashboard Administrativo');

INSERT INTO proyecto (nombre, descripcion, tecnologia, estado)
SELECT 'E-commerce GatroxM.dev', 'Plataforma de comercio electrónico de la marca GatroxM.dev.', 'Java, Spring Boot, SQL Server', 'EN PRODUCCIÓN'
WHERE NOT EXISTS (SELECT 1 FROM proyecto WHERE nombre = 'E-commerce GatroxM.dev');
