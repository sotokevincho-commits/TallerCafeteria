public class parte1 {
    public static void main(String[] args) {

        System.out.println("ejercicio 1");
        String nombreProducto = "Café Latte";
        double precioUnitario = 4500.50;
        int cantidadInventario = 25;
        boolean disponibleHoy = true;
        char codigoProducto = 'C';
        String resultado = String.format(
                "Producto: %s | Precio: $%.2f | Inventario: %d | Disponible: %b | Código: %c",
                nombreProducto, precioUnitario, cantidadInventario, disponibleHoy, codigoProducto
        );
        System.out.println(resultado);
        System.out.println("\nejercicio 2");
        double subtotal = 42500.0;
        boolean aplicaDescuento = subtotal > 30000.0;
        double descuento = aplicaDescuento ? subtotal * 0.15 : 0.0;
        double totalAPagar = subtotal - descuento;
        System.out.printf("Valor del descuento: $%.2f%n", descuento);
        System.out.printf("Total a pagar: $%.2f%n", totalAPagar);
        System.out.printf("¿Tiene derecho al descuento?: %b%n", aplicaDescuento);
        System.out.println("\nejercicio 3");
        char categoria = 'F';
        switch (categoria) {
            case 'B' -> System.out.println("Categoría: Bebida caliente | IVA: 0%");
            case 'F' -> System.out.println("Categoría: Bebida fría | IVA: 5%");
            case 'C' -> System.out.println("Categoría: Comida | IVA: 8%");
            case 'P' -> System.out.println("Categoría: Postre | IVA: 8%");
            default -> System.out.println("Categoría no reconocida.");
        }
        System.out.println("\nejercicio 4");
        int inventario = 20;
        int consumoPorPedido = 2;
        while (inventario >= 10) {
            inventario -= consumoPorPedido;
            System.out.println("Pedido procesado. Inventario restante: " + inventario);
        }
        System.out.println("\nejercicio 5");
        double[] simulacionEntradas = {-5000.0, 15000.0};
        int idx = 0;
        double montoApertura;
        do {
            montoApertura = simulacionEntradas[idx++];
            if (montoApertura <= 0) {
                System.out.println("Monto inválido ($" + montoApertura + "). Debe ser mayor a $0.");
            }
        } while (montoApertura <= 0);
        System.out.println("Apertura exitosa con monto: $" + montoApertura);
        System.out.println("\nejercicio 6");
        String[] productos = {"Café americano", "Capuchino", "Jugo de naranja", "Tostada", "Brownie"};
        double[] precios = {3500, 5000, 4000, 4500, 6000};
        double sumaPrecios = 0;
        for (int i = 0; i < productos.length; i++) {
            System.out.printf("%d. %s - $%.2f%n", (i + 1), productos[i], precios[i]);
            sumaPrecios += precios[i];
        }
        System.out.printf("Precio promedio del menú: $%.2f%n", (sumaPrecios / productos.length));
        System.out.println("\nejercicio 7");
        int cantidadVendida = 5;
        double precioUnitarioBug = 4500;
        double totalBug = cantidadVendida * precioUnitarioBug;
        boolean aplicaDescuentoBug = (totalBug > 20000);
        if (aplicaDescuentoBug) {
            totalBug = totalBug - (totalBug * 0.10);
        }
        System.out.println("Total: " + totalBug);
    }
}