class Ropa extends Producto {
    private String talla;

    public Ropa(String nombre, double precio, int cantidad, String talla) {
        super(nombre, precio, cantidad);
        this.talla = talla;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Producto Ropa: " + nombre);
        System.out.println("Precio: " + precio);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Talla: " + talla);
        System.out.println("Total: " + calcularTotal());
        System.out.println("-------------------------");
    }
}