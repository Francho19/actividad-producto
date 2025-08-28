public class Producto {
    private String nombre;
    private double precio;
    private int cantidad;

    public Producto(String nombre, double precio, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    public void vender(int unidades) {
        if (unidades <= cantidad) {
            cantidad -= unidades;
            System.out.println("Se han vendido " + unidades + " unidades de " + nombre + ".");
        } else {
            System.out.println("Lo siento, no tenemos suficiente stock para vender " + unidades + " unidades de " + nombre + ".");
        }
    }

    public void reponer(int unidades) {
        cantidad += unidades;
        System.out.println("Se han repuesto " + unidades + " unidades de " + nombre + ".");
    }

    public void mostrarProducto() {
        System.out.println("Producto: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Cantidad disponible: " + cantidad);
        System.out.println("---------------------------");
    }

    public static void main(String[] args) {
        Producto teclado = new Producto("Teclado", 29.99, 50);
        Producto raton = new Producto("Ratón", 19.99, 30);

        teclado.mostrarProducto();
        raton.mostrarProducto();

        teclado.vender(10);
        raton.vender(35);

        raton.reponer(20);

        teclado.mostrarProducto();
        raton.mostrarProducto();
    }
}
