import java.util.*;

public class KnapsackBacktracking {
    static int n;          // jumlah item
    static int W;          // kapasitas knapsack
    static int[] weight;   // berat tiap item
    static int[] value;    // nilai tiap item
    static int maxValue = 0; // solusi terbaik
    static boolean[] bestSelection; // item terpilih terbaik

    // Fungsi utama backtracking
    static void knapsack(int index, int currentWeight, 
                         int currentValue, boolean[] selected) {
        // Base case: semua item sudah dievaluasi
        if (index == n) {
            if (currentValue > maxValue) {
                maxValue = currentValue;
                bestSelection = selected.clone();
            }
            return;
        }

        // Pruning: hitung upper bound sisa item
        if (upperBound(index, currentWeight, currentValue) <= maxValue) {
            return; // potong cabang ini
        }

        // Pilihan 1: ambil item ke-index (jika muat)
        if (currentWeight + weight[index] <= W) {
            selected[index] = true;
            knapsack(index + 1,
                     currentWeight + weight[index],
                     currentValue + value[index],
                     selected);
        }

        // Pilihan 2: tidak ambil item ke-index
        selected[index] = false;
        knapsack(index + 1, currentWeight, currentValue, selected);
    }

    // Hitung upper bound dengan greedy fractional
    static int upperBound(int index, int currentWeight, int currentValue) {
        int bound = currentValue;
        int remainingCapacity = W - currentWeight;
        for (int i = index; i < n && remainingCapacity > 0; i++) {
            if (weight[i] <= remainingCapacity) {
                bound += value[i];
                remainingCapacity -= weight[i];
            } else {
                // Ambil sebagian (greedy)
                bound += (int)((double)value[i] / weight[i] * remainingCapacity);
                remainingCapacity = 0;
            }
        }
        return bound;
    }

    public static void main(String[] args) {
        // Studi Kasus: Sistem Optimasi Muatan Logistik
        // Seorang kurir memiliki tas dengan kapasitas 10 kg
        // dan harus memilih barang dengan nilai pengiriman tertinggi
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan kapasitas (kg): ");
        W = sc.nextInt();
        System.out.print("Masukkan jumlah paket: ");
        n = sc.nextInt();
        weight = new int[n];
        value  = new int[n];
        bestSelection = new boolean[n];
        System.out.println("Masukkan berat dan nilai setiap paket:");
        for (int i = 0; i < n; i++) {
            System.out.print("Paket " + (i+1) + " - Berat: ");
            weight[i] = sc.nextInt();
            System.out.print("Paket " + (i+1) + " - Nilai: ");
            value[i]  = sc.nextInt();
        }

        boolean[] selected = new boolean[n];
        long startTime = System.currentTimeMillis();
        knapsack(0, 0, 0, selected);
        long endTime = System.currentTimeMillis();

        System.out.println("\n=== HASIL OPTIMASI MUATAN LOGISTIK ===");
        System.out.println("Nilai maksimum: Rp " + maxValue + ".000");
        System.out.println("Paket yang diambil:");
        int totalW = 0;
        for (int i = 0; i < n; i++) {
            if (bestSelection[i]) {
                System.out.println("  Paket " + (i+1)
                    + " (Berat: " + weight[i] + " kg,"
                    + " Nilai: Rp " + value[i] + ".000)");
                totalW += weight[i];
            }
        }
        System.out.println("Total berat: " + totalW + " kg");
        System.out.println("Waktu eksekusi: " + (endTime - startTime) + " ms");
    }
}
