/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Articulo;

/**
 *
 * @author shdez
 */
public class Articulo {
    private int idArticulo;
    private String descripcion;
    private double precio;
    private int stock;
    
    public Articulo(int idArticulo, String descripcion, double precio, int stock){
        this.idArticulo = idArticulo;
        this.descripcion = descripcion;
        this.precio = precio;
        this.stock = stock;
    }
    @Override
    public String toString(){
        // Se guarda separado por comas en articulos.txt
        return idArticulo + "," + descripcion + "," + precio + "," + stock;
    }
}
