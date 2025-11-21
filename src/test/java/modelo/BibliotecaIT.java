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
    private final String CODIGO_INICIAL = "001"; // Libro existente
    private final String CODIGO_NUEVO = "999";
    
    // Configuración que se ejecuta ANTES de cada prueba
    @BeforeEach
    public void setUp() {
        // Inicializa un nuevo objeto Biblioteca para asegurar que cada prueba
        // comienza con un estado limpio (con los 3 libros iniciales).
        biblioteca = new Biblioteca();
    }
    
    @Test
    void testPrestarYVerificarDisponibilidad() {
        String usuario = "Ana Prueba";
        
        // 1. Ejecutar el préstamo (Integración: Biblioteca -> Libro -> Prestamo)
        boolean prestadoExito = biblioteca.prestarLibro(CODIGO_INICIAL, usuario);
        
        // 2. Verificar que el préstamo fue exitoso
        assertTrue(prestadoExito, "El préstamo de un libro disponible debe ser exitoso.");
        
        // 3. Verificar el estado del libro (POO: El objeto Libro debe tener disponible=false)
        ArrayList<Libro> disponibles = biblioteca.getLibrosDisponibles();
        boolean sigueDisponible = false;
        for (Libro l : disponibles) {
            if (l.getCodigo().equals(CODIGO_INICIAL)) {
                sigueDisponible = true;
                break;
            }
        }
        assertFalse(sigueDisponible, "El libro prestado no debe aparecer como disponible.");
        
        // 4. Verificar la creación del objeto Prestamo (Integración: El Prestamo debe existir)
        ArrayList<Prestamo> prestamos = biblioteca.getPrestamoActuales();
        assertEquals(1, prestamos.size(), "Debe haber exactamente un préstamo activo.");
        assertEquals(usuario, prestamos.get(0).getNombreUsuario(), "El nombre del usuario debe ser correcto en el Prestamo.");
    }
    
    @Test
    void testDevolverLibro() {
        // PRE-CONDICIÓN: Prestar el libro primero
        biblioteca.prestarLibro(CODIGO_INICIAL, "Test Devuelve");
        
        // 1. Ejecutar la devolución
        boolean devueltoExito = biblioteca.devolverLibro(CODIGO_INICIAL);
        
        // 2. Verificar que la devolución fue exitosa
        assertTrue(devueltoExito, "La devolución del libro prestado debe ser exitosa.");
        
        // 3. Verificar el estado del libro (POO: El objeto Libro debe volver a disponible=true)
        ArrayList<Libro> disponibles = biblioteca.getLibrosDisponibles();
        boolean vuelveADisponible = false;
        for (Libro l : disponibles) {
            if (l.getCodigo().equals(CODIGO_INICIAL)) {
                vuelveADisponible = true;
                break;
            }
        }
        assertTrue(vuelveADisponible, "El libro devuelto debe volver a estar disponible.");
        
        // 4. Verificar que el Prestamo fue eliminado
        assertEquals(0, biblioteca.getPrestamoActuales().size(), "No debe quedar ningún préstamo activo después de la devolución.");
    }
    
    @Test
    void testPrestarLibroNoDisponible() {
        // PRE-CONDICIÓN: Prestar el libro
        biblioteca.prestarLibro(CODIGO_INICIAL, "Usuario Inicial");
        
        // INTENTO: Intentar prestar el mismo libro otra vez
        boolean prestadoFallido = biblioteca.prestarLibro(CODIGO_INICIAL, "Segundo Usuario");
        
        // VERIFICACIÓN: Debe fallar
        assertFalse(prestadoFallido, "No se debe permitir prestar un libro que ya está prestado.");
        assertEquals(1, biblioteca.getPrestamoActuales().size(), "Solo debe haber un registro de préstamo activo.");
    }

    @Test
    void testRetirarLibroPrestado() {
        // PRE-CONDICIÓN: Prestar el libro
        biblioteca.prestarLibro(CODIGO_INICIAL, "Para Retirar");
        
        // INTENTO: Intentar retirar el libro (que está prestado)
        boolean retiradoFallido = biblioteca.retirarLibro(CODIGO_INICIAL);
        
        // VERIFICACIÓN: Debe fallar
        assertFalse(retiradoFallido, "No se debe poder retirar un libro que está prestado.");
        
        // El libro todavía debe existir en la lista total de libros (size inicial + 2, menos el retirado)
        // Ya que el setup agrega 3 libros, y no se retiró ninguno:
        assertEquals(3, biblioteca.getLibrosDisponibles().size() + biblioteca.getPrestamoActuales().size(), "El libro prestado debe seguir en           el sistema.");
    }
    
    @Test
    void testAgregarYRetirarLibro() {
        // 1. AGREGAR LIBRO
        boolean agregadoExito = biblioteca.agregarLibro(CODIGO_NUEVO, "Título Nuevo", "Autor Nuevo", "Ficción");
        assertTrue(agregadoExito, "Agregar un libro con código único debe ser exitoso.");
        
        // 2. Verificar que se puede obtener/mostrar el nuevo libro
        ArrayList<Libro> disponibles = biblioteca.getLibrosDisponibles();
        assertTrue(disponibles.stream().anyMatch(l -> l.getCodigo().equals(CODIGO_NUEVO)), "El libro recién agregado debe aparecer como                 disponible.");
        
        // 3. RETIRAR LIBRO
        boolean retiradoExito = biblioteca.retirarLibro(CODIGO_NUEVO);
        assertTrue(retiradoExito, "Retirar un libro disponible debe ser exitoso.");
        
        // 4. Verificar que el libro ya no está en la lista de disponibles
        disponibles = biblioteca.getLibrosDisponibles();
        assertFalse(disponibles.stream().anyMatch(l -> l.getCodigo().equals(CODIGO_NUEVO)), "El libro retirado no debe aparecer como                    disponible.");
    }

}
