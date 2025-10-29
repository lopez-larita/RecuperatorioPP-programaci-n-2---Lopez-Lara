package Entidades;

import java.util.ArrayList;
import java.util.Iterator;

public class Pizzeria implements Iterable<Producto>{

    private String nombre;
    private int capacidad;
    private ArrayList<Producto> productos;

    public Pizzeria() {
        this.productos = new ArrayList<>();
        this.capacidad = 3;
    }

    public Pizzeria(String nombre, int capacidad) {
        this();
        this.nombre = nombre;
        this.capacidad = capacidad;
    }

    private boolean sonIguales(Producto p) {
        for (Producto producto : this.productos) {
            if (producto.equals(p)) {
                return true;
            }
        }
        return false;
    }

    public void agregar(Producto p) {
        if (this.productos.size() >= this.capacidad) {
            System.out.println("No se puede agregar el producto: Capacidad superada.");
            return;
        }

        if (sonIguales(p)) {
            System.out.println("No se puede agregar el producto: Ya existe en la pizzeria.");
            return;
        }

        productos.add(p);
        System.out.println("Producto agregado");
    }

    private double getPrecioProductos(TipoProducto tipo) {
        double total = 0.0;

        switch (tipo) {
            case PIZZAS:
                total = this.getPrecioDePizzas();
                break;
            case POSTRES:
                total = this.getPrecioDePostres();
                break;
            case TODOS:
                total = this.getPrecioTotal();
                break;
        }

        return total;
    }

    private double getPrecioDePizzas() {
        double total = 0.0;

        for (Producto producto : this.productos) {
            if (producto instanceof Pizza pizza) {
                total += pizza.getPrecioTotal();
            }
        }

        return total;
    }

    private double getPrecioDePostres() {
        double total = 0.0;

        for (Producto producto : this.productos) {
            if (producto instanceof Postre postre) {
                total += postre.getPrecioTotal();
            }
        }

        return total;
    }

    private double getPrecioTotal() {
        return this.getPrecioDePizzas() + this.getPrecioDePostres();
    }

    public Iterator<Producto> iterator() {
        return productos.iterator();
    }
    
    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();
        sb.append("Pizzeria: ").append(this.nombre).append(" - Capacidad: ").append(this.capacidad).append("\n");
        sb.append("Cantidad de productos: ").append(this.productos.size()).append("\n\n");
        sb.append("PRODUCTOS:\n");

        for (Producto producto : this.productos) {
            sb.append(producto.toString()).append("\n");
            sb.append("--------------------\n");
        }

        sb.append("\nPRECIOS TOTALES:\n");
        sb.append("Pizzas: $").append(this.getPrecioProductos(TipoProducto.PIZZAS)).append("\n");
        sb.append("Postres: $").append(this.getPrecioProductos(TipoProducto.POSTRES)).append("\n");
        sb.append("TOTAL: $").append(this.getPrecioProductos(TipoProducto.TODOS));

        return sb.toString();
    }

}
