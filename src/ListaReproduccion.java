public class ListaReproduccion {

    private Nodo cabeza;
    private Nodo cola;
    private Nodo actual;
    private int tamanio;

    public ListaReproduccion() {
        cabeza = null;
        cola = null;
        actual = null;
        tamanio = 0;
    }
    // INSERTAR AL INICIO
    public void insertarInicio(Cancion cancion) {
        Nodo nuevo = new Nodo(cancion);

        if (cabeza == null) {
            cabeza = nuevo;
            cola = nuevo;
        } else {
            nuevo.siguiente = cabeza;
            cabeza = nuevo;
        }
        tamanio++;
        System.out.println("Cancion agregada al inicio.");
    }
    // INSERTAR AL FINAL
    public void insertarFinal(Cancion cancion) {
    Nodo nuevo = new Nodo(cancion);

        if (cabeza == null) {




            cabeza = nuevo;
            cola = nuevo;
        } else {


            cola.siguiente = nuevo;
            cola = nuevo;
        }

        tamanio++;
        System.out.println("Cancion agregada al final.");
    }



    //INSERTAR EN POSICION ESPESIFICA
    // LAS POSICIONES COMIENZAN DESDE 1
    public void insertarPosicion(Cancion cancion, int posicion) {

        if (posicion < 1 || posicion > tamanio + 1) {
            System.out.println("Posicion no valida.");
            return;
        }
        if (posicion == 1) {
            insertarInicio(cancion);
            return;
        }
        if (posicion == tamanio + 1) {
            insertarFinal(cancion);
            return;
        }
        Nodo nuevo = new Nodo(cancion);
        Nodo auxiliar = cabeza;

        for (int i = 1; i < posicion - 1; i++) {
            auxiliar = auxiliar.siguiente;
        }
        nuevo.siguiente = auxiliar.siguiente;
        auxiliar.siguiente = nuevo;

        tamanio++;
        System.out.println("Cancion insertada correctamente.");
    }
    // MOSTRAR TODAS LAS CANCIONES
    public void mostrarLista() {

        if (cabeza == null) {
            System.out.println("La play list esta vacia.");
            return;
        }
        Nodo auxiliar = cabeza;
        int posicion = 1;


        System.out.println("\n--- PLAY LIST MUSICAL ---");

        while (auxiliar != null) {
            System.out.println(posicion + ". " + auxiliar.cancion);
            auxiliar = auxiliar.siguiente;
            posicion++;
        }
    }

    // BUSCAR POR TITULO O ARTISTA
    public void buscarCancion(String dato) {
        Nodo auxiliar = cabeza;
        int posicion = 1;
        boolean encontrado = false;

        while (auxiliar != null) {
            Cancion c = auxiliar.cancion;

            if (c.getTitulo().equalsIgnoreCase(dato) || c.getArtista().equalsIgnoreCase(dato)) {

                System.out.println("Cancion encontrada:");
                System.out.println(c);
                System.out.println("Posicion: " + posicion);
                encontrado = true;
            }
            auxiliar = auxiliar.siguiente;
            posicion++;
        }
        if (!encontrado) {
            System.out.println("Cancion no encontrada.");
        }
    }
    // ELIMINAR POR ID
    public void eliminarPorId(int id) {

        if (cabeza == null) {
            System.out.println("La play list esta vacia.");
            return;
        }
        if (cabeza.cancion.getId() == id) {
            Nodo eliminado = cabeza;
            cabeza = cabeza.siguiente;

            if (actual == eliminado) {
                actual = null;
            }
            tamanio--;
            if (cabeza == null) {
                cola = null;
            }
            System.out.println("Cancion eliminada.");
            return;
        }
        Nodo auxiliar = cabeza;
        while (auxiliar.siguiente != null && auxiliar.siguiente.cancion.getId() != id) {
            auxiliar = auxiliar.siguiente;
        }
        if (auxiliar.siguiente == null) {
            System.out.println("ID no encontrado.");
            return;
        }
        Nodo eliminado = auxiliar.siguiente;
        auxiliar.siguiente = eliminado.siguiente;
        if (actual == eliminado) {
            actual = null;
        }
        if (eliminado == cola) {
            cola = auxiliar;
        }

        tamanio--;
        System.out.println("Cancion eliminada.");
    }
    // ELIMINAR POR TITULO
    public void eliminarPorTitulo(String titulo) {
        if (cabeza == null) {
            System.out.println("La playlist esta vacia.");
            return;
        }
        if (cabeza.cancion.getTitulo().equalsIgnoreCase(titulo)) {
            Nodo eliminado = cabeza;
            cabeza = cabeza.siguiente;

            if (actual == eliminado) {
                actual = null;
            }
            tamanio--;
            if (cabeza == null) {
                cola = null;
            }
            System.out.println("Cancion eliminada.");
            return;
        }
        Nodo auxiliar = cabeza;
        while (auxiliar.siguiente != null && auxiliar.siguiente.cancion.getTitulo().equalsIgnoreCase(titulo)) {
            auxiliar = auxiliar.siguiente;
        }
        if (auxiliar.siguiente == null) {
            System.out.println("Titulo no encontrado.");
            return;
        }
        Nodo eliminado = auxiliar.siguiente;
        auxiliar.siguiente = eliminado.siguiente;

        if (actual == eliminado) {
            actual = null;
        }
        if (eliminado == cola) {
            cola = auxiliar;
        }
        tamanio--;
        System.out.println("Cancion eliminada.");
    }

        // SIMULAR SIGUIENTE CANCION
        public void siguienteCancion() {

            if (cabeza == null) {
                System.out.println("No hay canciones para reproducir.");
                return;
            }

            if (actual == null) {
                actual = cabeza;
            } else {
                actual = actual.siguiente;
            }
            if (actual == null) {
                System.out.println("Fin de la playlist.");
                return;
            }
            System.out.println("\nReproduciendo:");
            System.out.println(actual.cancion);
        }
        // DURACION TOTAL DE LA PLAYLIST
        public void duracionTotal() {

            Nodo auxiliar = cabeza;
            int total = 0;

            while (auxiliar != null) {
                total += auxiliar.cancion.getDuracionSegundos();
                auxiliar = auxiliar.siguiente;
            }
            int minutos = total / 60;
            int segundos = total % 60;

            System.out.println("Duracion total: " + minutos + " minutos y " + segundos + " segundos.");
        }
    }


