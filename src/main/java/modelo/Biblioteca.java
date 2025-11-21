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
    
    // Constructor
    public Biblioteca() {
        libros = new ArrayList<Libro>();
        prestamos = new ArrayList<Prestamo>();
        agregarLibrosIniciales();
    }
    
    // Metodo para agregar algunos libros al inicio
    private void agregarLibrosIniciales() {
        libros.add(new Libro("001", "Cien Años de Soledad", "Gabriel Garcia Marquez", "Novela"));
        libros.add(new Libro("002", "Don Quijote", "Miguel de Cervantes", "Clasico"));
        libros.add(new Libro("003", "El Principito", "Antoine de Saint-Exupery", "Infantil"));
    }
    
    // Metodo para mostrar libros disponibles
    public ArrayList<Libro> getLibrosDisponibles() {
        ArrayList<Libro> disponibles = new ArrayList<Libro>();
        for (int i = 0; i < libros.size(); i++) {
            if (libros.get(i).isDisponible()) {
                disponibles.add(libros.get(i));
            }
        }
        return disponibles;
    }
    
    // Metodo para ver todos los prestamos
    public ArrayList<Prestamo> getPrestamoActuales() {
        return prestamos;
    }
    
    // Metodo para prestar un libro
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
                    return false; // Libro no disponible
                }
            }
        }
        return false; // Libro no encontrado
    }
    
    // Metodo para devolver un libro
    public boolean devolverLibro(String codigo) {
        for (int i = 0; i < prestamos.size(); i++) {
            Prestamo prestamo = prestamos.get(i);
            if (prestamo.getLibro().getCodigo().equals(codigo)) {
                prestamo.getLibro().setDisponible(true);
                prestamos.remove(i);
                return true;
            }
        }
        return false; // No se encontro el prestamo
    }
    
    // Metodo para agregar un nuevo libro
    public boolean agregarLibro(String codigo, String titulo, String autor, String categoria) {
        // Verificar que no exista el codigo
        for (int i = 0; i < libros.size(); i++) {
            if (libros.get(i).getCodigo().equals(codigo)) {
                return false; // Ya existe
            }
        }
        Libro nuevoLibro = new Libro(codigo, titulo, autor, categoria);
        libros.add(nuevoLibro);
        return true;
    }
    
    // Metodo para retirar un libro del sistema
    public boolean retirarLibro(String codigo) {
        for (int i = 0; i < libros.size(); i++) {
            Libro libro = libros.get(i);
            if (libro.getCodigo().equals(codigo)) {
                if (libro.isDisponible()) {
                    libros.remove(i);
                    return true;
                } else {
                    return false; // Esta prestado, no se puede retirar
                }
            }
        }
        return false; // No se encontro
    }
}
