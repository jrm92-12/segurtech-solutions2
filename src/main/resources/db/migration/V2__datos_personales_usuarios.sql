ALTER TABLE usuarios
  ADD COLUMN nombres VARCHAR(80) NULL,
  ADD COLUMN apellidos VARCHAR(100) NULL,
  ADD COLUMN dni_cifrado VARCHAR(512) NULL,
  ADD COLUMN telefono_cifrado VARCHAR(512) NULL,
  ADD COLUMN direccion_cifrada VARCHAR(512) NULL,
  ADD COLUMN fecha_nacimiento DATE NULL;

UPDATE usuarios
SET nombres = 'Usuario',
    apellidos = 'Registrado',
    dni_cifrado = 'PENDIENTE',
    telefono_cifrado = 'PENDIENTE',
    direccion_cifrada = 'PENDIENTE',
    fecha_nacimiento = '1990-01-01'
WHERE nombres IS NULL;

ALTER TABLE usuarios
  MODIFY COLUMN nombres VARCHAR(80) NOT NULL,
  MODIFY COLUMN apellidos VARCHAR(100) NOT NULL,
  MODIFY COLUMN dni_cifrado VARCHAR(512) NOT NULL,
  MODIFY COLUMN telefono_cifrado VARCHAR(512) NOT NULL,
  MODIFY COLUMN direccion_cifrada VARCHAR(512) NOT NULL,
  MODIFY COLUMN fecha_nacimiento DATE NOT NULL;
