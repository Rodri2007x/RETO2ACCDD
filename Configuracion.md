# Configuración de la Base de Datos (RETO)

## 1. Requisitos previos
- Tener instalado el sistema gestor de bases de datos (en este caso usaremos MySQL).
- Java 17 o superior.
- Gestor de dependencias configurado Maven y el conector MySQL Connector/J incluido en el proyecto.

## 2. Creación de la Base de Datos
En MySQL Workbench, ejecuta el script `reto2accdd/src/main/resources/tienda_relojes.sql`.
Si ya existen las categorías y productos, no vuelvas a ejecutar los `INSERT`, porque las restricciones `UNIQUE` pueden producir errores por datos duplicados.
\`\`\`

## 3. Configuración de la conexión
Copia el archivo `reto2accdd/src/main/resources/db.properties.example` con el nombre `db.properties` en la misma carpeta (`src/main/resources/`).

Edita `db.properties` con los datos de tu instalación local. Ejemplo:

```properties
db.url=jdbc:mysql://localhost:3306/tienda_relojes?sslMode=DISABLED&allowPublicKeyRetrieval=true
db.user=TU_USUARIO
db.password=TU_CONTRASENA
```

Sustituye los valores de usuario y contraseña por los tuyos. No compartas ni subas `db.properties` al repositorio; `.gitignore` excluye ese archivo.

## 4. Ejecutar el programa
Abre el proyecto Maven `reto2accdd` en el IDE y ejecuta `com.reto2accdd.Main`.
El programa comprobará la conexión y mostrará un menú para listar relojes, buscar por ID, buscar por nombre y consultar los relojes con su categoría.