package Entidades;

public class Pizza extends Producto implements IVendible {

    private TipoPizza sabor;
    private TamanoPizza tamano;

    public Pizza(String nombre, double precio, Fabricante fabricante, TipoPizza sabor, TamanoPizza tamano) {
        super(nombre, precio, fabricante);
        this.sabor = sabor;
        this.tamano = tamano;
    }

    @Override
    public double getPrecioTotal() {
        double incremento = 0;

        switch (this.tamano) {
            case CHICA:
                incremento = 0.05;
                break;
            case MEDIANA:
                incremento = 0.10;
                break;
            case GRANDE:
                incremento = 0.20;
                break;
        }

        return super.precio * (1 + incremento);

    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(super.toString());
        sb.append("Sabor: ").append(this.sabor).append("\n");
        sb.append("Tamaño: ").append(this.tamano).append("\n");
        sb.append("Precio Total: ").append(this.getPrecioTotal()).append("\n");

        return sb.toString();
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Pizza)) {
            return false;
        } 
        if (!super.equals(obj)) {
            return false;
        }

        Pizza otraPizza = (Pizza) obj;
        return this.sabor == otraPizza.sabor && this.tamano == otraPizza.tamano;
    }
    
    
    
    
}
