/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package eje_9_libro;

import java.util.Random;
import java.util.Scanner;


/**
 *
 * @author Alumno
 */
public class main {
    private static final String[] TITULOS = {"La Sombra del Viento", "El Quijote", "1984", "Cien Años de Soledad",
                                             "Crimen y Castigo", "Orgullo y Prejuicio", "El Gran Gatsby", "Don Juan Tenorio",
                                             "Veinte Mil Leguas de Viaje Submarino", "Moby Dick", "El Señor de los Anillos"};
    private static final String[] AUTORES = {"Zafon", "Cervantes", "Orwell", "Garcia Márquez",
                                            "Dostoievski", "Austen", "Fitzgerald", "Zorrilla",
                                            "Verne", "Melville", "Tolkien"};

    /**
     * Crea y añade 10 libros aleatorios al gestor.
     * @param gestor El GestorLibros donde añadir los libros.
     */
    private static void inicializarLibros(GestorLibros gestor) {
        Random rnd = new Random();
        System.out.println(" Creando 10 libros iniciales ");
        for (int i = 0; i < 10; i++) {
            String titulo = TITULOS[rnd.nextInt(TITULOS.length)] + " " + (i + 1);
            String autor = AUTORES[rnd.nextInt(AUTORES.length)];
            boolean prestable = rnd.nextBoolean(); 

            Libro l = new Libro(titulo, autor, prestable);
            gestor.addLibro(l);
            
            
            if (rnd.nextBoolean() && l.isPrestable()) {
                l.prestar();
            }
        }
        System.out.println(" Inicializacion completada \n");
    }

    
    
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        GestorLibros gestor = new GestorLibros();
        int opcion;

        inicializarLibros(gestor);

        do {
            System.out.println("\n MENU GESTOR DE LIBROS ");
            System.out.println("1. Alta de libro");
            System.out.println("2. Listado de todos los libros");
            System.out.println("3. Listado de libros disponibles para el prestamo");
            System.out.println("4. Prestar libro");
            System.out.println("5. Fin.");
            System.out.print("Seleccione una opción: ");
            
            if (teclado.hasNextInt()) {
                opcion = teclado.nextInt();
                teclado.nextLine(); 
                
                switch (opcion) {
                    case 1:
                        altaLibro(gestor, teclado);
                        
                    case 2:
                        System.out.println(gestor.listadoLibros());
                        
                    case 3:
                        System.out.println(gestor.listadoLibrosSinPrestar());
                        
                    case 4:
                        prestarLibro(gestor, teclado);
                        
                    case 5:
                        System.out.println(" Gracias por usar el Gestor de Libros. ¡Hasta pronto!");
                        
                    default:
                        System.out.println(" Opción no válida. Inténtelo de nuevo.");
                }
            } else {
                System.out.println(" Entrada no válida. Por favor, ingrese un número.");
                teclado.nextLine();
                opcion = 0;
            }

        } while (opcion != 5);
        
    }
    
    private static void altaLibro(GestorLibros gestor, Scanner sc) {
        System.out.println("\n ALTA DE LIBRO ");
        System.out.print("Título: ");
        String titulo = sc.nextLine();
        
        System.out.print("Autor: ");
        String autor = sc.nextLine();
        
        System.out.print("¿Es prestable? (s/n): ");
        String prestableStr = sc.nextLine().toLowerCase();
        boolean prestable = prestableStr.startsWith("s");

        
        Libro nuevoLibro = new Libro(titulo, autor, prestable);
        gestor.addLibro(nuevoLibro);
    }
    
    private static void prestarLibro(GestorLibros gestor, Scanner teclado) {
        System.out.println("\n PRESTAR LIBRO ");
        System.out.print("Ingrese el título del libro a prestar: ");
        String titulo = teclado.nextLine();

        Libro l = gestor.buscaLibro(titulo);

        if (l == null) {
            System.out.println(" ERROR: El libro con título '" + titulo + "' no se encuentra en la colección.");
        } else {
            
            if (l.prestar()) {
                System.out.println(" El libro **'" + titulo + "'** ha sido prestado con éxito.");
                System.out.println("Veces prestado: " + l.getVecesPrestado());
            } else {
                String motivo = "";
                if (!l.isPrestable()) {
                    motivo = " (No es un ejemplar prestable)";
                } else if (l.isPrestado()) {
                    motivo = " (Ya se encuentra prestado)";
                }
                System.out.println(" ERROR: El libro **'" + titulo + "'** no se puede prestar." + motivo);
            }
        }
    }
}
