# Configuración de la Base de Datos (RETO)

## 1. Requisitos previos
- Tener instalado el sistema gestor de bases de datos (por ejemplo, MySQL / MariaDB / PostgreSQL).
- Gestor de dependencias configurado (Maven o Gradle) con el driver JDBC correspondiente en el archivo `pom.xml` o `build.gradle`.

## 2. Creación de la Base de Datos
Ejecutad el script SQL de vuestro proyecto para crear las tablas necesarias:
\`\`\`sql
CREATE DATABASE nombre_tu_reto;
-- Y vuestras sentencias CREATE TABLE...
\`\`\`

## 3. Configuración de Credenciales
Crea un archivo llamado \`database.properties\` dentro de la ruta \`src/main/resources/\` (este archivo está ignorado en el \`.gitignore\` por seguridad). Utiliza la siguiente plantilla:

\`\`\`properties
db.url=jdbc:mysql://localhost:3306/nombre_tu_reto
db.user=tu_usuario_local
db.password=tu_contraseña_local
\`\`\`
