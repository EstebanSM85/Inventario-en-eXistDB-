package com.inventario.model;

public class Producto {
    private String id;
    private String nombre;
    private String proveedor;
    private int unidades;
    private double precio;

    // Constructor vacío
    public Producto() {
    }

    // Constructor con parámetros
    public Producto(String id, String nombre, String proveedor, int unidades, double precio) {
        this.id = id;
        this.nombre = nombre;
        this.proveedor = proveedor;
        this.unidades = unidades;
        this.precio = precio;
    }

    // Getters y Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getProveedor() {
        return proveedor;
    }

    public void setProveedor(String proveedor) {
        this.proveedor = proveedor;
    }

    public int getUnidades() {
        return unidades;
    }

    public void setUnidades(int unidades) {
        this.unidades = unidades;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    // Método para convertir el producto a XML
    public String toXML() {
        StringBuilder xml = new StringBuilder();
        xml.append("<producto>\n");
        xml.append("  <id>").append(id).append("</id>\n");
        xml.append("  <nombre>").append(nombre).append("</nombre>\n");
        xml.append("  <proveedor>").append(proveedor).append("</proveedor>\n");
        xml.append("  <unidades>").append(unidades).append("</unidades>\n");
        xml.append("  <precio>").append(precio).append("</precio>\n");
        xml.append("</producto>");
        return xml.toString();
    }

    @Override
    public String toString() {
        return "Producto{" +
                "id='" + id + '\'' +
                ", nombre='" + nombre + '\'' +
                ", proveedor='" + proveedor + '\'' +
                ", unidades=" + unidades +
                ", precio=" + precio +
                '}';
    }
}