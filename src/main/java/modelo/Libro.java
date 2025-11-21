/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Danna
 */
public class Libro {
    private String codigo;
    private String titulo;
    private String autor;
    private String categoria;
    private boolean disponible;
    
    public Libro(String codigo, String titulo, String autor, String categoria) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.categoria = categoria;
        this.disponible = true;
    }
    
    public String getCodigo() { 
        return codigo; 
    }
    
    public String getTitulo() { 
        return titulo; 
    }
    
    public String getAutor() { 
        return autor; 
    }
    
    public String getCategoria() { 
        return categoria; 
    }
    
    public boolean isDisponible() { 
        return disponible; 
    }
    
    public void setDisponible(boolean disponible) { 
        this.disponible = disponible; 
    }
    
    public String toString() {
        return codigo + " - " + titulo + " - " + autor + " (" + categoria + ")";
    }
}