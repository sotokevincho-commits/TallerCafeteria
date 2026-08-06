public class Parte2 {
    public static void main(String[] args) {
        String[] nombres = {"Café americano", "Capuchino", "Jugo naranja", "Tostada", "Brownie"};
        double[] precios = {3500, 5000, 4000, 4500, 6000};
        char[] categorias = {'B', 'B', 'F', 'C', 'P'};
        int[] pedidoProducto = {0, 2, 1, 4, 0, 3};
        int[] pedidoCantidad = {2, 1, 3, 1, 1, 2};
        int inventarioBrownie = 10;
        System.out.println("inicio turno");
        double[] intentosApertura = {-10000.0, 50000.0};
        int idxApertura = 0;
        double montoApertura;
        do {
            montoApertura = intentosApertura[idxApertura++];
            if (montoApertura <= 0) {
                System.out.printf("valor inválido ($%.2f). La caja debe abrir con más de $0.%n", montoApertura);
            }
        } while (montoApertura <= 0);
        System.out.printf("Caja abierta exitosamente con: $%.2f%n%n", montoApertura);
        int pedidosProcesados = 0;
        double totalRecaudado = 0;
        double mayorValorPedido = -1;
        int numeroPedidoMayor = -1;
        System.out.println("procesando pedido");
        for (int i = 0; i < pedidoProducto.length; i++) {
            int idxProd = pedidoProducto[i];
            int cantidad = pedidoCantidad[i];
            String nombreProd = nombres[idxProd];
            char catCode = categorias[idxProd];
            if (idxProd == 4) {
                if (inventarioBrownie < cantidad) {
                    System.out.printf("Pedido #%d: producto agotado (%s). No hay en el inventario.%n%n", (i + 1), nombreProd);
                    continue;
                }
                inventarioBrownie -= cantidad;
            }
            String descripcionCategoria = switch (catCode) {
                case 'B' -> "Bebida caliente";
                case 'F' -> "Bebida fría";
                case 'C' -> "Comida";
                case 'P' -> "Postre";
                default -> "Desconocida";
            };
            double subtotal = precios[idxProd] * cantidad;
            boolean aplicoDescuento = subtotal > 12000;
            double descuento = aplicoDescuento ? subtotal * 0.10 : 0.0;
            double valorFinal = subtotal - descuento;
            System.out.printf("Pedido #%d:%n", (i + 1));
            System.out.printf("  Producto: %s, Cantidad: %d, Categoría: %s%n", nombreProd, cantidad, descripcionCategoria);
            System.out.printf("  Subtotal: $%.2f%n", subtotal);
            System.out.printf("  Descuento (10%%): %s ($%.2f)%n", (aplicoDescuento ? "aplicado" : "no aplicado"), descuento);
            System.out.printf("  Total Pedido: $%.2f%n%n", valorFinal);
            pedidosProcesados++;
            totalRecaudado += valorFinal;
            if (valorFinal > mayorValorPedido) {
                mayorValorPedido = valorFinal;
                numeroPedidoMayor = i + 1;
            }
        }
        System.out.println("reporte fin turno");
        System.out.printf("Total de pedidos: %d%n", pedidosProcesados);
        System.out.printf("Total recaudado: $%.2f%n", totalRecaudado);
        if (numeroPedidoMayor != -1) {
            System.out.printf("Pedido mas valioso: Pedido #%d ($%.2f)%n", numeroPedidoMayor, mayorValorPedido);
        }
    }
}