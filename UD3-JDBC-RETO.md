# UD3 - JDBC RETO

## 1. Base de datos

La base de datos utilizada para el catálogo de relojes se llama `tienda_relojes`.

## 2. Tablas seleccionadas

Para realizar la consulta de relaciones se han seleccionado las tablas `productos` y `categorias`.

### Tabla `productos`

Contiene la información de los relojes del catálogo, como su identificador, referencia, nombre, descripción, categoría, precio, stock e imagen.

Campos principales:
- `id`: identificador del producto.
- `referencia`: referencia del reloj.
- `nombre`: nombre del reloj.
- `descripcion`: descripción del producto.
- `id_categoria`: identificador de la categoría a la que pertenece.
- `precio`: precio del reloj.
- `stock`: unidades disponibles.
- `imagen`: nombre del archivo de imagen asociado al producto.

### Tabla `categorias`

Contiene las categorías del catálogo.

Campos principales:
- `id_categoria`: identificador de la categoría.
- `nombre`: nombre de la categoría, por ejemplo `Sport` o `Clásico`.

### Relación entre las tablas

La relación se establece mediante el campo `id_categoria`. En `productos`, este campo es una clave foránea que referencia a `categorias.id_categoria`.

## 3. Consulta SQL con JOIN

La consulta combina la información de cada reloj con el nombre de su categoría:

```sql
SELECT
    p.id,
    p.referencia,
    p.nombre,
    p.precio,
    c.nombre AS categoria
FROM productos p
INNER JOIN categorias c
    ON p.id_categoria = c.id_categoria;
```

### Explicación

- `FROM productos p`: selecciona la tabla `productos` y utiliza `p` como alias.
- `INNER JOIN categorias c`: une los productos con sus categorías.
- `ON p.id_categoria = c.id_categoria`: establece la condición de unión entre ambas tablas.
- `c.nombre AS categoria`: muestra el nombre de la categoría en una columna llamada `categoria`.

## 4. Comprobaciones

La consulta se debe ejecutar en MySQL Workbench para comprobar que devuelve los relojes junto con el nombre de su categoría.

Como comprobación adicional, se pueden ejecutar estas consultas:

```sql
SELECT * FROM categorias;

SELECT * FROM productos;
```

**Resultado de las comprobaciones:** 

### Tablas de la base de datos

En la siguiente captura se muestran las tablas utilizadas en el catálogo.

![Tablas de la base de datos](capturas/tablas.png)

### Consulta JOIN
La siguiente consulta combina los datos de los relojes con sus categorías.

![Resultado de la consulta JOIN](capturas/consulta_join.png)

## 5. Problemas encontrados

«No se han encontrado problemas durante la ejecución de la consulta».

## 6. Pruebas Java

La clase `Main` comprueba la conexión al iniciar y ofrece un menú para:
- Listar todos los relojes.
- Buscar un reloj por identificador.
- Buscar por una parte del nombre.
- Listar los relojes junto con su categoría mediante `JOIN`.

Las búsquedas por ID y por nombre utilizan `PreparedStatement`. Se deben ejecutar estas opciones con la base de datos local disponible y completar las evidencias con capturas reales de los resultados. También se debe comprobar una búsqueda sin coincidencias y documentar el error de conexión al detener MySQL o usar temporalmente una configuración incorrecta, restaurando después la configuración correcta.

### Base de datos
![Archivo MySQL](reto2accdd/src/main/resources/tienda_relojes.sql)
