package Entidades;

import java.util.Objects;
import java.util.Random;

public class Producto {

    protected Fabricante fabricante;
    protected String nombre;
    protected double precio;
    protected int calorias;
    protected int tiempoPreparacion;
    protected static Random generadorAleatorio;

    public Producto(String nombre, double precio, Fabricante fabricante) {
        this.nombre = nombre;
        this.precio = precio;
        this.fabricante = fabricante;
    }

    public Producto(String nombre, double precio, String nombreFabricante, String ciudadFabricante, int antiguedadFabricante) {
        this(nombre, precio, new Fabricante(nombreFabricante, ciudadFabricante, antiguedadFabricante));
    }

    static {
        generadorAleatorio = new Random();
    }

    public int getCalorias() {
        if (this.calorias == 0) {
            this.calorias = generadorAleatorio.nextInt(601) + 200;
        }
        return this.calorias;
    }

    public int getTiempoPreparacion() {
        if (this.tiempoPreparacion == 0) {
            this.tiempoPreparacion = generadorAleatorio.nextInt(16) + 5;
        }
        return this.tiempoPreparacion;
    }

    private String mostrar(Producto producto) {
        StringBuilder sb = new StringBuilder("Fabricante: ").append(producto.fabricante.toString()).append("\n");
        sb.append("Nombre: ").append(producto.nombre).append("\n");
        sb.append("Precio: ").append(producto.precio).append("\n");
        sb.append("Calorias: ").append(producto.getCalorias()).append("\n");
        sb.append("Tiempo de Preparacion: ").append(producto.getTiempoPreparacion()).append("\n");

        return sb.toString();
    }

    private static boolean sonIguales(Producto p1, Producto p2) {
        return p1.nombre.equals(p2.nombre)
                && Fabricante.sonIguales(p1.fabricante, p2.fabricante);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }
        
        Producto otroProducto = (Producto) obj;
        return sonIguales(this, otroProducto);
    }

    @Override
    public String toString() {
        return this.mostrar(this);
    
    }
    
    

}
