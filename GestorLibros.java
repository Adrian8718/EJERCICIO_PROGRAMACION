/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package eje_9_libro;

/**
 *
 * @author Alumno
 */
public class GestorLibros {
    private Libro [] libros;
    private int numLibros;
    final int MAX_NUM_LIBROS = 50;


public GestorLibros(){
    this.libros = new Libro[MAX_NUM_LIBROS];
    this.numLibros = 0;
}

public int buscaPos(){
    if (numLibros < MAX_NUM_LIBROS) {
        return numLibros;
    } else{
        return -1;
    }
}

public void addLibro(Libro l){
    int pos = buscaPos();
    if (pos != -1) {
        libros[pos] = l;
        numLibros++;
        System.out.println(" Libro Añadido " + l.getTitulo());
    } else {
        System.out.println(" ERROR No se puede añadir el libro porque la coleccion esta llena");
    }
}

public Libro buscaLibro(String titulo){
    for (int i = 0; i < numLibros; i++) {
        if (libros[i].getTitulo().equalsIgnoreCase(titulo)) {
            return libros[i];
        }
    }
    return null;
}

public String generarCabecera(){
    return "\n" + Libro.muestraCabecera() + "\n";
}

public String listadoLibros(){
    if (numLibros == 0) {
        return "No hay libros en la coleccion";
    }
    StringBuilder sb = new StringBuilder(generarCabecera());
    for (int i = 0; i < numLibros; i++) {
        sb.append("\n").append(libros[i].toString());
    }
    return sb.toString();
}

public String listadoLibrosPrestados(){
    StringBuilder sb = new StringBuilder();
    boolean encontrado = false;
    
    for (int i = 0; i < numLibros; i++) {
        if (libros[i].isPrestado()) {
            if (!encontrado) {
                sb.append(generarCabecera());
                encontrado = true;
            }
            sb.append("\n").append(libros[i].toString());
        }
    }
    if (!encontrado) {
        return "No hay libros actualmente prestados";
    }
    return sb.toString();
}

public String listadoLibrosSinPrestar() {
        StringBuilder sb = new StringBuilder();
        boolean encontrado = false;

        for (int i = 0; i < numLibros; i++) {
            if (libros[i].isPrestable() && !libros[i].isPrestado()) {
                if (!encontrado){ 
                    sb.append(generarCabecera());
                    encontrado = true;
                }
                sb.append("\n").append(libros[i].toString());
            }
        }
        if (!encontrado) {
            return "No hay libros disponibles para el préstamo en este momento.";
        }
        return sb.toString();
    }



    
}
