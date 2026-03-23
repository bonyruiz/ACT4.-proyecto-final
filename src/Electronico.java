class Electronico extends Producto {
    private int garantiaMeses;

    public Electronico(String nombre, double precio, int cantidad, int garantiaMeses) {
        super(nombre, precio, cantidad);
        this.garantiaMeses = garantiaMeses;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Producto Electrónico: " + nombre);
        System.out.println("Precio: " + precio);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Garantía: " + garantiaMeses + " meses");
        System.out.println("Total: " + calcularTotal());
        System.out.println("-------------------------");
    }
}