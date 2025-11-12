import java.util.Scanner;

public class ProductosTienda {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int id;
        String descripcion;
        double pcompra, pventa;
        int unidades;

        double totalIngresado = 0;

    
        double maxPrecio = Double.MIN_VALUE;
        double minPrecio = Double.MAX_VALUE;
        String productoMasCaro = "";
        String productoMasBarato = "";

        double maxRentabilidad = Double.MIN_VALUE;
        String productoMasRentable = "";

        while (true) {
            System.out.print("Introduzca el ID del producto (-1 para terminar): ");
            id = sc.nextInt();
            sc.nextLine(); 

            if (id == -1) break;

            System.out.print("Descripción: ");
            descripcion = sc.nextLine();

            System.out.print("Precio de compra: ");
            pcompra = sc.nextDouble();

            System.out.print("Precio de venta: ");
            pventa = sc.nextDouble();

            System.out.print("Unidades vendidas: ");
            unidades = sc.nextInt();

            double ingreso = pventa * unidades;
            totalIngresado += ingreso;

            if (pventa > maxPrecio) {
                maxPrecio = pventa;
                productoMasCaro = descripcion;
            }

            if (pventa < minPrecio) {
                minPrecio = pventa;
                productoMasBarato = descripcion;
            }

            double beneficio = (pventa - pcompra) * unidades;
            if (beneficio > maxRentabilidad) {
                maxRentabilidad = beneficio;
                productoMasRentable = descripcion;
            }
        }

        System.out.println("      RESULTADOS       ");
        System.out.println("Producto más caro: " + productoMasCaro + " (" + maxPrecio + " €)");
        System.out.println("Producto más barato: " + productoMasBarato + " (" + minPrecio + " €)");
        System.out.println("Dinero total ingresado: " + totalIngresado + " €");
        System.out.println("Producto más rentable: " + productoMasRentable + " (beneficio total: " + maxRentabilidad + " €)");

        sc.close();
    }
}
