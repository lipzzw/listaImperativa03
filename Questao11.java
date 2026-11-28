public class Questao11 {
    public static int tribonacci(int n) {
        if (n == 0 || n == 1) {
            return 0;
        }
        if (n == 2) {
            return 1;
        }
        return tribonacci(n - 1) + tribonacci(n - 2) + tribonacci(n - 3);
    }

    public static int mostrarERetornarTribonacci(int n) {
        int resultado = tribonacci(n);
        System.out.println(resultado);
        return resultado;
    }

    public static void main(String[] args) {
        mostrarERetornarTribonacci(6);
    }
}