import java.util.Locale;
import java.util.Scanner;

public class Questao01 {
    public static void insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int chave = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > chave) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = chave;
        }
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        if (sc.hasNextInt()) {
            int p = sc.nextInt();
            for (int i = 1; i <= p; i++) {
                int n = sc.nextInt();
                int[] vendas = new int[n];
                for (int j = 0; j < n; j++) {
                    vendas[j] = sc.nextInt();
                }

                insertionSort(vendas);

                System.out.print("Vendas ordenadas do produto " + i + ":");
                for (int v : vendas) {
                    System.out.print(" " + v);
                }
                System.out.println();

                double mediana;
                if (n % 2 != 0) {
                    mediana = vendas[n / 2];
                } else {
                    mediana = (vendas[(n / 2) - 1] + vendas[n / 2]) / 2.0;
                }
                System.out.printf("Mediana das vendas do produto %d: %.1f%n", i, mediana);
            }
        }
        sc.close();
    }
}