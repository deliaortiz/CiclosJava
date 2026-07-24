public class SumaDeNumeros {
    public static void main(String[] args) {
        System.out.println("**Suma Acumulativa**");
         //Declaracion de variables
        final var MAXIMO = 5;
        var acumuladorSuma = 0;

        //iterar valores
        var numero = 0;

        while (numero <= MAXIMO){
            System.out.println("Estos son los numero a sumar -> "+ acumuladorSuma + "+" + numero);
            //Suma acumulativa
            acumuladorSuma += numero;
            numero ++;
            System.out.println("Estos fueron los numeros que se sumaron -> "+ acumuladorSuma);
        }
        System.out.println("Esta es la suma total: " + acumuladorSuma);
    }
}
