public class App {
    public static void main(String[] args) throws Exception {
        long num = Long.parseLong(System.console().readLine("Introduce un número: "));
        int longitud = 0;
        long aux = num;
        while (aux != 0) {
            longitud++;
            aux /= 10;
        }

        int numUltimo = (int) (num % Math.pow(10, longitud - (longitud - 1)));
        long aux1 = (long) (numUltimo * Math.pow(10, longitud - 1));
        num = num / 10 + aux1;

        System.out.printf("El número resultado es %d.", num);
    }
}
