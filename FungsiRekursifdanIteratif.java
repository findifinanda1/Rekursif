import java.util.Scanner;

public class FungsiRekursifdanIteratif {

    public static int totalIteratif(int[] data, int n) {
        int total = 0;
        for (int i = 0; i < n; i++) {
            total += data[i];
        }
        return total;
    }

    public static int totalRekursif(int[] data, int index) {
        if (index == data.length) {
            return 0;
        }
        return data[index] + totalRekursif(data, index + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah angka yang ingin dihitung (N): ");
        int N = sc.nextInt();

        int[] angka = new int[N];

        for (int i = N - 1; i >= 0; i--) {
            System.out.print("Masukkan angka ke-" + (i + 1) + ": ");
            angka[i] = sc.nextInt();
        }

        int totalIter = totalIteratif(angka, N);

        int totalRek = totalRekursif(angka, 0);

        System.out.println("\nTotal (versi iteratif) : " + totalIter);
        System.out.println("Total (versi rekursif) : " + totalRek);
    }
}
