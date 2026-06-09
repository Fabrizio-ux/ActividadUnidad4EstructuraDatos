import java.util.*;

public class PlataformaVideojuegos {

    // =========================
    // PARTE 1: ARBOL DE CATEGORIAS
    // =========================

    static class NodoCategoria {
        String nombre;
        List<NodoCategoria> hijos;

        NodoCategoria(String nombre) {
            this.nombre = nombre;
            this.hijos = new ArrayList<>();
        }
    }

    static class ArbolCategorias {
        NodoCategoria raiz;

        ArbolCategorias(String nombreRaiz) {
            raiz = new NodoCategoria(nombreRaiz);
        }

        public void crearCategoria(String nombrePadre, String nuevaCategoria) {
            NodoCategoria padre = buscarCategoria(raiz, nombrePadre);
            if (padre != null) {
                padre.hijos.add(new NodoCategoria(nuevaCategoria));
                System.out.println("Categoria creada: " + nuevaCategoria + " dentro de " + nombrePadre);
            } else {
                System.out.println("No se encontro la categoria padre: " + nombrePadre);
            }
        }

        public NodoCategoria consultarCategoria(String nombre) {
            return buscarCategoria(raiz, nombre);
        }

        public boolean actualizarCategoria(String nombreActual, String nuevoNombre) {
            NodoCategoria categoria = buscarCategoria(raiz, nombreActual);
            if (categoria != null) {
                categoria.nombre = nuevoNombre;
                return true;
            }
            return false;
        }

        public boolean eliminarCategoria(String nombre) {
            if (raiz.nombre.equalsIgnoreCase(nombre)) {
                return false;
            }
            return eliminarCategoriaRecursivo(raiz, nombre);
        }

        private NodoCategoria buscarCategoria(NodoCategoria actual, String nombre) {
            if (actual == null) {
                return null;
            }

            if (actual.nombre.equalsIgnoreCase(nombre)) {
                return actual;
            }

            for (NodoCategoria hijo : actual.hijos) {
                NodoCategoria encontrado = buscarCategoria(hijo, nombre);
                if (encontrado != null) {
                    return encontrado;
                }
            }

            return null;
        }

        private boolean eliminarCategoriaRecursivo(NodoCategoria actual, String nombre) {
            Iterator<NodoCategoria> iterator = actual.hijos.iterator();

            while (iterator.hasNext()) {
                NodoCategoria hijo = iterator.next();

                if (hijo.nombre.equalsIgnoreCase(nombre)) {
                    iterator.remove();
                    return true;
                }

                if (eliminarCategoriaRecursivo(hijo, nombre)) {
                    return true;
                }
            }

            return false;
        }

        public void recorridoPreorden() {
            recorridoPreordenRecursivo(raiz);
            System.out.println();
        }

        private void recorridoPreordenRecursivo(NodoCategoria actual) {
            if (actual == null) {
                return;
            }

            System.out.print(actual.nombre + " ");

            for (NodoCategoria hijo : actual.hijos) {
                recorridoPreordenRecursivo(hijo);
            }
        }

        public void recorridoPorNiveles() {
            Queue<NodoCategoria> cola = new LinkedList<>();
            cola.add(raiz);

            while (!cola.isEmpty()) {
                NodoCategoria actual = cola.poll();
                System.out.print(actual.nombre + " ");

                for (NodoCategoria hijo : actual.hijos) {
                    cola.add(hijo);
                }
            }

            System.out.println();
        }
    }

    // =========================
    // PARTE 2: GRAFO DE JUGADORES
    // =========================

    static class GrafoJugadores {
        private Map<String, Set<String>> jugadores;

        GrafoJugadores() {
            jugadores = new LinkedHashMap<>();
        }

        public void crearJugador(String nombre) {
            jugadores.putIfAbsent(nombre, new LinkedHashSet<>());
            System.out.println("Jugador creado: " + nombre);
        }

        public boolean consultarJugador(String nombre) {
            return jugadores.containsKey(nombre);
        }

        public boolean actualizarJugador(String nombreActual, String nuevoNombre) {
            if (!jugadores.containsKey(nombreActual)) {
                return false;
            }

            Set<String> relaciones = jugadores.remove(nombreActual);
            jugadores.put(nuevoNombre, relaciones);

            for (Set<String> amigos : jugadores.values()) {
                if (amigos.remove(nombreActual)) {
                    amigos.add(nuevoNombre);
                }
            }

            return true;
        }

        public boolean eliminarJugador(String nombre) {
            if (!jugadores.containsKey(nombre)) {
                return false;
            }

            jugadores.remove(nombre);

            for (Set<String> amigos : jugadores.values()) {
                amigos.remove(nombre);
            }

            return true;
        }

        public void crearRelacion(String jugador1, String jugador2) {
            if (jugadores.containsKey(jugador1) && jugadores.containsKey(jugador2)) {
                jugadores.get(jugador1).add(jugador2);
                jugadores.get(jugador2).add(jugador1);
                System.out.println("Relacion creada entre " + jugador1 + " y " + jugador2);
            } else {
                System.out.println("No se pudo crear la relacion. Uno de los jugadores no existe.");
            }
        }

        public void eliminarRelacion(String jugador1, String jugador2) {
            if (jugadores.containsKey(jugador1) && jugadores.containsKey(jugador2)) {
                jugadores.get(jugador1).remove(jugador2);
                jugadores.get(jugador2).remove(jugador1);
                System.out.println("Relacion eliminada entre " + jugador1 + " y " + jugador2);
            }
        }

        public void recorridoBFS(String inicio) {
            if (!jugadores.containsKey(inicio)) {
                System.out.println("El jugador inicial no existe.");
                return;
            }

            Set<String> visitados = new LinkedHashSet<>();
            Queue<String> cola = new LinkedList<>();

            visitados.add(inicio);
            cola.add(inicio);

            while (!cola.isEmpty()) {
                String actual = cola.poll();
                System.out.print(actual + " ");

                for (String vecino : jugadores.get(actual)) {
                    if (!visitados.contains(vecino)) {
                        visitados.add(vecino);
                        cola.add(vecino);
                    }
                }
            }

            System.out.println();
        }

        public void recorridoDFS(String inicio) {
            Set<String> visitados = new LinkedHashSet<>();
            recorridoDFSRecursivo(inicio, visitados);
            System.out.println();
        }

        private void recorridoDFSRecursivo(String actual, Set<String> visitados) {
            if (!jugadores.containsKey(actual) || visitados.contains(actual)) {
                return;
            }

            visitados.add(actual);
            System.out.print(actual + " ");

            for (String vecino : jugadores.get(actual)) {
                recorridoDFSRecursivo(vecino, visitados);
            }
        }

        public void mostrarGrafo() {
            for (String jugador : jugadores.keySet()) {
                System.out.println(jugador + " -> " + jugadores.get(jugador));
            }
        }
    }

    // =========================
    // METODO PRINCIPAL
    // =========================

    public static void main(String[] args) {

        System.out.println("=======================================");
        System.out.println("PLATAFORMA DE VIDEOJUEGOS");
        System.out.println("Ejercicio 11 - Arboles y Grafos en Java");
        System.out.println("=======================================");

        // =========================
        // DEMOSTRACION CON ARBOL
        // =========================

        System.out.println("\n--- ARBOL DE CATEGORIAS DE VIDEOJUEGOS ---");

        ArbolCategorias arbol = new ArbolCategorias("Videojuegos");

        arbol.crearCategoria("Videojuegos", "Accion");
        arbol.crearCategoria("Videojuegos", "Deportes");
        arbol.crearCategoria("Videojuegos", "Estrategia");

        arbol.crearCategoria("Accion", "Shooter");
        arbol.crearCategoria("Accion", "Aventura");

        arbol.crearCategoria("Deportes", "Futbol");
        arbol.crearCategoria("Deportes", "Carreras");

        arbol.crearCategoria("Estrategia", "Tiempo Real");

        System.out.println("\nConsulta de categoria Accion:");
        if (arbol.consultarCategoria("Accion") != null) {
            System.out.println("Categoria encontrada: Accion");
        } else {
            System.out.println("Categoria no encontrada.");
        }

        System.out.println("\nActualizacion de categoria:");
        if (arbol.actualizarCategoria("Shooter", "Shooter Competitivo")) {
            System.out.println("Categoria actualizada: Shooter -> Shooter Competitivo");
        }

        System.out.println("\nEliminacion de categoria:");
        if (arbol.eliminarCategoria("Carreras")) {
            System.out.println("Categoria eliminada: Carreras");
        }

        System.out.println("\nRecorrido Preorden:");
        arbol.recorridoPreorden();

        System.out.println("\nRecorrido por niveles:");
        arbol.recorridoPorNiveles();

        // =========================
        // DEMOSTRACION CON GRAFO
        // =========================

        System.out.println("\n--- GRAFO DE JUGADORES ---");

        GrafoJugadores grafo = new GrafoJugadores();

        grafo.crearJugador("Ana");
        grafo.crearJugador("Carlos");
        grafo.crearJugador("Luis");
        grafo.crearJugador("Sofia");
        grafo.crearJugador("Pedro");
        grafo.crearJugador("Invitado");

        grafo.crearRelacion("Ana", "Carlos");
        grafo.crearRelacion("Ana", "Luis");
        grafo.crearRelacion("Carlos", "Sofia");
        grafo.crearRelacion("Luis", "Pedro");
        grafo.crearRelacion("Sofia", "Pedro");

        System.out.println("\nConsulta de jugador Ana:");
        if (grafo.consultarJugador("Ana")) {
            System.out.println("Jugador encontrado: Ana");
        } else {
            System.out.println("Jugador no encontrado.");
        }

        System.out.println("\nActualizacion de jugador:");
        if (grafo.actualizarJugador("Pedro", "PedroPro")) {
            System.out.println("Jugador actualizado: Pedro -> PedroPro");
        }

        System.out.println("\nEliminacion de jugador:");
        if (grafo.eliminarJugador("Invitado")) {
            System.out.println("Jugador eliminado: Invitado");
        }

        System.out.println("\nEliminacion de relacion:");
        grafo.eliminarRelacion("Ana", "Luis");

        System.out.println("\nRepresentacion del grafo:");
        grafo.mostrarGrafo();

        System.out.println("\nRecorrido BFS desde Ana:");
        grafo.recorridoBFS("Ana");

        System.out.println("\nRecorrido DFS desde Ana:");
        grafo.recorridoDFS("Ana");
    }
}