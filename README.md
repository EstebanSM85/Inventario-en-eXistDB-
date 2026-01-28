# 📦 Sistema de Gestión de Inventario con eXist-db

Sistema de gestión de inventario desarrollado en **Java** utilizando **eXist-db** como base de datos XML nativa y **XML-RPC** para la comunicación cliente-servidor.

## 🚀 Características

- ✅ **Gestión de Colecciones**: Crear, eliminar y listar colecciones en eXist-db
- ✅ **CRUD de Productos**: Añadir, eliminar, listar y visualizar productos
- ✅ **Validación XML**: Validación de documentos antes de almacenarlos
- ✅ **Consultas XQuery**: Recuperación eficiente de documentos mediante XQuery
- ✅ **Interfaz de Usuario**: Menú interactivo por consola
- ✅ **Productos de Ejemplo**: Carga rápida de datos de prueba

## 🛠️ Tecnologías Utilizadas

- **Java 23**: Lenguaje de programación principal
- **Maven**: Gestión de dependencias y construcción del proyecto
- **eXist-db 6.4.0**: Base de datos XML nativa
- **Apache XML-RPC 3.1.3**: Comunicación con eXist-db
- **Eclipse IDE 2026-03**: Entorno de desarrollo

## 📋 Requisitos Previos

Antes de ejecutar el proyecto, asegúrate de tener instalado:

1. **JDK 23** o superior
2. **Maven 3.6+**
3. **eXist-db 6.4.0** (corriendo en `http://localhost:8080`)
4. **Eclipse IDE** (opcional, puede usarse cualquier IDE compatible con Maven)

### Configuración de eXist-db

1. Descargar e instalar eXist-db desde [https://exist-db.org](https://exist-db.org)
2. Iniciar eXist-db
3. Acceder a la interfaz web en `http://localhost:8080/exist`
4. Credenciales por defecto:
   - **Usuario**: `admin`
   - **Contraseña**: `admin`

## 📥 Instalación

### 1. Clonar el repositorio

```bash
git clone https://github.com/tu-usuario/inventario-existdb.git
cd inventario-existdb
```

### 2. Compilar el proyecto

```bash
mvn clean install
```

### 3. Importar en Eclipse (opcional)

1. File → Import → Maven → Existing Maven Projects
2. Seleccionar la carpeta del proyecto
3. Click en "Finish"

## ▶️ Ejecución

### Desde Eclipse

1. Abrir el proyecto en Eclipse
2. Click derecho en `Main.java` → Run As → Java Application

### Desde línea de comandos

```bash
mvn exec:java -Dexec.mainClass="com.inventario.main.Main"
```

## 📖 Uso del Sistema

Al ejecutar la aplicación, se mostrará un menú interactivo:

```
========================================
           MENÚ PRINCIPAL
========================================
1. Crear colección
2. Eliminar colección
3. Listar colecciones
4. Añadir producto
5. Eliminar producto
6. Listar productos
7. Ver producto
8. Añadir productos de ejemplo
0. Salir
========================================
```

### Ejemplos de uso

#### Añadir productos de ejemplo
```
Opción: 8
✓ 5 productos de ejemplo añadidos correctamente
```

#### Listar productos
```
Opción: 6

--- PRODUCTOS EN INVENTARIO ---
ID         NOMBRE                              PROVEEDOR              UNIDADES       PRECIO
──────────────────────────────────────────────────────────────────────────────────────────
P001       Laptop Dell XPS 15                  Dell Inc                     25      1299,99€
P002       Mouse Logitech MX Master            Logitech                    150        99,99€
P003       Teclado Mecánico Corsair K70        Corsair                      80       159,99€
```

#### Añadir producto manualmente
```
Opción: 4

--- AÑADIR PRODUCTO ---
ID del producto: P006
Nombre: Auriculares Sony WH-1000XM5
Proveedor: Sony
Unidades: 120
Precio: 349.99

✓ Producto añadido exitosamente
```

## 🏗️ Estructura del Proyecto

```
inventario-existdb/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/inventario/
│   │   │       ├── model/
│   │   │       │   └── Producto.java          # Modelo de datos del producto
│   │   │       ├── db/
│   │   │       │   ├── ConexionExistDB.java   # Gestión de conexión y operaciones
│   │   │       │   └── ValidadorXML.java      # Validación de documentos XML
│   │   │       └── main/
│   │   │           └── Main.java              # Clase principal con menú
│   │   └── resources/
│   │       └── schemas/
│   │           └── producto.xsd               # Esquema de validación XML
│   │
├── pom.xml                                    # Configuración Maven
└── README.md                                  # Este archivo
```

## 📦 Estructura de Datos XML

Los productos se almacenan en formato XML con la siguiente estructura:

```xml
<producto>
  <id>P001</id>
  <nombre>Laptop Dell XPS 15</nombre>
  <proveedor>Dell Inc</proveedor>
  <unidades>25</unidades>
  <precio>1299.99</precio>
</producto>
```

### Campos del Producto

| Campo | Tipo | Descripción |
|-------|------|-------------|
| `id` | String | Identificador único del producto |
| `nombre` | String | Nombre descriptivo del producto |
| `proveedor` | String | Nombre del proveedor |
| `unidades` | Integer | Cantidad en stock (debe ser positivo) |
| `precio` | Decimal | Precio unitario del producto |

## 🔧 Configuración

### Cambiar la URL de eXist-db

Editar `Main.java` línea 20:

```java
String url = "http://localhost:8080/exist/xmlrpc";
```

### Cambiar credenciales

Editar `Main.java` líneas 21-22:

```java
String usuario = "admin";
String password = "admin";
```

### Cambiar colección base

Editar `Main.java` línea 17:

```java
private static final String COLECCION_BASE = "/db/inventario";
```

## 🧪 Pruebas

### Probar la conexión con eXist-db

```bash
curl http://localhost:8080/exist/
```

Debe devolver la página de inicio de eXist-db.

### Verificar documentos almacenados

1. Acceder a `http://localhost:8080/exist`
2. Ir a "Browse Collections"
3. Navegar a `/db/inventario`
4. Verificar los documentos XML almacenados

## 📚 Dependencias

El proyecto utiliza las siguientes dependencias (gestionadas por Maven):

```xml
<!-- Apache XML-RPC -->
<dependency>
    <groupId>org.apache.xmlrpc</groupId>
    <artifactId>xmlrpc-client</artifactId>
    <version>3.1.3</version>
</dependency>

<!-- JDOM para manipulación XML -->
<dependency>
    <groupId>org.jdom</groupId>
    <artifactId>jdom2</artifactId>
    <version>2.0.6.1</version>
</dependency>
```

## 🐛 Solución de Problemas

### Error de conexión con eXist-db

**Problema**: `Connection refused` o `No se pudo conectar`

**Solución**:
1. Verificar que eXist-db está corriendo: `http://localhost:8080/exist`
2. Comprobar el puerto en la configuración
3. Verificar credenciales de usuario/contraseña

### Error de validación XML

**Problema**: `El XML del producto no es válido`

**Solución**:
- Verificar que todos los campos requeridos están presentes
- Asegurar que `unidades` es un número entero positivo
- Verificar que `precio` es un número decimal válido

### Error al listar documentos

**Problema**: `Error al listar documentos`

**Solución**:
- Verificar que la colección `/db/inventario` existe
- Comprobar permisos de lectura en eXist-db

## 🤝 Contribuciones

Las contribuciones son bienvenidas. Por favor:

1. Fork el proyecto
2. Crea una rama para tu feature (`git checkout -b feature/nueva-funcionalidad`)
3. Commit tus cambios (`git commit -m 'Añadir nueva funcionalidad'`)
4. Push a la rama (`git push origin feature/nueva-funcionalidad`)
5. Abre un Pull Request

## 📄 Licencia

Este proyecto es de código abierto y está disponible bajo la [Licencia MIT](LICENSE).

## ✨ Características Técnicas Destacadas

- **Patrón de diseño**: Separación clara entre modelo, lógica de negocio y presentación
- **Manejo robusto de errores**: Try-catch en todas las operaciones críticas
- **Conexión persistente**: Reutilización de la conexión XML-RPC
- **Validación de datos**: Verificación antes de almacenar en la base de datos
- **Consultas optimizadas**: Uso de XQuery para recuperación eficiente de documentos
- **Interfaz amigable**: Menú intuitivo con feedback claro al usuario

## 👨‍💻 Autor

**Esteban** - Proyecto de Sistema de Gestión de Inventario

## 📞 Soporte

Para reportar bugs o solicitar nuevas características, por favor abre un issue en GitHub.

---

⭐ Si este proyecto te ha sido útil, considera darle una estrella en GitHub
