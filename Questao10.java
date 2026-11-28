public class Questao10 {
    public static int potenciaMultiplicacao(int x, int k) {
        if (k == 0) {
            return 1;
        }
        return x * potenciaMultiplicacao(x, k - 1);
    }

    public static void main(String[] args) {
        System.out.println(potenciaMultiplicacao(3, 4));
    }
}