import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class CajeroAutomatico {
    public static void main(String[] args) {
        System.out.println("**Bienvenido al Cajero Automatico**");

        //Declaracion de variables
        var consola = new Scanner(System.in);
        double montoDineroCuenta = 6000;
        var salir = false;
        NumberFormat formato = NumberFormat.getNumberInstance(Locale.GERMANY);

        while (!salir) {
            System.out.printf("""
                    \nOperaciones que puedes realizar: 
                    1. Consultar saldo
                    2. Retirar
                    3. Depositar
                    4. Salir
                    Escoge una opcion: """);
            var opcion = Integer.parseInt(consola.nextLine());

            switch (opcion) {
                case 1 ->
                        System.out.println("Dinero disponible: "+ formato.format(montoDineroCuenta));
                case 2 -> {
                    System.out.print("Ingrese el monto a retirar: ");
                    var retiro = Double.parseDouble(consola.nextLine());
                    if (retiro <= montoDineroCuenta) {
                        montoDineroCuenta -= retiro;
                        System.out.println("Tu saldo despues del retiro es: " + formato.format(montoDineroCuenta));
                    } else {
                        System.out.print("No cuentas con el saldo suficiente");
                    }
                }
                case 3 -> {
                    System.out.print("Ingrese el valor a depositar: ");
                    var dineroDepositar = Double.parseDouble(consola.nextLine());
                    if (dineroDepositar > 0) {
                        montoDineroCuenta += dineroDepositar;
                        System.out.println("El total de su dinero es: " + formato.format(montoDineroCuenta));
                    }
                }
                case 4 -> {
                    System.out.print("Saliendo del sistema.!\n");
                    salir = true;
                }
                default -> System.out.print("Opcion Invalida");
            }
        }
        System.out.printf("""
                      ------------------------------
                      Hasta pronto!!
                      """);
    }
}



