# Configuración de la Base de Datos (RETO)

## 1. Requisitos previos
- Tener instalado el sistema gestor de bases de datos (en este caso usaremos MySQL).
- Gestor de dependencias configurado (Maven o Gradle) con el driver JDBC correspondiente en el archivo `pom.xml` o `build.gradle`.

## 2. Creación de la Base de Datos
Hay que ejecutar el script SQL de nuestro proyecto para crear las tablas necesarias:
\`\`\`sql
CREATE DATABASE IF NOT EXISTS tienda_relojes;
-- USE tienda_relojes;

CREATE TABLE IF NOT EXISTS categorias (
    id_categoria INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS productos (
    id INT PRIMARY KEY,
    referencia VARCHAR(20) NOT NULL UNIQUE,
    nombre VARCHAR(100) NOT NULL,
    descripcion VARCHAR(255),
    id_categoria INT NOT NULL,
    precio DECIMAL(10,2) NOT NULL,
    stock INT NOT NULL,
    imagen VARCHAR(100),
    FOREIGN KEY (id_categoria) REFERENCES categorias(id_categoria)
);
\`\`\`

## 3. Configuración de Credenciales
Creamos un archivo llamado \`database.properties\` dentro de la ruta \`src/main/resources/\` (este archivo está ignorado en el \`.gitignore\` por seguridad). Utilizamos la siguiente plantilla:

\`\`\`properties
db.url=jdbc:mysql://localhost:3306/nombre_tu_reto
db.user=tu_usuario_local
db.password=tu_contraseña_local
\`\`\`
