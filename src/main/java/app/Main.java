package app;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1) Añadir libro");
            System.out.println("2) Reservar libro");
            System.out.println("3) Devolver libro");
            System.out.println("4) Buscar por título");
            System.out.println("5) Ver cuántos libros hay disponibles");
            System.out.println("6) Ver el historial de devoluciones de un usuario");
            System.out.println("0) Salir");

            switch (sc.nextLine().trim()) {
                case "1":
                    String isbn = pedir(sc, "ISBN");
                    String titulo = pedir(sc, "Título");
                    String autor = pedir(sc, "Autor");
                    int anio = Integer.parseInt(pedir(sc, "Año de publicación"));
                    biblioteca.agregarLibro(isbn, titulo, autor, anio);
                    break;
                case "2":
                    String nombre = pedir(sc, "Usuario");
                    System.out.println(biblioteca.reservar(nombre, pedir(sc, "ISBN"))
                            ? "Reserva realizada" : "No se ha podido reservar");
                    break;
                case "3":
                    System.out.println(biblioteca.devolver(pedir(sc, "ISBN"))
                            ? "Libro devuelto" : "Ese libro no estaba reservado");
                    break;
                case "4":
                    biblioteca.buscarPorTitulo(pedir(sc, "Texto")).forEach(System.out::println);
                    break;
                case "5":
                    System.out.println("Disponibles: " + biblioteca.contarDisponibles());
                    break;
                case "6":
                    biblioteca.historialDe(pedir(sc, "Usuario")).forEach(System.out::println);
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Opción no válida");
            }
        }
    }

    private static String pedir(Scanner sc, String campo) {
        System.out.print(campo + ": ");
        return sc.nextLine().trim();
    }
}
