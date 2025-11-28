/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package eje_9_libro;

/**
 *
 * @author Alumno
 */
public class Libro {
    private  String  titulo;
    private int vecesPrestado;
    private  String autor; //asumiremos que sólo hay uno
    private boolean prestable;  //indica si el ejemplar se puede prestar
    private boolean prestado;  //indica si el ejemplar está prestado

public Libro(String titulo, String autor, boolean prestable){
    this.titulo = titulo;
    this.autor = autor;
    this.prestable = prestable;
    this.vecesPrestado = 0;
    this.prestado = false;
}

public String getTitulo(){
    return titulo;
}

public int getVecesPrestado(){
    return vecesPrestado;
}

public String getAutor(){
    return autor;
}

public boolean isPrestable(){
    return prestable;
}

public boolean isPrestado(){
    return prestado;
}

public void setPrestable(boolean prestable){
    this.prestable = prestable;
}

public boolean prestar(){
    if (prestable && !prestado) {
        this.prestado = true;
        this.vecesPrestado++;
        return true;
    } else{
        return false;
    }
}

public void devolver(){
    this.prestado = false;
}

public String toString(){
    return String.format("%-35s %-25s %-15d %-15b %-15b",
                this.titulo,
                this.autor,
                this.vecesPrestado,
                this.prestable,
                this.prestado);
}

public static String muestraCabecera(){
    return String.format("%-35s %-25s %-15s %-15s %-15s",
                "Título",
                "Autor",
                "Veces Prestado",
                "Prestable",
                "Prestado");
    }
}

