/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.uao.sistemabiblioteca;

/**
 *
 * @author Danna
 */
import modelo.Libro;
import modelo.Prestamo;
import modelo.Biblioteca;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class SistemaBiblioteca extends JFrame implements ActionListener {
    
    private Biblioteca biblioteca;
    private JTextArea areaTexto;
    private JButton btnMostrar, btnPrestar, btnDevolver, btnPrestados, btnAgregar, btnRetirar, btnLimpiar;
    
    public SistemaBiblioteca() {
        biblioteca = new Biblioteca();
        
        setTitle("Sistema de Biblioteca");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new GridLayout(7, 1, 5, 5));
        
        btnMostrar = new JButton("Mostrar Libros Disponibles");
        btnPrestar = new JButton("Prestar Libro");
        btnDevolver = new JButton("Devolver Libro");
        btnPrestados = new JButton("Ver Libros Prestados");
        btnAgregar = new JButton("Agregar Libro");
        btnRetirar = new JButton("Retirar Libro");
        btnLimpiar = new JButton("Limpiar Pantalla");
        
        btnMostrar.addActionListener(this);
        btnPrestar.addActionListener(this);
        btnDevolver.addActionListener(this);
        btnPrestados.addActionListener(this);
        btnAgregar.addActionListener(this);
        btnRetirar.addActionListener(this);
        btnLimpiar.addActionListener(this);
        
        panelBotones.add(btnMostrar);
        panelBotones.add(btnPrestar);
        panelBotones.add(btnDevolver);
        panelBotones.add(btnPrestados);
        panelBotones.add(btnAgregar);
        panelBotones.add(btnRetirar);
        panelBotones.add(btnLimpiar);
        
        areaTexto = new JTextArea();
        areaTexto.setEditable(false);
        JScrollPane scroll = new JScrollPane(areaTexto);
        
        add(panelBotones, BorderLayout.WEST);
        add(scroll, BorderLayout.CENTER);
        
        setLocationRelativeTo(null);
    }
    
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnMostrar) {
            mostrarLibrosDisponibles();
        } else if (e.getSource() == btnPrestar) {
            prestarLibro();
        } else if (e.getSource() == btnDevolver) {
            devolverLibro();
        } else if (e.getSource() == btnPrestados) {
            verLibrosPrestados();
        } else if (e.getSource() == btnAgregar) {
            agregarLibro();
        } else if (e.getSource() == btnRetirar) {
            retirarLibro();
        } else if (e.getSource() == btnLimpiar) {
            areaTexto.setText("");
        }
    }
    
    private void mostrarLibrosDisponibles() {
        areaTexto.setText("LIBROS DISPONIBLES:\n\n");
        ArrayList<Libro> disponibles = biblioteca.getLibrosDisponibles();
        
        if (disponibles.isEmpty()) {
            areaTexto.append("No hay libros disponibles\n");
        } else {
            for (int i = 0; i < disponibles.size(); i++) {
                areaTexto.append(disponibles.get(i).toString() + "\n");
            }
        }
    }
    
    
    private void prestarLibro() {
        String codigo = JOptionPane.showInputDialog(this, "Ingrese codigo del libro:");
        if (codigo != null && !codigo.trim().equals("")) {
            String usuario = JOptionPane.showInputDialog(this, "Ingrese nombre del usuario:");
            if (usuario != null && !usuario.trim().equals("")) {
                if (biblioteca.prestarLibro(codigo, usuario)) {
                    areaTexto.setText("Prestamo realizado exitosamente\n");
                    areaTexto.append("Codigo: " + codigo + "\n");
                    areaTexto.append("Usuario: " + usuario + "\n");
                } else {
                    areaTexto.setText("Error: El libro no esta disponible o no existe\n");
                }
            }
        }
    }
    
    private void devolverLibro() {
        String codigo = JOptionPane.showInputDialog(this, "Ingrese codigo del libro a devolver:");
        if (codigo != null && !codigo.trim().equals("")) {
            if (biblioteca.devolverLibro(codigo)) {
                areaTexto.setText("Libro devuelto exitosamente\n");
                areaTexto.append("Codigo: " + codigo + "\n");
            } else {
                areaTexto.setText("Error: No se encontro el prestamo\n");
            }
        }
    }
    
    private void verLibrosPrestados() {
        areaTexto.setText("LIBROS PRESTADOS:\n\n");
        ArrayList<Prestamo> prestados = biblioteca.getPrestamoActuales();
        
        if (prestados.isEmpty()) {
            areaTexto.append("No hay libros prestados\n");
        } else {
            for (int i = 0; i < prestados.size(); i++) {
                areaTexto.append(prestados.get(i).toString() + "\n");
            }
        }
    }
    
    private void agregarLibro() {
        String codigo = JOptionPane.showInputDialog(this, "Ingrese codigo:");
        if (codigo != null && !codigo.trim().equals("")) {
            String titulo = JOptionPane.showInputDialog(this, "Ingrese titulo:");
            if (titulo != null && !titulo.trim().equals("")) {
                String autor = JOptionPane.showInputDialog(this, "Ingrese autor:");
                if (autor != null && !autor.trim().equals("")) {
                    String categoria = JOptionPane.showInputDialog(this, "Ingrese categoria:");
                    if (categoria != null && !categoria.trim().equals("")) {
                        if (biblioteca.agregarLibro(codigo, titulo, autor, categoria)) {
                            areaTexto.setText("Libro agregado exitosamente\n");
                            areaTexto.append("Codigo: " + codigo + "\n");
                            areaTexto.append("Titulo: " + titulo + "\n");
                            areaTexto.append("Autor: " + autor + "\n");
                            areaTexto.append("Categoria: " + categoria + "\n");
                        } else {
                            areaTexto.setText("Error: Ya existe un libro con ese codigo\n");
                        }
                    }
                }
            }
        }
    }
    
    private void retirarLibro() {
        String codigo = JOptionPane.showInputDialog(this, "Ingrese codigo del libro a retirar:");
        if (codigo != null && !codigo.trim().equals("")) {
            if (biblioteca.retirarLibro(codigo)) {
                areaTexto.setText("Libro retirado del sistema\n");
                areaTexto.append("Codigo: " + codigo + "\n");
            } else {
                areaTexto.setText("Error: El libro esta prestado o no existe\n");
            }
        }
    }
    
    public static void main(String[] args) {
        SistemaBiblioteca ventana = new SistemaBiblioteca();
        ventana.setVisible(true);
    }
}