import java.util.Scanner;
public class Main {
    public static void main(String[]args) {
        Scanner sc = new Scanner(System.in);
        ListaReproduccion playlist = new ListaReproduccion();

        int opcion;
        do {

            System.out.println("\n================================");
            System.out.println("GESTOR DE PLAYLIST");
            System.out.println("================================");
            System.out.println("1.Agregar cancion al inicio");
            System.out.println("2.Agregar cancion al final");
            System.out.println("3.Insertar en posicion espesifica");
            System.out.println("4.Mostrar la playlist");
            System.out.println("5.Buscar cancion");
            System.out.println("6.Eliminar por ID");
            System.out.println("7.Eliminar por titulo");
            System.out.println("8.Reproducir siguiente cancion");
            System.out.println("9.Mostrar duracion total");
            System.out.println("0.Salir");
            System.out.println("================================");
            System.out.println("Selecciona una opcion:");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                case 2:
                case 3:
                    System.out.print("ID:");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Titulo:");
                    String titulo = sc.nextLine();
                    System.out.print("Artista:");
                    String artista = sc.nextLine();
                    System.out.print("Duracion en segundos:");
                    int duracion = sc.nextInt();
                    sc.nextLine();
                    if (duracion <= 0) {
                        System.out.println("Duracion no valida.");
                        break;
                    }
                    Cancion nueva = new Cancion(id, titulo, artista, duracion);
                    if (opcion == 1) {
                        playlist.insertarInicio(nueva);
                    } else if (opcion == 2) {
                        playlist.insertarFinal(nueva);
                    } else {
                        System.out.print("Posicion:");
                        int posicion = sc.nextInt();
                        sc.nextLine();
                        playlist.insertarPosicion(nueva, posicion);
                    }
                    break;
                case 4:
                    playlist.mostrarLista();
                    break;
                case 5:
                    ;
                    System.out.print("Ingresar titulo o artista:");
                    String busqueda = sc.nextLine();
                    playlist.buscarCancion(busqueda);
                    int idEliminar = sc.nextInt();
                    sc.nextLine();
                    playlist.eliminarPorId(idEliminar);
                    break;
                case 7:
                    ;
                    System.out.print("Ingresa el titulo:");
                    String tituloEliminar = sc.nextLine();
                    playlist.eliminarPorTitulo(tituloEliminar);
                    break;
                case 8:
                    ;
                    playlist.siguienteCancion();
                    break;
                case 9:
                    ;
                    playlist.duracionTotal();
                    break;
                case 0:
                    ;
                    System.out.println("Gracias por utilizar el gestor.");
                    break;
                default:
                    ;
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 0);
            sc.close();
        }
    }