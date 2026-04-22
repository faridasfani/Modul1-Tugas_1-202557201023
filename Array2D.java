package array2d;
import javax.swing.JOptionPane;
public class Array2D {
    public static void main(String[] args) {
      int nilai[][] = {
            {4, 6, 4, 2, 8, 4, 2, 10},
            {4, 6, 4, 2, 8, 4, 2, 10}
        };
        double total = 0;
        int putaran = 0;
        System.out.println("== Array Awal ==");
        // Menampilkan semua elemen + menghitung total
        for (int a = 0; a < nilai.length; a++) {
            for (int b = 0; b < nilai[a].length; b++) {
                System.out.print(nilai[a][b] + " ");
                total += nilai[a][b];
                putaran++;
            }
            System.out.print("\n");
        }
        System.out.println("Jumlah keseluruhan adalah\t: " + total +
                "\nRata-rata adalah\t\t: " + (total / putaran));

        // Input angka yang ingin diganti
        String gantiStr = JOptionPane.showInputDialog("Masukkan elemen yang ingin diganti:");
        int ganti = Integer.parseInt(gantiStr);
        int ditemukan = 0;
        String indeks = "";
        putaran = 0;
        // Mencari posisi angka
        for (int i = 0; i < nilai.length; i++) {
            for (int j = 0; j < nilai[i].length; j++) {
                if (nilai[i][j] == ganti) {
                    indeks += "(" + i + "," + j + ")\n";
                    putaran++;
                }
            }
        }
        if (putaran > 0) {
            JOptionPane.showMessageDialog(null,
                    "Elemen " + ganti + " berada pada indeks:\n" + indeks);
            // Input nilai baru
            String angkaBaruStr = JOptionPane.showInputDialog("Mau diganti dengan angka berapa?");
            int baru = Integer.parseInt(angkaBaruStr);

            // Mengganti nilai
            for (int i = 0; i < nilai.length; i++) {
                for (int j = 0; j < nilai[i].length; j++) {
                    if (nilai[i][j] == ganti) {
                        nilai[i][j] = baru;
                    }
                }
            }
        } else {
            JOptionPane.showMessageDialog(null,
                    "Elemen " + ganti + " tidak ditemukan pada array",
                    "ERROR",
                    JOptionPane.ERROR_MESSAGE);
        }
        // Menjumlahkan indeks ganjil
        total = 0;
        for (int a = 0; a < nilai.length; a++) {
            for (int b = 0; b < nilai[a].length; b++) {
                if (b % 2 == 1) {
                    total += nilai[a][b];
                }
            }
        }
        // Menampilkan array terbaru
        System.out.println("\n\n\n== Array Terbaru ==");
        for (int i = 0; i < nilai.length; i++) {
            for (int j = 0; j < nilai[i].length; j++) {
                System.out.print(nilai[i][j] + " ");
            }
            System.out.print("\n");
        }
        System.out.println("Jumlah indeks ganjil adalah\t: " + total);  
    }
    
}
