# galvis-post1-u7 — Gestión de Productos con Spring Boot

**Programación Web · Unidad 7: Spring Boot Básico · Post-Contenido 1**  
Universidad Francisco de Paula Santander · Ingeniería de Sistemas · 2026

---

## Descripción

Aplicación web CRUD de gestión de productos construida con **Spring Boot 3.2** y **Thymeleaf**.  
Aplica el patrón **MVC** (Model-View-Controller) y **Post/Redirect/Get (PRG)** para el procesamiento de formularios, con persistencia en memoria usando un `LinkedHashMap`.

---

## Funcionalidades implementadas

| Operación | Ruta | Método |
|-----------|------|--------|
| Listar productos | `/productos` | GET |
| Mostrar formulario nuevo | `/productos/nuevo` | GET |
| Mostrar formulario editar | `/productos/editar/{id}` | GET |
| Guardar / actualizar | `/productos/guardar` | POST → redirect |
| Eliminar producto | `/productos/eliminar/{id}` | GET → redirect |

- ✅ CRUD completo (Crear, Leer, Actualizar, Eliminar)
- ✅ Patrón PRG: evita el reenvío al presionar F5
- ✅ Mensaje de confirmación tras cada operación
- ✅ 3 productos precargados al iniciar
- ✅ Diálogo de confirmación antes de eliminar

---

## Prerrequisitos

| Herramienta | Versión |
|-------------|---------|
| Java JDK    | 17 o superior |
| Maven       | 3.8+ (o usar el wrapper `mvnw` incluido) |
| IDE         | IntelliJ IDEA (recomendado) |

---

## Estructura del proyecto

```
galvis-post1-u7/
├── src/
│   ├── main/
│   │   ├── java/com/universidad/productosweb/
│   │   │   ├── ProductosWebApplication.java   ← Punto de entrada
│   │   │   ├── model/
│   │   │   │   └── Producto.java              ← Entidad del dominio
│   │   │   ├── service/
│   │   │   │   └── ProductoService.java       ← Lógica + datos en memoria
│   │   │   └── controller/
│   │   │       └── ProductoController.java    ← Rutas MVC
│   │   └── resources/
│   │       ├── templates/productos/
│   │       │   ├── lista.html                 ← Vista: listado
│   │       │   └── formulario.html            ← Vista: crear/editar
│   │       ├── static/css/
│   │       │   └── estilos.css
│   │       └── application.properties
│   └── test/...
├── capturas/                                  ← Capturas de pantalla
├── pom.xml
└── README.md
```

---

## Instrucciones de ejecución

### 1. Clonar el repositorio
```bash
git clone https://github.com/TU_USUARIO/galvis-post1-u7.git
cd galvis-post1-u7
```

### 2. Ejecutar con Maven
```bash
mvn spring-boot:run
```
O usando el wrapper (no requiere Maven instalado):
```bash
./mvnw spring-boot:run        # Linux / macOS
mvnw.cmd spring-boot:run      # Windows
```

### 3. Abrir en el navegador
```
http://localhost:8080/productos
```

### 4. Abrir en IntelliJ IDEA
1. `File → Open` → seleccionar la carpeta `galvis-post1-u7`
2. IntelliJ descarga automáticamente las dependencias Maven
3. Ejecutar `ProductosWebApplication.java` con el botón ▶

---

## Capturas de pantalla

Las capturas se encuentran en la carpeta [`/capturas`](./capturas/).

---

## Tecnologías utilizadas

- Java 17
- Spring Boot 3.2.5
- Spring MVC
- Thymeleaf 3
- Maven 3
- Git / GitHub
