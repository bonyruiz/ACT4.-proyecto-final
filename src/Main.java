public class Main {
    public static void main(String[] args) {

        // Creamos productos diferentes
        Producto p1 = new Electronico("Celular", 5000, 2, 12);
        Producto p2 = new Alimento("Manzana", 20, 10, "2026-04-01");
        Producto p3 = new Ropa("Camiseta", 200, 3, "M");

        // Arreglo de tipo Producto (polimorfismo)
        Producto[] inventario = {p1, p2, p3};

        // Recorremos y mostramos info
        for (Producto p : inventario) {
            p.mostrarInfo(); // mismo método, diferente comportamiento
        }
    }
}