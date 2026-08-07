# Ejercicio 14 — Diagrama de secuencia: Consulta de información de un estudiante

## Diagrama en Mermaid

```mermaid
sequenceDiagram
    actor Usuario
    participant Sistema
    participant Controlador
    participant BaseDeDatos as Base de Datos

    Usuario->>Sistema: Solicita informacion del estudiante (carne)
    Sistema->>Controlador: consultarEstudiante(carne)
    Controlador->>BaseDeDatos: SELECT * FROM estudiante WHERE carne = ?
    BaseDeDatos-->>Controlador: datos del estudiante
    Controlador-->>Sistema: objeto Estudiante
    Sistema-->>Usuario: muestra informacion del estudiante
```

## Explicación

Un diagrama de secuencia muestra el **orden en el tiempo** (de arriba hacia
abajo) en que los objetos se mandan mensajes entre sí para cumplir una
tarea:

1. **Usuario → Sistema**: el usuario pide ver la información de un
   estudiante (por ejemplo, escribe el carné en una pantalla).
2. **Sistema → Controlador**: el Sistema (la interfaz/UI) delega el trabajo
   al Controlador, que es quien sabe cómo obtener los datos.
3. **Controlador → Base de Datos**: el Controlador hace la consulta real
   (un `SELECT`) a la Base de Datos.
4. **Base de Datos --> Controlador**: la flecha punteada indica una
   **respuesta**, no una nueva petición — la Base de Datos regresa los
   datos crudos.
5. **Controlador --> Sistema** y **Sistema --> Usuario**: la respuesta va
   subiendo de vuelta por la misma cadena hasta llegar al Usuario, que ve
   la información en pantalla.

Flechas sólidas (`->>`) = petición/llamada. Flechas punteadas (`-->>`) =
respuesta. Esa distinción es justo lo que se espera ver en un diagrama de
secuencia UML.

## Cómo pasarlo a mano o a draw.io

1. **A mano**: dibuja 4 rectángulos arriba (uno por cada participante:
   Usuario, Sistema, Controlador, Base de Datos) y de cada uno baja una
   línea punteada vertical (la "línea de vida"). Dibuja flechas
   horizontales entre esas líneas, de arriba hacia abajo, en el mismo
   orden de la lista de arriba. Usa flecha sólida para peticiones y flecha
   con punta abierta o línea punteada para respuestas.
2. **En draw.io (diagrams.net)**:
   - Busca en la barra de figuras la sección **UML** → dentro de ella
     **Sequence** (o busca "lifeline" en el buscador de figuras).
   - Arrastra 4 "lifelines" (líneas de vida) y renómbralas: Usuario,
     Sistema, Controlador, Base de Datos.
   - Conecta cada línea de vida con la siguiente usando flechas, y agrega
     el texto del mensaje (ej. "consultarEstudiante(carne)") como etiqueta
     de la flecha, siguiendo el orden de arriba hacia abajo.
   - También puedes pegar el bloque Mermaid de arriba en
     [mermaid.live](https://mermaid.live) para verlo generado
     automáticamente y usarlo de referencia visual mientras lo rehaces en
     draw.io o a mano.
