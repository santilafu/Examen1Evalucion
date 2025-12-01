# 📋 CRUD Clientes – Examen 1ª Evaluación DAM

Aplicación de escritorio en **Java + Swing** que realiza un **CRUD completo de clientes** sobre una base de datos **MariaDB** en **XAMPP**.  
El objetivo es simular un examen de 1ª evaluación de Programación / Acceso a Datos.

Proyecto desarrollado en **IntelliJ IDEA**, sin Maven ni Gradle, usando **JDBC** “a pelo”.

---

## 🧱 Funcionalidad

La aplicación permite:

- ✅ **Listar** todos los clientes de la tabla `clientes`
- ➕ **Agregar** nuevos clientes
- ✏️ **Actualizar** datos de un cliente existente
- 🗑️ **Eliminar** clientes
- 🧹 **Limpiar** el formulario
- 🔄 **Refrescar** la tabla con los datos actuales de la BD

La tabla `clientes` contiene:

- `id` (INT, PK, AUTO_INCREMENT)
- `nombre` (VARCHAR(100), NOT NULL)
- `apellidos` (VARCHAR(150), NOT NULL)
- `email` (VARCHAR(150))
- `telefono` (VARCHAR(20))
- `direccion` (VARCHAR(200))
- `fecha_registro` (DATETIME, NOT NULL, `DEFAULT CURRENT_TIMESTAMP`)

La tabla se crea **automáticamente** desde código si no existe.

---

## 🛠️ Tecnologías utilizadas

- **Lenguaje:** Java (JDK 23 / 24)
- **IDE:** IntelliJ IDEA
- **Interfaz gráfica:** Swing
- **Base de datos:** MariaDB (servidor XAMPP)
- **Conexión:** JDBC + MariaDB Connector/J

---

## 📦 Requisitos previos

1. **Windows 10/11**
2. **XAMPP** instalado y funcionando
    - Módulo **MySQL/MariaDB** arrancado
    - Puerto por defecto: `3306` (si usas otro, cámbialo en `ConexionBD`)
3. **JDK** instalado (se ha usado Corretto 23 / JDK 24)
4. **IntelliJ IDEA**
5. **Conector JDBC de MariaDB** (`mariadb-java-client-x.x.x.jar`)

---

## 🔌 Configuración del conector MariaDB en IntelliJ

### 1. Descargar el conector

1. Abre el navegador.
2. Busca: `MariaDB Connector/J download`.
3. En la página oficial de MariaDB, descarga el `.jar` del conector, algo como:
    - `mariadb-java-client-3.x.x.jar`

### 2. Colocar el `.jar` en el proyecto

1. Dentro de la carpeta del proyecto, crea una carpeta: `lib`
2. Copia el archivo:
    - `mariadb-java-client-3.x.x.jar`
      dentro de `lib`.

### 3. Añadir el `.jar` al classpath de IntelliJ

1. En IntelliJ:
    - `File` → `Project Structure…`
2. En la izquierda: `Modules`
3. Pestaña: `Dependencies`
4. Botón `+` → `JARs or directories…`
5. Selecciona el `.jar` de la carpeta `lib`
6. Asegúrate de que la **Scope** esté en **Compile**
7. Pulsa `Apply` y luego `OK`
8. Haz un `Build` → `Rebuild Project`

Si esto no está bien, saldrá el clásico error:

> `No suitable driver found for jdbc:mariadb://...`

---

## 🗃️ Base de datos y tabla

La aplicación se conecta a:

- Host: `localhost`
- Puerto: `3307`
- Usuario: `root`
- Contraseña: `""` 
- Base de datos: `clientes`

La clase `ConexionBD`:

1. Se conecta al servidor MariaDB sin BD:
   ```sql
   CREATE DATABASE IF NOT EXISTS clientes;


## Estructura del proyecto
```
Examen/
├── src/
│   ├── modelo/
│   │   └── Cliente.java
│   ├── dao/
│   │   ├── ConexionBD.java
│   │   └── ClienteDAO.java
│   └── vista/
│       └── VentanaClientes.java
├── lib/
│   └── mariadb-connector-java.jar
└── README.md
```

## Ejecución
1. Compila el proyecto:
   ```bash
    Desde el Main 
   ```

## Capturas de pantalla
_![img.png](img.png)
![img_1.png](img_1.png)
---

## Autor
- Santiago Lafuente Hernandez
- 2º DAM

## Notas
- Este proyecto está diseñado para fines educativos y no utiliza herramientas como Maven o Gradle para la gestión de dependencias.
- Asegúrate de que el servicio de MariaDB esté activo antes de ejecutar la aplicación.
