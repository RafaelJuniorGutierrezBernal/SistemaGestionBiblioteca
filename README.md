# Sistema de Gestión de Biblioteca

Aplicación de consola en Java para administrar el catálogo de libros, los usuarios y los préstamos de una biblioteca.

> **Versión 2.0 — Reingeniería.** El sistema se reestructuró en capas (presentación, servicios, dominio y repositorios), se corrigieron defectos y se ampliaron las pruebas. Ver [Historial de la reingeniería](#-historial-de-la-reingeniería).

## 🚀 Funcionalidades

| Opción | Funcionalidad | Historia de usuario |
|---|---|---|
| 1 | Agregar un libro | HU-04 (validación) |
| 2 | Buscar un libro por ID | — |
| 3 | Registrar un usuario | HU-04 (validación) |
| 4 | Prestar un libro | — |
| 5 | Consultar préstamos por usuario | — |
| 6 | Devolver un libro | HU-01 |
| 7 | Listar catálogo ordenado por título | HU-02 |
| 8 | Buscar libros por título o autor | HU-03 |
| 9 | Ver reporte de la biblioteca | HU-05 |

Los IDs se generan de forma legible: `L-001` (libros), `U-001` (usuarios), `P-001` (préstamos).

## 🔧 Requisitos

- Java JDK 17 o superior
- Apache Maven 3.8 o superior

## ⚙️ Compilar, probar y ejecutar

```bash
git clone https://github.com/RafaelJuniorGutierrezBernal/SistemaGestionBiblioteca.git
cd SistemaGestionBiblioteca/sistemabiblioteca

mvn test                                   # ejecuta las 31 pruebas unitarias
mvn package                                # genera target/sistemabiblioteca-2.0.0.jar
java -jar target/sistemabiblioteca-2.0.0.jar
```

## 📦 Arquitectura

```
sistemabiblioteca/src/main/java/com/biblioteca/
├── Main.java                 # Punto de entrada: crea y conecta los objetos
├── ui/                       # Capa de presentación (consola)
│   ├── MenuPrincipal.java    # Ciclo del menú y manejo central de errores
│   ├── OpcionMenu.java       # Opciones del menú (número + texto)
│   ├── Consola.java          # Entrada/salida inyectable (permite probar el menú)
│   └── Vista*.java           # Pantallas de libros, usuarios, préstamos y reportes
├── service/                  # Capa de lógica de negocio (casos de uso)
│   ├── LibroService.java
│   ├── UsuarioService.java
│   ├── PrestamoService.java
│   ├── ReporteService.java
│   ├── Validaciones.java
│   └── GeneradorIds.java
├── model/                    # Dominio: entidades con sus propias reglas
│   ├── Libro.java, Usuario.java, Prestamo.java, ReporteBiblioteca.java
│   └── Identificable.java
├── repository/               # Acceso a datos
│   ├── Repositorio.java      # Interfaz genérica
│   ├── LibroRepository.java, UsuarioRepository.java, PrestamoRepository.java
│   └── impl/                 # Implementaciones en memoria
│       └── RepositorioEnMemoria.java (base común)
└── exceptions/               # Excepciones de negocio con base común
    └── BibliotecaException.java y subclases
```

Dependencias entre capas: `ui → service → repository → model`. Ninguna capa inferior conoce a una superior.

## 🛠️ Historial de la reingeniería

| Fase | Cambio |
|---|---|
| 1 | Limpieza del `pom.xml` (dependencias duplicadas, versión de Java unificada, UTF-8) y `.gitignore` |
| 2 | Reestructuración en capas: excepciones, modelo con comportamiento, repositorio genérico, servicios separados y menú desacoplado. Corrección de la opción 8 |
| 3 | Pruebas reorganizadas por clase y ampliadas de 21 a 31, incluidas pruebas del menú |
| 4 | Documentación actualizada |

El estado anterior a la reingeniería está marcado con la etiqueta `antes-reingenieria`.

## 🤝 Equipo

- Rafael Junior Gutierrez Bernal — [RafaelJuniorGutierrezBernal](https://github.com/RafaelJuniorGutierrezBernal)
- Alejandro Mora Alvarez
- Kevin Leonardo Maldonado Bustos

Proyecto académico — Corporación Universitaria Iberoamericana, Ingeniería de Software.
