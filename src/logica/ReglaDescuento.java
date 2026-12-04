package logica;

@FunctionalInterface
public interface ReglaDescuento {
    double calcular(double subtotal);
}
