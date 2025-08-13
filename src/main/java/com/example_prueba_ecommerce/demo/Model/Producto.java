package com.example_prueba_ecommerce.demo.Model;

public class Producto {
    int id , cantidad;
    double precio;
    String Nombre,Descripcion;
    
    
    public Producto(int id, int cantidad, double precio, String nombre, String descripcion) {
        this.id = id;
        this.cantidad = cantidad;
        this.precio = precio;
        Nombre = nombre;
        Descripcion = descripcion;
    }

    
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public int getCantidad() {
        return cantidad;
    }
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
    public double getPrecio() {
        return precio;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }
    public String getNombre() {
        return Nombre;
    }
    public void setNombre(String nombre) {
        Nombre = nombre;
    }
    public String getDescripcion() {
        return Descripcion;
    }
    public void setDescripcion(String descripcion) {
        Descripcion = descripcion;
    }


}
