# Ejercicio 13 — Diagrama de clases: Sistema de Estudiantes

## Diagrama en Mermaid

```mermaid
classDiagram
    class Persona {
        -String nombre
        -String dpi
        +getNombre() String
        +getDpi() String
        +mostrarInformacion() void
    }

    class Estudiante {
        -String carne
        -double promedio
        +getCarne() String
        +getPromedio() double
        +inscribirCurso(Curso) void
    }

    class Curso {
        -String codigo
        -String nombreCurso
        -int creditos
        +getCodigo() String
        +getNombreCurso() String
    }

    Persona <|-- Estudiante : herencia
    Estudiante "1" --> "0..*" Curso : se inscribe en
```

## Explicación de cada relación

- **`Persona <|-- Estudiante`** (flecha con triángulo hueco): es **herencia**.
  `Estudiante` extiende de `Persona`, así que hereda `nombre`, `dpi` y
  `mostrarInformacion()`. En Java sería `class Estudiante extends Persona`.
- **`Estudiante --> Curso`** (flecha simple con multiplicidad `1` a `0..*`):
  es una **asociación**. Un estudiante puede estar inscrito en 0 o muchos
  cursos, pero la relación no implica herencia — en Java normalmente se
  vería como un atributo `List<Curso> cursos` dentro de `Estudiante`.
- Los atributos con `-` son privados (encapsulamiento); los métodos con `+`
  son públicos.

## Cómo pasarlo a mano o a draw.io

1. **A mano**: dibuja 3 rectángulos divididos en 3 secciones (nombre de la
   clase / atributos / métodos), tal como está arriba. Une `Persona` con
   `Estudiante` con una línea que termine en un **triángulo vacío** apuntando
   a `Persona` (así se representa herencia en UML). Une `Estudiante` con
   `Curso` con una **línea simple** (flecha abierta opcional) y escribe
   `1` cerca de Estudiante y `0..*` cerca de Curso.
2. **En draw.io (diagrams.net)**:
   - Abre draw.io → busca en la barra de figuras la sección **UML** →
     arrastra 3 figuras de "Class".
   - Llena cada una con los atributos/métodos de arriba.
   - Para la herencia: usa la flecha **"Generalization"** (línea con
     triángulo vacío) desde `Estudiante` hacia `Persona`.
   - Para la asociación: usa la flecha **"Association"** (línea simple) entre
     `Estudiante` y `Curso`, y agrega las etiquetas de multiplicidad
     (`1`, `0..*`) haciendo doble clic cerca de cada extremo de la línea.
   - También puedes pegar el bloque de código Mermaid de arriba en
     [mermaid.live](https://mermaid.live) para verlo dibujado al instante y
     exportarlo como imagen si tu profesor acepta ese formato.
