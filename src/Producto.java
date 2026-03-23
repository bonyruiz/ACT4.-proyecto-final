abstract class Producto {
    protected String nombre;
    protected double precio;
    protected int cantidad;

    // Constructor
    public Producto(String nombre, double precio, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    // Método abstracto (cada clase lo hará diferente)
    public abstract void mostrarInfo();

    // Método común
    public double calcularTotal() {
        return precio * cantidad;
    }
}