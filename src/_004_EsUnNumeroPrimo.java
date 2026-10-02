/*
 * Escribe un programa que se encargue de comprobar si un número es o no primo.
 * Hecho esto, imprime los números primos entre 1 y 100.
 */
public class _004_EsUnNumeroPrimo {
    public static void main(String[] args) {

        for (int i = 1; i < 100; i++) {
            boolean numero = primo(i);
            if (numero) {
                System.out.println(i);
            }
        }
    }

    public static boolean primo(int number) {
        if (number <= 1) return false;
        if (number == 2) return true;
        if (number % 2 == 0) return false;

        // Bucle con condición i * i <= number
        for (int i = 3; i * i <= number; i += 2) {
            if (number % i == 0) {
                return false;
            }
        }

        return true;
    }
}
