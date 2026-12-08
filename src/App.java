
public class App {

    public static void main(String[] args) {
        runEjemplo1();
    }

    private static void runEjemplo1() {
        int num = 5;
        int res = sumaEnteros(num);
        System.out.println("La suma de enteros del numero " + num + " es " + res);
    }

    private static int sumaEnteros(int num) {
        if (num == 1) {
            return 1;
        }

        int res = num + sumaEnteros(num - 1);
        System.out.println(res);
        return res;
    }
}
