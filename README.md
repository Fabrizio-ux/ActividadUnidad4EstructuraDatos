@"
# Plataforma de Videojuegos - Arboles y Grafos en Java

Actividad Unidad 4 de la asignatura Estructuras de Datos.

## Descripcion

Este proyecto implementa una plataforma de videojuegos utilizando dos estructuras de datos principales:

- Arboles: para administrar categorias y subcategorias de videojuegos.
- Grafos: para administrar jugadores y relaciones entre ellos.

## Funcionalidades implementadas

### Arbol de categorias

- Crear categorias.
- Consultar categorias.
- Actualizar categorias.
- Eliminar categorias.
- Recorrido preorden.
- Recorrido por niveles.

### Grafo de jugadores

- Crear jugadores.
- Consultar jugadores.
- Actualizar jugadores.
- Eliminar jugadores.
- Crear relaciones entre jugadores.
- Eliminar relaciones.
- Recorrido BFS.
- Recorrido DFS.

## Archivo principal

PlataformaVideojuegos.java

## Ejecucion

Para compilar:

javac PlataformaVideojuegos.java

Para ejecutar:

java PlataformaVideojuegos

## Autor

Fabrizio Antonio D'Amato Osorio
"@ | Set-Content -Path README.md -Encoding utf8
## Estructuras utilizadas

El arbol se utiliza para representar categorias jerarquicas de videojuegos.
El grafo se utiliza para representar relaciones entre jugadores mediante listas de adyacencia.

## Recorridos implementados

En el arbol se implementaron los recorridos preorden y por niveles.
En el grafo se implementaron los recorridos BFS y DFS.
