package ec.edu.epn.poo.lab8;

// Lab S7 · Parte VI: la tarjeta de regalo ya no hereda un stock que no tiene
public class ProductoDigital extends Producto {
    private final String codigoCanje;

    public ProductoDigital(String nombre, double precio, String codigoCanje) {
        super(nombre, precio);
        this.codigoCanje = codigoCanje;
    }

    public String getCodigoCanje() {
        return codigoCanje;
    }

    @Override
    public void vender(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("Cantidad inválida: " + cantidad);
        }
    }

    @Override
    public boolean isAgotado() {
        return false;                        // nunca se agota
    }

    @Override
    public String getDisponibilidad() {
        return "digital";
    }

    @Override
    public String toString() {
        return super.toString() + " · digital";
    }
}
