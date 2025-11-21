/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Danna
 */
public class Prestamo {
    private Libro libro;
    private String nombreUsuario;
    private String fecha;
    
    // Constructor
    public Prestamo(Libro libro, String nombreUsuario, String fecha) {
        this.libro = libro;
        this.nombreUsuario = nombreUsuario;
        this.fecha = fecha;
    }
    
    // Getters
    public Libro getLibro() { 
        return libro; 
    }
    
    public String getNombreUsuario() { 
        return nombreUsuario; 
    }
    
    public String getFecha() { 
        return fecha; 
    }
    
    public String toString() {
        return libro.getTitulo() + " - Prestado a: " + nombreUsuario + " - Fecha: " + fecha;
    }
}