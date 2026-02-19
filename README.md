# Videoclub - Gestión de Películas

Aplicación de escritorio desarrollada en Java (Swing) para la gestión del catálogo de películas de un videoclub. Permite registrar, consultar, modificar y eliminar películas con su respectivo póster.

## Funcionalidades

- Agregar, modificar y eliminar películas
- Campos: título, director, género, duración, fecha de estreno y póster
- Búsqueda de películas
- Visualización del catálogo en tabla
- Carga de imagen de póster desde el equipo

## Tecnologías

- Java (Swing)
- MySQL 8.0
- JCalendar 1.4
- NetBeans (Ant)

## Requisitos

- JDK 8 o superior
- MySQL Server (puerto 3310)
- NetBeans IDE

## Configuración de la base de datos

1. Importar el script incluido en el proyecto:
   ```sql
   mysql -u root -p < lib/videoclub.sql
   ```
2. Verificar en `src/config/Conexion.java` que los datos de conexión coincidan con tu entorno:
   ```java
   con = DriverManager.getConnection("jdbc:mysql://localhost:3310/videoclub", "root", "");
   ```
   Ajusta el puerto, usuario y contraseña si es necesario.

## Dependencias (en `lib/`)

- `jcalendar-1.4.jar`
- `mysql-connector-j-8.0.31.jar`

Ambos JARs ya están incluidos en la carpeta `lib/` del proyecto.
