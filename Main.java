import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] columnas = { "C1", "C2", "C3", "C4", "C5" };
        String[] filas = { "F1", "F2", "F3", "F4", "F5" };
        String[][] parqueadero = new String[5][5];
        String tipoVehiculo = "";
        
        for (int i = 0; i < parqueadero.length; i++) {
            Arrays.fill(parqueadero[i], "L");
        }

        while (true) {
            menu();
            int opcion = Integer.parseInt(sc.nextLine());
            
            switch (opcion) {
                case 1:
                    imprimir(parqueadero, columnas, filas);
                    esperar(sc);
                    limpiarPantalla();
                    break;
                case 2:
                    tipoVehiculo = RegistrarVehiculo(sc);
                    System.out.println("Vehículo registrado: " + tipoVehiculo);
                    esperar(sc);
                    limpiarPantalla();
                    break;
                case 3:
                    if (tipoVehiculo.equals("")) {
                        System.out.println("Error: Primero debes registrar un vehículo en la opción 2.");
                    } else {
                        AsignarEspacio(parqueadero, tipoVehiculo, sc);
                        tipoVehiculo = "";
                    }
                    esperar(sc);
                    limpiarPantalla();
                    break;
                case 4:
                    int espaciosDisponibles = espcioDisponible(parqueadero);
                    int espaciosOcupados = 25 - espaciosDisponibles;
                    
                    System.out.println("REPORTE DE CANTIDADES:");
                    System.out.println("-> Espacios LIBRES: " + espaciosDisponibles);
                    System.out.println("-> Espacios OCUPADOS: " + espaciosOcupados);
                    
                    esperar(sc);
                    limpiarPantalla();
                    break;                
                case 5:
                    int contadorAutomoviles = contarVehiculos(parqueadero, "A");
                    int contadorMotocicletas = contarVehiculos(parqueadero, "M");
                    System.out.println("Automóviles: " + contadorAutomoviles);
                    System.out.println("Motocicletas: " + contadorMotocicletas);
                    esperar(sc);
                    limpiarPantalla();
                    break;
                case 6:
                    System.out.println("Saliendo del programa...");
                    return;  
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        }
    }

    public static void menu() {
        System.out.println("  SISTEMA DE GESTIÓN DE PARQUEADERO  ");
        System.out.println("Seleccione una opción:");
        System.out.println("1. Mostrar parqueadero");
        System.out.println("2. Registrar vehículo");
        System.out.println("3. Asignar espacio");
        System.out.println("4. Consultar espacios disponibles (Libres/Ocupados)");
        System.out.println("5. Contar vehículos por tipo");
        System.out.println("6. Salir");
        System.out.print("Opción: ");
    }
    public static void imprimir(String[][] parqueadero, String[] columnas, String[] filas) {
        System.out.println("MAPA ACTUAL DEL PARQUEADERO:");
        System.out.printf("   ");
        for (int i = 0; i < columnas.length; i++) {
            System.out.printf("%-3s ", columnas[i]);
        }
        System.out.println();
        for (int i = 0; i < parqueadero.length; i++) {
            System.out.printf("%-3s ", filas[i]);
            for (int j = 0; j < parqueadero[i].length; j++) {
                System.out.printf("%-3s ", parqueadero[i][j]);
            }
            System.out.println();
        }
        System.out.println("Leyenda: [L] Libre | [A] Automóvil | [M] Motocicleta");
    }

    public static int espcioDisponible(String[][] parqueadero) {
        int espaciosLibres = 0;
        for (int i = 0; i < parqueadero.length; i++) {
            for (int j = 0; j < parqueadero[i].length; j++) {
                if (parqueadero[i][j].equalsIgnoreCase("L")) {
                    espaciosLibres++;
                }
            }
        }
        return espaciosLibres;
    }

    public static int contarVehiculos(String[][] parqueadero, String tipoVehiculo) {
        int contador = 0;
        for (int i = 0; i < parqueadero.length; i++) {
            for (int j = 0; j < parqueadero[i].length; j++) {
                if (parqueadero[i][j].equalsIgnoreCase(tipoVehiculo)) {
                    contador++;
                }
            }
        }
        return contador;
    }
    public static String RegistrarVehiculo(Scanner sc) {
        System.out.println("¿Qué tipo de vehículo ingresa? (A = automóvil, M = motocicleta)");
        String tipoVehiculo = sc.nextLine();
        tipoVehiculo = validarTipoVehiculo(tipoVehiculo, sc);
        return tipoVehiculo;
    }

    public static void AsignarEspacio(String[][] parqueadero, String tipoVehiculo, Scanner sc) {
        System.out.println("Ingrese lugar de parqueo:");
        System.out.print("Fila (1-5): ");
        int fila = validarFila(parqueadero, sc);
        System.out.print("Columna (1-5): ");
        int columna = validarColumna(parqueadero, sc);
        if (parqueadero[fila][columna].equalsIgnoreCase("L")) {
            System.out.println("¡Puesto asignado con éxito!");
            parqueadero[fila][columna] = tipoVehiculo;
        } else {
            System.out.println("El puesto está ocupado.");
        }
    }

    public static int validarFila(String[][] parqueadero, Scanner sc) {
        int fila = Integer.parseInt(sc.nextLine());
        fila--;
        while (fila < 0 || fila >= parqueadero.length) {
            System.out.print("El valor ingresado no es válido, ingrese de nuevo: ");
            fila = Integer.parseInt(sc.nextLine());
            fila--;
        }
        return fila;
    }

    public static int validarColumna(String[][] parqueadero, Scanner sc) {
        int columna = Integer.parseInt(sc.nextLine());
        columna--;
        while (columna < 0 || columna >= parqueadero[0].length) {
            System.out.print("El valor ingresado no es válido, ingrese de nuevo: ");
            columna = Integer.parseInt(sc.nextLine());
            columna--;
        }
        return columna;
    }

    public static String validarTipoVehiculo(String tipoVehiculo, Scanner sc) {
        while (!tipoVehiculo.equalsIgnoreCase("A") && !tipoVehiculo.equalsIgnoreCase("M")) {
            System.out.print("Valor inválido. Ingrese A o M: ");
            tipoVehiculo = sc.nextLine();
        }
        return tipoVehiculo.toUpperCase();
    }

    public static void esperar(Scanner sc) {
        System.out.println("Presione enter para continuar...");
        sc.nextLine();
    }

    public static void limpiarPantalla() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}