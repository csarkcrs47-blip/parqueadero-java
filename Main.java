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
    }

    public static String RegistrarVehiculo(Scanner sc) {
        System.out.println("¿Qué tipo de vehículo ingresa? (A = automóvil, M = motocicleta)");
        String tipoVehiculo = sc.nextLine();
        tipoVehiculo = validarTipoVehiculo(tipoVehiculo, sc);
        return tipoVehiculo;
    }

    public static void AsignarEspacio(String[][] parqueadero, String tipoVehiculo, Scanner sc) {
        System.out.println("ingrese lugar de parqueo");
        System.out.print("fila: ");
        int fila = validarFila(parqueadero, sc);
        System.out.print("columna: ");
        int columna = validarColumna(parqueadero, sc);
        if (parqueadero[fila][columna].equalsIgnoreCase("L")) {
            System.out.println("puesto asignado ");
            parqueadero[fila][columna] = tipoVehiculo;
        } else {
            System.out.println("el puesto esta ocupado");
        }

    }

    public static int validarFila(String[][] parqueadero, Scanner sc) {
        int fila = Integer.parseInt(sc.nextLine());
        fila--;
        while (fila < 0 || fila >= parqueadero.length) {
            System.out.print("el valor ingresado no es valido, ingrese de nuevo: ");
            fila = Integer.parseInt(sc.nextLine());
            fila--;
        }
        return fila;
    }

    public static int validarColumna(String[][] parqueadero, Scanner sc) {
        int columna = Integer.parseInt(sc.nextLine());
        columna--;
        while (columna < 0 || columna >= parqueadero[0].length) {
            System.out.print("el valor ingresado no es valido, ingrese de nuevo: ");
            columna = Integer.parseInt(sc.nextLine());
            columna--;
        }
        return columna;
    }

    public static String validarTipoVehiculo(String tipoVehiculo, Scanner sc) {

        while (!tipoVehiculo.equalsIgnoreCase("A")
                && !tipoVehiculo.equalsIgnoreCase("M")) {

            System.out.print("Valor inválido. Ingrese A o M: ");
            tipoVehiculo = sc.nextLine();
        }

        return tipoVehiculo;
    }

}
