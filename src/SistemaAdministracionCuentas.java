import java.util.Scanner;

public class SistemaAdministracionCuentas {
    public static void main(String[] args) {

         //Declaracion de variables
        var consola = new Scanner(System.in);
        var salir = false;
        //Iteracion de menu
        while (!salir){
            System.out.print("""
                    **Sistema de Administracion de Cuentas**
                    Menu: 
                    1. Crear cuenta.
                    2. Eliminar cuenta
                    3. Salir
                    Escoge una opcion:""");
            var opcion = consola.nextInt();
            //Evaluar cada opcion
            switch (opcion){
                case 1 -> System.out.println("Creando tu cuenta..\n");
                case 2 -> System.out.println("Eliminando tu cuenta..\n");
                case 3 -> {
                    System.out.println("Saliendo del sistema, Hasta pronto!\n");
                    salir = true;
                }
                default -> System.out.println("Opcion Invalida");
            }

        }
        System.out.printf("""
                      ------------------------------
                      Fin del sistema de autenticacion
                      """);

    }
}
