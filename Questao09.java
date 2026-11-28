public class Questao09 {
    public static double somaInversos(int n) {
        if (n == 1) {
            return 1.0;
        }
        return (1.0 / n) + somaInversos(n - 1);
    }

    public static void main(String[] args) {
        System.out.println(somaInversos(4));
    }
}