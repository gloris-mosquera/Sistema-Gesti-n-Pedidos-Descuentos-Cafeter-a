package logica;

public class CalculadoraDescuento {
    // Regla de ejemplo indicada en la guía: si el total supera $10, descuento del 15%.
    private final ReglaDescuento regla = subtotal -> subtotal > 10.0 ? subtotal * 0.15 : 0.0;

    public double calcularDescuento(double subtotal) {
        if (subtotal < 0) throw new IllegalArgumentException("El subtotal no puede ser negativo.");
        return regla.calcular(subtotal);
    }

    public double calcularTotal(double subtotal) {
        return subtotal - calcularDescuento(subtotal);
    }
}
