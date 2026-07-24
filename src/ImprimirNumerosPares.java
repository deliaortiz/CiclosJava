public class ImprimirNumerosPares {
    public static void main(String[] args) {
        System.out.println("**Impresion de numeros pares con For**");

        for (var contador = 1; contador <= 20; contador++){
            if(contador % 2 == 0){
                System.out.println(contador);
            }
        }
    }
}
