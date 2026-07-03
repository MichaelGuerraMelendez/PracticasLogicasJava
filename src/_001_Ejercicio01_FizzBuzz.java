public class _001_Ejercicio01_FizzBuzz {

    public _001_Ejercicio01_FizzBuzz() {
    }

    static void main(String[] args) {
        for(int i = 0; i <= 100; ++i) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println(i + " fizzbuzz");
            } else if (i % 3 == 0) {
                System.out.println(i + " fizz");
            } else if (i % 5 == 0) {
                System.out.println(i + " buzz");
            } else {
                System.out.println(i);
            }
        }

    }

}
