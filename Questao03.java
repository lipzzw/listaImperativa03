public class Questao03 {
    public static void bubbleSortDecrescente(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] < arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        if (sc.hasNextInt()) {
            int n = sc.nextInt();
            int[] avaliacoes = new int[n];
            for (int i = 0; i < n; i++) {
                avaliacoes[i] = sc.nextInt();
            }

            bubbleSortDecrescente(avaliacoes);

            System.out.print("Avaliacoes ordenadas:");
            for (int av : avaliacoes) {
                System.out.print(" " + av);
            }
            System.out.println();
            System.out.println("Melhor avaliacao: " + avaliacoes[0]);
            System.out.println("Pior avaliacao: " + avaliacoes[n - 1]);
        }
        sc.close();
    }
}