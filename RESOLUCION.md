# Resolución del taller de Git

## Merge: sprint1/01-libro-autor

- **Qué aportaba:** Añadir el autor a los libros de la biblioteca.
- **Qué conflicto o error apareció:** No hubo conflictos.
- **Cómo lo resolví y por qué:** Git integró los cambios automáticamente. No tuve que modificar ningún archivo.
- **Pruebas ejecutadas y resultado:** Ejecuté `mvn test` y las 8 pruebas pasaron correctamente.

## Merge: sprint1/02-libro-anio

- **Qué aportaba:** Añadir el año de publicación de los libros.
- **Qué conflicto o error apareció:** Aparecieron conflictos en `Biblioteca.java`, `Main.java` y `Libro.java`.
- **Cómo lo resolví y por qué:** Revisé los cambios de las dos ramas y los junté para mantener tanto el autor como el año de publicación. También adapté los métodos para poder añadir un libro con los dos datos a la vez. Además, creé `ConvivenciaTest.java` para comprobar que funcionaban juntos.
- **Pruebas ejecutadas y resultado:** Ejecuté `mvn test` y las 10 pruebas pasaron correctamente.

## Merge: sprint1/03-datos-demo

- **Qué aportaba:** Añadir datos de demostración para la biblioteca.
- **Qué conflicto o error apareció:** El merge se realizó sin conflictos, pero las pruebas fallaron porque faltaba un constructor de `Libro` que recibiera solamente el ISBN y el título.
- **Cómo lo resolví y por qué:** Añadí ese constructor y establecí valores por defecto para el autor y el año. Así los datos de demostración podían utilizarse sin perder las funcionalidades anteriores.
- **Pruebas ejecutadas y resultado:** Volví a ejecutar `mvn test` y las 11 pruebas pasaron correctamente.

## Merge: sprint1/04-menu-buscar

- **Qué aportaba:** Añadir una opción para buscar libros por su título.
- **Qué conflicto o error apareció:** Hubo un conflicto en `Biblioteca.java`. El archivo `Main.java` se fusionó automáticamente.
- **Cómo lo resolví y por qué:** Conservé los métodos que ya tenía la biblioteca y añadí `buscarPorTitulo`, que permite encontrar libros escribiendo parte de su título.
- **Pruebas ejecutadas y resultado:** Ejecuté `mvn test` y las 12 pruebas pasaron correctamente.

## Merge: sprint1/05-menu-disponibles

- **Qué aportaba:** Consultar cuántos libros hay disponibles.
- **Qué conflicto o error apareció:** Hubo conflictos en `Biblioteca.java` y `Main.java`, porque las dos ramas habían modificado esos archivos.
- **Cómo lo resolví y por qué:** Mantuve la búsqueda por título y añadí la consulta de libros disponibles. Para poder utilizar las dos opciones, dejé la búsqueda en la opción 4 del menú y añadí la consulta de disponibilidad en la opción 5.
- **Pruebas ejecutadas y resultado:** Ejecuté `mvn test` y las 13 pruebas pasaron correctamente.

## Merge: sprint1/06-ejemplares

- **Qué aportaba:** Permitir que un libro tuviera varios ejemplares.
- **Qué conflicto o error apareció:** Hubo un conflicto en `Libro.java`. Una versión utilizaba una variable para indicar si el libro estaba disponible y la otra utilizaba un contador de ejemplares libres.
- **Cómo lo resolví y por qué:** Conservé los datos del autor y del año y utilicé el contador `ejemplaresLibres` para controlar cuántos ejemplares quedan disponibles. También mantuve el método `isDisponible()` para comprobar si queda alguno libre.
- **Pruebas ejecutadas y resultado:** Ejecuté `mvn test` y las 14 pruebas pasaron correctamente.

## Preguntas

### 1. ¿Para qué sirve el control de versiones cuando se trabaja en equipo? ¿Qué ocurre si dos personas modifican el mismo archivo?

El control de versiones sirve para guardar los cambios que se hacen en un proyecto y poder trabajar varias personas sin perder el trabajo de los demás.

Si dos personas modifican la misma parte de un archivo, Git puede detectar un conflicto y pide que se revisen los cambios para decidir cómo combinarlos. En esta práctica ocurrió, por ejemplo, con `Libro.java`, al juntar la información del autor y del año con la gestión de varios ejemplares.

### 2. ¿Cómo puedo saber qué ha cambiado, quién lo ha cambiado y cuándo? ¿Cómo puedo deshacer un commit?

Con `git log` puedo consultar el historial de cambios y ver los commits realizados. Con `git show` puedo ver qué modificaciones contiene un commit y con `git blame` puedo consultar quién modificó cada línea.

Si quiero deshacer un commit que ya he compartido, puedo utilizar `git revert`. Este comando crea otro commit que revierte los cambios sin borrar el historial anterior.

### 3. ¿Por qué es importante integrar los cambios frecuentemente y ejecutar pruebas automáticas?

Es importante integrar los cambios poco a poco porque así es más fácil encontrar los problemas y resolver los conflictos antes de que se acumulen muchos cambios.

Las pruebas automáticas sirven para comprobar que las nuevas funcionalidades funcionan y que las anteriores siguen funcionando. En esta práctica, al integrar los datos de demostración, el merge no dio conflictos, pero las pruebas detectaron que faltaba un constructor en `Libro.java`. Gracias a ejecutar `mvn test` pude encontrar el problema y solucionarlo antes de continuar.