import java.util.Scanner;

public class MenuOpciones {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int edad, menores = 0, mayores = 0;
        int poblacion, pobMax = 0, pobMin = 0;
        int opc;
        String ciudad = "", ciudadMax = "", ciudadMin = "";
        double nota, notaMax = 0, notaMin = 0;

        int notasIngresadas = 0;
        int edadesIngresadas = 0;
        int ciudadesIngresadas = 0;

        do {
            System.out.println("MENÚ");
            System.out.println("1. Leer notas, -1 para terminar");
            System.out.println("2. Leer edades, -1 para terminar");
            System.out.println("3. Leer ciudades, -1 para terminar");
            System.out.println("4. Salir y mostrar todo");
            System.out.print("Elige opción: ");
            opc = sc.nextInt();

            switch(opc) {
                case 1:
                    System.out.println("Introduce notas, -1 para terminar:");

                    notasIngresadas = 0;

                    while (true) {
                        System.out.print("Nota: ");
                        nota = sc.nextDouble();

                        if (nota == -1)
                            break;

                        if (notasIngresadas == 0) {
                            notaMax = nota;
                            notaMin = nota;
                        } else {
                            if (nota > notaMax) notaMax = nota;
                            if (nota < notaMin) notaMin = nota;
                        }

                        notasIngresadas++;
                    }

                    if (notasIngresadas > 0) {
                        System.out.println("Nota máxima: " + notaMax);
                        System.out.println("Nota mínima: " + notaMin);
                    } else {
                        System.out.println("No se ingresaron notas.");
                    }

                break;
                case 2:
                    System.out.println("\nIntroduce edades, -1 para terminar:");

                    edadesIngresadas = 0;
                    menores = 0;
                    mayores = 0;

                    while (true) {
                        System.out.print("Edad: ");
                        edad = sc.nextInt();

                        if (edad == -1)
                            break;

                        if (edad >= 18) mayores++;
                        else menores++;

                        edadesIngresadas++;
                    }

                    if (edadesIngresadas > 0) {
                        System.out.println("Mayores de edad: " + mayores);
                        System.out.println("Menores de edad: " + menores);
                    } else {
                        System.out.println("No se ingresaron edades.");
                    }

                break;
                case 3:
                    System.out.println("Introduce ciudades, -1 para terminar:");
                    sc.nextLine(); 

                    ciudadesIngresadas = 0;

                    while (true) {
                        System.out.print("Ciudad: ");
                        ciudad = sc.nextLine();

                        if (ciudad.equals("-1"))
                            break;

                        System.out.print("Población de " + ciudad + ": ");
                        poblacion = sc.nextInt();
                        sc.nextLine();

                        if (ciudadesIngresadas == 0) {
                            pobMax = poblacion;
                            pobMin = poblacion;
                            ciudadMax = ciudad;
                            ciudadMin = ciudad;
                        } else {
                            if (poblacion > pobMax) {
                                pobMax = poblacion;
                                ciudadMax = ciudad;
                            }
                            if (poblacion < pobMin) {
                                pobMin = poblacion;
                                ciudadMin = ciudad;
                            }
                        }

                        ciudadesIngresadas++;
                    }

                    if (ciudadesIngresadas > 0) {
                        System.out.println("Ciudad más poblada: " + ciudadMax + " (" + pobMax + ")");
                        System.out.println("Ciudad menos poblada: " + ciudadMin + " (" + pobMin + ")");
                    } else {
                        System.out.println("No se ingresaron ciudades.");
                    }

                break;

                case 4:
                    System.out.println("DATOS FINALES");

                    if (notasIngresadas > 0) {
                        System.out.println("Nota máxima: " + notaMax);
                        System.out.println("Nota mínima: " + notaMin);
                    } else {
                        System.out.println("No se ingresaron notas.");
                    }

                    if (edadesIngresadas > 0) {
                        System.out.println("Mayores de edad: " + mayores);
                        System.out.println("Menores de edad: " + menores);
                    } else {
                        System.out.println("No se ingresaron edades.");
                    }

                    if (ciudadesIngresadas > 0) {
                        System.out.println("Ciudad más poblada: " + ciudadMax + " (" + pobMax + ")");
                        System.out.println("Ciudad menos poblada: " + ciudadMin + " (" + pobMin + ")");
                    } else {
                        System.out.println("No se ingresaron ciudades.");
                    }

                    System.out.println("Fin del programa.");
                break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opc != 4);

        sc.close();
    }
}
