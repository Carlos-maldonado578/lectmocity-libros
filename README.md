# LectMoCity Libros

Sistema de gestión bibliotecaria desarrollado en Java como trabajo académico de **Programación Orientada a Objetos** (IACC, Semana 8). El objetivo es demostrar la aplicación práctica de patrones de diseño creacionales, estructurales y de comportamiento en un dominio real.

---

## Requisitos previos

| Herramienta | Versión mínima |
|---|---|
| Java JDK | 17 |
| Apache Maven | 3.x |
| Conexión a internet | Solo la primera vez (descarga dependencias) |

---

## Cómo ejecutar

```bash
# Compilar y ejecutar en un solo paso
mvn clean compile exec:java -Dexec.mainClass="cl.lectmocity.Main"

# Solo compilar
mvn clean compile

# Solo ejecutar (requiere haber compilado antes)
mvn exec:java -Dexec.mainClass="cl.lectmocity.Main"
```

---

## Dependencias

| Librería | Versión | Propósito |
|---|---|---|
| Lombok | 1.18.30 | Reduce código repetitivo (`@Data`, `@Slf4j`, etc.) |
| H2 Database | 2.2.224 | Base de datos en memoria, sin servidor externo |
| SLF4J Simple | 2.0.9 | Logging por consola |

> La base de datos H2 se crea automáticamente al iniciar y se destruye al terminar. No requiere instalación ni configuración externa.

---

## Estructura del proyecto

```
lectmocity-libros/
├── pom.xml
└── src/main/java/cl/lectmocity/
    ├── Main.java
    ├── modelo/
    │   ├── Libro.java
    │   ├── Usuario.java
    │   └── Prestamo.java
    ├── datos/
    │   └── RepositorioPrestamos.java
    └── patrones/
        ├── creacional/
        │   ├── singleton/
        │   │   └── ConexionBaseDatos.java
        │   └── factory/
        │       ├── LibroFactory.java
        │       ├── LibroFisicoFactory.java
        │       └── LibroDigitalFactory.java
        ├── estructural/
        │   ├── adapter/
        │   │   ├── LibroCatalogo.java
        │   │   ├── LibroDigitalExterno.java
        │   │   └── AdaptadorLibroDigital.java
        │   ├── facade/
        │   │   └── BibliotecaFacade.java
        │   └── proxy/
        │       ├── GestionUsuarios.java
        │       ├── GestionUsuariosImpl.java
        │       └── ProxyGestionUsuarios.java
        └── comportamiento/
            ├── observer/
            │   ├── ObservadorInventario.java
            │   ├── InventarioLibros.java
            │   ├── ModuloDisponibilidad.java
            │   └── ListaEspera.java
            └── state/
                ├── EstadoLibro.java
                ├── EstadoDisponible.java
                ├── EstadoPrestado.java
                ├── EstadoEnEspera.java
                └── EstadoEnReparacion.java
```

---

## Patrones de diseño implementados

### Creacionales

#### Singleton — `ConexionBaseDatos`

Garantiza que existe **una única conexión** a la base de datos H2 durante toda la ejecución del programa.

```
Primera llamada → crea la instancia y conecta a H2
Llamadas siguientes → devuelve la misma instancia ya creada
```

**Demostración en Main:**
```
ConexionBaseDatos db1 = ConexionBaseDatos.getInstance();
ConexionBaseDatos db2 = ConexionBaseDatos.getInstance();
// db1 == db2 → true
```

---

#### Factory Method — `LibroFactory`

Permite crear distintos tipos de libro (físico o digital) sin que el código cliente conozca los detalles de construcción de cada uno.

```
LibroFactory factory = new LibroFisicoFactory("Estante A-3");
Libro libro = factory.crearLibro("Cien Años de Soledad", "García Márquez", "978-...");
```

| Factory | Tipo creado | Dato extra |
|---|---|---|
| `LibroFisicoFactory` | `FISICO` | Ubicación en estante |
| `LibroDigitalFactory` | `DIGITAL` | URL de descarga |

---

### Estructurales

#### Adapter — `AdaptadorLibroDigital`

Integra una clase legada de proveedor externo (`LibroDigitalExterno`) al catálogo del sistema, sin modificar ninguna de las dos clases.

```
Interfaz del sistema          Clase externa (incompatible)
LibroCatalogo                 LibroDigitalExterno
  getTitulo()      ←──────      getJsonTitle()
  getAutor()       ←──────      getJsonAuthor()
  getISBN()        ←──────      getJsonISBN()
```

El `AdaptadorLibroDigital` hace de puente: implementa `LibroCatalogo` y delega internamente a `LibroDigitalExterno`.

---

#### Facade — `BibliotecaFacade`

Oculta la complejidad del sistema detrás de cuatro operaciones simples. El `Main` nunca interactúa directamente con `InventarioLibros`, `RepositorioPrestamos` ni `GestionUsuarios`.

```
Main
 └── BibliotecaFacade
       ├── buscarLibro(isbn)
       ├── realizarPrestamo(isbn, idUsuario)  ──► InventarioLibros + RepositorioPrestamos
       ├── devolverLibro(isbn)                ──► InventarioLibros
       └── consultarDisponibilidad(isbn)
```

---

#### Proxy — `ProxyGestionUsuarios`

Intercepta las llamadas a `GestionUsuarios` y verifica el rol del usuario antes de ejecutar la operación. Solo el rol `ADMIN` puede actualizar datos.

```
[LECTOR] actualizarDatos() → IllegalAccessException ✗
[ADMIN]  actualizarDatos() → operación ejecutada     ✓
```

---

### De comportamiento

#### Observer — `InventarioLibros`

Cuando el estado de un libro cambia, `InventarioLibros` notifica automáticamente a todos los módulos suscritos.

```
InventarioLibros.cambiarEstadoLibro("978-TEST", "PRESTADO")
  │
  ├── ModuloDisponibilidad → "DISPONIBILIDAD: El libro 978-TEST ahora está PRESTADO"
  └── ListaEspera          → "LISTA DE ESPERA: Procesando cola para 978-TEST — estado: PRESTADO"
```

---

#### State — `Libro`

El comportamiento de un libro cambia según su estado actual. El objeto `Libro` delega cada acción al estado concreto, que decide si la transición es válida.

```
DISPONIBLE ──solicitar()──► PRESTADO ──devolver()──► DISPONIBLE
DISPONIBLE ──reparar()───► EN_REPARACION ──devolver()──► DISPONIBLE
PRESTADO   ──solicitar()──► EN_ESPERA
DISPONIBLE ──devolver()──► "El libro ya está disponible, no puede devolverse"
```

Diagrama de transiciones completo:

```
                  solicitar()
    ┌─────────────────────────────────────────┐
    │                                         ▼
DISPONIBLE ──solicitar()──► PRESTADO ──solicitar()──► EN_ESPERA
    ▲              ◄──devolver()──┘                ◄──devolver()──┘
    │
    └──reparar()──► EN_REPARACION ──devolver()──► DISPONIBLE
```

---

## Modelo de base de datos

```sql
CREATE TABLE LIBROS (
    isbn          VARCHAR(20) PRIMARY KEY,
    titulo        VARCHAR(200),
    autor         VARCHAR(100),
    tipo          VARCHAR(20),
    estado        VARCHAR(30)
);

CREATE TABLE PRESTAMOS (
    id             INT AUTO_INCREMENT PRIMARY KEY,
    isbn           VARCHAR(20),
    id_usuario     VARCHAR(50),
    fecha_prestamo DATE,
    fecha_devolucion DATE,
    estado         VARCHAR(20)
);
```

Las tablas se crean automáticamente al iniciar la aplicación gracias al Singleton `ConexionBaseDatos`.

---

## Salida esperada al ejecutar

```
=== PATRÓN SINGLETON ===
  ¿Misma instancia? true

=== PATRÓN FACTORY METHOD ===
  Libro físico creado: 'Cien Años de Soledad' → estante Estante A-3
  Libro digital creado: 'El Principito' → https://libros.lectmocity.cl/descargas

=== PATRÓN ADAPTER ===
  En catálogo: Rayuela / Cortázar [DIGITAL_EXTERNO]

=== PATRÓN STATE ===
  Estado inicial: DISPONIBLE
  Libro 'La Metamorfosis' prestado → PRESTADO
  Libro 'La Metamorfosis' devuelto → DISPONIBLE
  Libro 'La Metamorfosis' enviado a reparación → EN_REPARACION
  Libro 'La Metamorfosis' reparado → DISPONIBLE

=== PATRÓN OBSERVER ===
  Inventario: libro 978-TEST → PRESTADO
  DISPONIBILIDAD: El libro 978-TEST ahora está PRESTADO
  LISTA DE ESPERA: Procesando cola para 978-TEST — estado: PRESTADO

=== PATRÓN FACADE ===
  Disponibilidad de 'Sapiens': DISPONIBLE
  Libro 'Sapiens' prestado → PRESTADO
  Inventario: libro 978-0062316097 → PRESTADO
  Libro 'Sapiens' devuelto → DISPONIBLE
  Inventario: libro 978-0062316097 → DISPONIBLE

=== PATRÓN PROXY ===
  Usuario registrado: Ana Pérez [LECTOR]
  Error esperado (LECTOR): Acceso denegado: solo ADMIN puede actualizar datos. Rol actual: LECTOR
  Email actualizado para Ana Pérez: admin@lectmocity.cl
```

---

## Contexto académico

- **Asignatura:** Programación Orientada a Objetos
- **Institución:** IACC
- **Semana:** 8 — Patrones de diseño creacionales, estructurales y de comportamiento
