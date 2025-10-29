package Entidades;


public class Postre extends Producto implements IVendible{

    
    private TipoPostre tipoPostre;
    
    public Postre(String nombre, double precio, Fabricante fabricante, TipoPostre tipoPostre) {
        super(nombre, precio, fabricante);
        this.tipoPostre = tipoPostre;

    }

    @Override
    public double getPrecioTotal() {
        double incremento = 0;

        switch (this.tipoPostre) {
            case TIRAMISU:
                incremento = 0.20;
                break;
            case HELADO:
                incremento = 0.15;
                break;
            case FLAN:
                incremento = 0.10;
                break;
        }

        return super.precio * (1 + incremento);

    }
    
     @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(super.toString());
        sb.append("Tipo de Postre: ").append(this.tipoPostre).append("\n");
        sb.append("Precio Total: ").append(this.getPrecioTotal()).append("\n");

        return sb.toString();
    }
    
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Postre)) {
            return false;
        } 
        if (!super.equals(obj)) {
            return false;
        }

        Postre otroPostre = (Postre) obj;
        return this.tipoPostre == otroPostre.tipoPostre;
    }
}
