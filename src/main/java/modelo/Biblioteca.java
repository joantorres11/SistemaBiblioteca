/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
import java.util.ArrayList;
/**
 *
 * @author Danna
 */

public class Biblioteca {
    private ArrayList<Libro> libros;
    private ArrayList<Prestamo> prestamos;
    
    
    public Biblioteca() {
        libros = new ArrayList<Libro>();
        prestamos = new ArrayList<Prestamo>();
        agregarLibrosIniciales();
    }
    
    
    private void agregarLibrosIniciales() {
        libros.add(new Libro("001", "Cien Años de Soledad", "Gabriel Garcia Marquez", "Novela"));
        libros.add(new Libro("002", "Don Quijote", "Miguel de Cervantes", "Clasico"));
        libros.add(new Libro("003", "El Principito", "Antoine de Saint-Exupery", "Infantil"));
    }
    
    
    public ArrayList<Libro> getLibrosDisponibles() {
        ArrayList<Libro> disponibles = new ArrayList<Libro>();
        for (int i = 0; i < libros.size(); i++) {
            if (libros.get(i).isDisponible()) {
                disponibles.add(libros.get(i));
            }
        }
        return disponibles;
    }
    
    
    public ArrayList<Prestamo> getPrestamoActuales() {
        return prestamos;
    }
    
    
    public boolean prestarLibro(String codigo, String usuario) {
        for (int i = 0; i < libros.size(); i++) {
            Libro libro = libros.get(i);
            if (libro.getCodigo().equals(codigo)) {
                if (libro.isDisponible()) {
                    libro.setDisponible(false);
                    String fecha = java.time.LocalDate.now().toString();
                    Prestamo nuevoPrestamo = new Prestamo(libro, usuario, fecha);
                    prestamos.add(nuevoPrestamo);
                    return true;
                } else {
                    return false; 
                }
            }
        }
        return false; 
    }
    
    
    public boolean devolverLibro(String codigo) {
        for (int i = 0; i < prestamos.size(); i++) {
            Prestamo prestamo = prestamos.get(i);
            if (prestamo.getLibro().getCodigo().equals(codigo)) {
                prestamo.getLibro().setDisponible(true);
                prestamos.remove(i);
                return true;
            }
        }
        return false; 
    }
    
    
    public boolean agregarLibro(String codigo, String titulo, String autor, String categoria) {
        
        for (int i = 0; i < libros.size(); i++) {
            if (libros.get(i).getCodigo().equals(codigo)) {
                return false; 
            }
        }
        Libro nuevoLibro = new Libro(codigo, titulo, autor, categoria);
        libros.add(nuevoLibro);
        return true;
    }
    
    
    public boolean retirarLibro(String codigo) {
        for (int i = 0; i < libros.size(); i++) {
            Libro libro = libros.get(i);
            if (libro.getCodigo().equals(codigo)) {
                if (libro.isDisponible()) {
                    libros.remove(i);
                    return true;
                } else {
                    return false; 
                }
            }
        }
        return false; 
    }
}
