# Biblioteca: taller de merges y conflictos

Eres la persona encargada de integrar el trabajo del equipo. Cada rama `sprint1/...` es la tarea terminada de un compañero. Tienes que unirlas todas en `main` sin perder ninguna funcionalidad.

## Requisitos

JDK 17 o superior, Maven, git y tu IDE.

## Preparación

Cada persona trabaja en un **repositorio privado propio**. No hagas fork.

**1. Crea el repositorio.** En GitHub, pulsa *New repository*, llámalo `biblioteca-tunombre`, elige **Private** y no marques README, `.gitignore` ni licencia.

**2. Copia en él todas las ramas** (cambia las dos direcciones):

```
git clone --bare https://github.com/josefmd-desarrollo/biblioteca-git-lab.git copia.git
cd copia.git
git push https://github.com/TU-USUARIO/biblioteca-tunombre.git main
git push --all https://github.com/TU-USUARIO/biblioteca-tunombre.git
cd ..
```

Borra la carpeta `copia.git`; ya no la necesitas.

**3. Clona tu repositorio privado** y entra en él:

```
git clone https://github.com/TU-USUARIO/biblioteca-tunombre.git
cd biblioteca-tunombre
git branch -r
```

Deben aparecer `origin/main` y las seis ramas `origin/sprint1/...`.

**4. Añade al profesor como colaborador:** en tu repositorio, *Settings > Collaborators > Add people*, y busca `josefmd-desarrollo`.

**5. Ejecuta las pruebas.** Deben salir todas en verde:

```
mvn test
```

## Reglas

- Integra las ramas **en el orden de la tabla**, una a una.
- Usa siempre `git merge --no-ff`.
- Después de **cada** merge, ejecuta las pruebas. No pases al siguiente hasta que todo esté en verde.
- **No se puede modificar** nada de `src/test/java/contrato`.
- Las pruebas de `src/test/java/funcionalidad` solo se cambian si dos funcionalidades se contradicen, y hay que justificarlo.
- Resolver un conflicto **no** es quedarse con un lado: las dos tareas deben seguir funcionando.
- Anota cada merge en `RESOLUCION.md`: qué falló, cómo lo resolviste y por qué.

## Sprint 1

| Nº | Rama | Tarea del compañero |
|----|------|---------------------|
| 1 | `sprint1/01-libro-autor` | Los libros guardan su autor |
| 2 | `sprint1/02-libro-anio` | Los libros guardan su año de publicación |
| 3 | `sprint1/03-datos-demo` | Catálogo de ejemplo |
| 4 | `sprint1/04-menu-buscar` | Menú: buscar por título |
| 5 | `sprint1/05-menu-disponibles` | Menú: cuántos libros hay disponibles |
| 6 | `sprint1/06-ejemplares` | Un libro puede tener varios ejemplares |

## Primer merge, paso a paso

```
git switch main
git log --oneline main..origin/sprint1/01-libro-autor    # qué trae la rama
git merge --no-ff origin/sprint1/01-libro-autor
mvn test
```

Este no debería dar problemas. A partir del segundo, git puede detenerse:

1. `git status` muestra los archivos en conflicto.
2. Ábrelos y busca las marcas. Entre `<<<<<<<` y `=======` está lo que ya tenías; entre `=======` y `>>>>>>>`, lo que llega.
3. Deja el código como debe quedar y borra las marcas.
4. Ejecuta `mvn test`.
5. `git add` de los archivos resueltos y `git commit`.

Si te pierdes, `git merge --abort` deja todo como antes del merge.

**Ojo:** que git no marque conflictos no significa que todo vaya bien. Si las pruebas fallan después de un merge limpio, corrígelo y haz un commit con el arreglo.

## Prueba de convivencia

Tras el merge 2, crea `src/test/java/funcionalidad/ConvivenciaTest.java` con una prueba que demuestre que un libro puede tener autor **y** año a la vez.

## Entrega

Al terminar el sprint:

```
git tag sprint1
git push origin main --tags
```
