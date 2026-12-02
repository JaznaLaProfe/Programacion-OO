package gestion_inventario;

public class Main {
    public static void main() {
        Producto px = new Producto("P-101");
        Producto py = new Producto("P-102");
        Bodega bx = new Bodega("Bodega Central");

        System.out.println("1: " + bx.registrarProducto(px));
        System.out.println("2: " + bx.registrarProducto(py));

        System.out.println("3: " + bx.registrarProducto(new Producto("P-101")));

        /* Reabastece */
        px.reabastecer(3);
        py.reabastecer(5);

        System.out.println("4: " + bx.registrarProducto(new Producto("P-103")));

        /* Listar los productos */
        System.out.println("--- Listado de productos ---");
        for(Producto p : bx.productos){
            System.out.println(p);
        }

        /* Prueba el método de reemplazo de producto */
        bx.reemplazarProducto(px, new Producto("P-999"));
        System.out.println("--- Listado de productos DESPUES DEL REEMPLAZO ---");
        for(Producto p : bx.productos){
            System.out.println(p);
        }

        System.out.println("Total de productos antes de eliminar " + bx.totalProductos());
        bx.retirarProducto(py);
        System.out.println("Total de productos despues de eliminar " + bx.totalProductos());
        bx.retirarProducto(new Producto("P-999"));
        System.out.println("Total de productos despues de la segunda eliminacion " + bx.totalProductos());

        System.out.println("--- Listado de productos DESPUES DE TOOAS LAS ELIMINACIONES ---");
        for(Producto p : bx.productos){
            System.out.println(p);
        }
    }
}
