/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package modelo;

import java.util.ArrayList;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author USER
 */
public class BibliotecaIT {
    private Biblioteca biblioteca;
    private final String CODIGO_INICIAL = "001"; 
    private final String CODIGO_NUEVO = "999";
    
    
    @BeforeEach
    public void setUp() {
        
        biblioteca = new Biblioteca();
    }
    
    @Test
    void testPrestarYVerificarDisponibilidad() {
        String usuario = "Ana Prueba";
        
        
        boolean prestadoExito = biblioteca.prestarLibro(CODIGO_INICIAL, usuario);
        
        
        assertTrue(prestadoExito, "El préstamo de un libro disponible debe ser exitoso.");
        
        
        ArrayList<Libro> disponibles = biblioteca.getLibrosDisponibles();
        boolean sigueDisponible = false;
        for (Libro l : disponibles) {
            if (l.getCodigo().equals(CODIGO_INICIAL)) {
                sigueDisponible = true;
                break;
            }
        }
        assertFalse(sigueDisponible, "El libro prestado no debe aparecer como disponible.");
        
        
        ArrayList<Prestamo> prestamos = biblioteca.getPrestamoActuales();
        assertEquals(1, prestamos.size(), "Debe haber exactamente un préstamo activo.");
        assertEquals(usuario, prestamos.get(0).getNombreUsuario(), "El nombre del usuario debe ser correcto en el Prestamo.");
    }
    
    @Test
    void testDevolverLibro() {
        
        biblioteca.prestarLibro(CODIGO_INICIAL, "Test Devuelve");
        
        
        boolean devueltoExito = biblioteca.devolverLibro(CODIGO_INICIAL);
        
        
        assertTrue(devueltoExito, "La devolución del libro prestado debe ser exitosa.");
        
        
        ArrayList<Libro> disponibles = biblioteca.getLibrosDisponibles();
        boolean vuelveADisponible = false;
        for (Libro l : disponibles) {
            if (l.getCodigo().equals(CODIGO_INICIAL)) {
                vuelveADisponible = true;
                break;
            }
        }
        assertTrue(vuelveADisponible, "El libro devuelto debe volver a estar disponible.");
        
        
        assertEquals(0, biblioteca.getPrestamoActuales().size(), "No debe quedar ningún préstamo activo después de la devolución.");
    }
    
    @Test
    void testPrestarLibroNoDisponible() {
        
        biblioteca.prestarLibro(CODIGO_INICIAL, "Usuario Inicial");
        
        
        boolean prestadoFallido = biblioteca.prestarLibro(CODIGO_INICIAL, "Segundo Usuario");
        
        
        assertFalse(prestadoFallido, "No se debe permitir prestar un libro que ya está prestado.");
        assertEquals(1, biblioteca.getPrestamoActuales().size(), "Solo debe haber un registro de préstamo activo.");
    }

    @Test
    void testRetirarLibroPrestado() {
        
        biblioteca.prestarLibro(CODIGO_INICIAL, "Para Retirar");
        
        
        boolean retiradoFallido = biblioteca.retirarLibro(CODIGO_INICIAL);
        
        
        assertFalse(retiradoFallido, "No se debe poder retirar un libro que está prestado.");
        
        
        assertEquals(3, biblioteca.getLibrosDisponibles().size() + biblioteca.getPrestamoActuales().size(), "El libro prestado debe seguir en           el sistema.");
    }
    
    @Test
    void testAgregarYRetirarLibro() {
        
        boolean agregadoExito = biblioteca.agregarLibro(CODIGO_NUEVO, "Título Nuevo", "Autor Nuevo", "Ficción");
        assertTrue(agregadoExito, "Agregar un libro con código único debe ser exitoso.");
        
        
        ArrayList<Libro> disponibles = biblioteca.getLibrosDisponibles();
        assertTrue(disponibles.stream().anyMatch(l -> l.getCodigo().equals(CODIGO_NUEVO)), "El libro recién agregado debe aparecer como                 disponible.");
        
        
        boolean retiradoExito = biblioteca.retirarLibro(CODIGO_NUEVO);
        assertTrue(retiradoExito, "Retirar un libro disponible debe ser exitoso.");
        
        
        disponibles = biblioteca.getLibrosDisponibles();
        assertFalse(disponibles.stream().anyMatch(l -> l.getCodigo().equals(CODIGO_NUEVO)), "El libro retirado no debe aparecer como                    disponible.");
    }

}
