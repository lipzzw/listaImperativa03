import java.util.Locale;
import java.util.Scanner;

public class Questao02 {
    public static void selectionSort(double[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }
            double temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;
        }
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        if (sc.hasNextInt()) {
            int s = sc.nextInt();
            for (int i = 1; i <= s; i++) {
                int n = sc.nextInt();
                double[] precos = new double[n];
                for (int j = 0; j < n; j++) {
                    precos[j] = sc.nextDouble();
                }

                selectionSort(precos);

                System.out.print("Precos ordenados da secao " + i + ":");
                for (double preco : precos) {
                    System.out.printf(" %.2f", preco);
                }
                System.out.println();
                System.out.printf("Preco mais barato da secao %d: %.2f%n", i, precos[0]);
                System.out.printf("Preco mais caro da secao %d: %.2f%n", i, precos[n - 1]);
            }
        }
        sc.close();
    }
}