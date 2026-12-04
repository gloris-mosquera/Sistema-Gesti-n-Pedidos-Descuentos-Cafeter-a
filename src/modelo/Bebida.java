package modelo;

public class Bebida extends Producto {
    private final boolean fria;

    public Bebida(String nombre, double precio, boolean fria) {
        super(nombre, precio);
        this.fria = fria;
    }

    public boolean isFria() { return fria; }

    @Override
    public String getTipo() { return "Bebida"; }
}
