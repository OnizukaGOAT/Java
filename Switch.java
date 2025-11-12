import java.util.Scanner;

public class Switch {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;
        int cont1 = 0, cont2 = 0, cont3 = 0;

        do {
            System.out.println("            MENÚ             ");
            System.out.println("1. Calcular la solución de una ecuación de 2º grado");
            System.out.println("2. Calcular el área de un círculo y volumen de una esfera");
            System.out.println("3. Calcular la longitud de una circunferencia");
            System.out.println("4. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();

            if (opcion == 1) {
                cont1++;
                System.out.print("Introduce a: ");
                double a = sc.nextDouble();
                System.out.print("Introduce b: ");
                double b = sc.nextDouble();
                System.out.print("Introduce c: ");
                double c = sc.nextDouble();

                double d = b * b - 4 * a * c;

                if (d < 0) {
                    System.out.println("No hay soluciones reales.");
                } else {
                    double x1 = (-b + Math.sqrt(d)) / (2 * a);
                    double x2 = (-b - Math.sqrt(d)) / (2 * a);
                    System.out.println("Solución 1: " + x1);
                    System.out.println("Solución 2: " + x2);
                }
            }

            else if (opcion == 2) {
                cont2++;
                System.out.print("Introduce el radio: ");
                double r = sc.nextDouble();
                double area = Math.PI * r * r;
                double volumen = (4.0 / 3.0) * Math.PI * r * r * r;
                System.out.println("Área del círculo: " + area);
                System.out.println("Volumen de la esfera: " + volumen);
            }

            else if (opcion == 3) {
                cont3++;
                System.out.print("Introduce el radio: ");
                double r = sc.nextDouble();
                double longitud = 2 * Math.PI * r;
                System.out.println("Longitud de la circunferencia: " + longitud);
            }

            else if (opcion != 4) {
                System.out.println("Opción no válida.");
            }

        } while (opcion != 4);

        System.out.println("        ESTADÍSTICAS         ");
        System.out.println("Opción 1 usada: " + cont1 + " veces");
        System.out.println("Opción 2 usada: " + cont2 + " veces");
        System.out.println("Opción 3 usada: " + cont3 + " veces");

        if (cont1 >= cont2 && cont1 >= cont3) {
            System.out.println("La opción más utilizada fue la 1.");
        } else if (cont2 >= cont1 && cont2 >= cont3) {
            System.out.println("La opción más utilizada fue la 2.");
        } else if (cont3 >= cont1 && cont3 >= cont2) {
            System.out.println("La opción más utilizada fue la 3.");
        } else {
            System.out.println("No se ha utilizado ninguna opción.");
        }

        sc.close();
    }
}

