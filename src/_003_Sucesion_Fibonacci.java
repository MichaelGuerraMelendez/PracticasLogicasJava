public class _003_Sucesion_Fibonacci {
    public _003_Sucesion_Fibonacci() {
    }

    public static void main(String[] args) {
        long x = 0L;
        long y = 1L;

        for(int i = 0; i < 50; ++i) {
            System.out.println(x);
            long acumulador = x + y;
            x = y;
            y = acumulador;
        }

    }
}
