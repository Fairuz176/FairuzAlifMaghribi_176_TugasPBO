/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tugas.pbo;

/**
 *
 * @author ASUS
 */
import java.util.Scanner;

public class Tiket {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        abstrak[] daftarTiket = new abstrak[100];
        int jumlah = 0;

        while (true) {

            System.out.println("\n=== TERMINAL LOKET OOP TIX ===");
            System.out.println("1. Tambah Tiket");
            System.out.println("2. Lihat Tiket");
            System.out.print("Pilih: ");
            int pilih = input.nextInt();
            input.nextLine();

            if (pilih == 2) {
                break;
            }

            try {
                System.out.println("\n=== TERMINAL LOKET OOP TIX ===");
                System.out.println("\n--- Input Tiket Ke-" + (jumlah + 1) + " ---");
                System.out.print("Kode Booking (Awali 'TIX'): ");
                String kode = input.nextLine();

                System.out.print("Tanggal (DD/MM/YYYY)      : ");
                String tanggal = input.nextLine();

                System.out.print("Waktu Keberangkatan       : ");
                String waktu = input.nextLine();

                System.out.print("Stasiun Tujuan            : ");
                String tujuan = input.nextLine();

                System.out.print("Harga Dasar (Rp)          : ");
                double harga = input.nextDouble();
                input.nextLine();

                System.out.println("Kelas:");
                System.out.println("1. Ekonomi");
                System.out.println("2. Eksekutif");
                System.out.println("3. Luxury");
                System.out.print("Pilih: ");
                int jenis = input.nextInt();
                input.nextLine();

                jadwal jadwal = new jadwal(tanggal, waktu, tujuan);

                abstrak tiket;

                switch (jenis) {
                    case 1 -> tiket = new tiketekonomi(kode, jadwal, harga);
                    case 2 -> tiket = new tiketeksekutif(kode, jadwal, harga);
                    case 3 -> tiket = new tiketluxury(kode, jadwal, harga);
                    default -> {
                        System.out.println("Pilihan kelas tidak valid!");
                        continue;
                    }
                }

                if (jumlah < 100) {
                    daftarTiket[jumlah++] = tiket;
                    System.out.println("[INFO] Tiket berhasil diterbitkan!");
                }

            } catch (tiketdatainvalidexception e) {
                System.out.println("[ERROR SISTEM] Input harga/kelas harus berupa angka! " + e.getMessage());
            }

        }

        System.out.println("=========================================");
        System.out.println("            REKAPITULASI TIKET           ");
        System.out.println("=========================================");

        if (jumlah <= 0) {
            System.out.println("Belum ada tiket yang diterbitkan.");
            System.out.println("Sesi loket diakhiri.");
        }
        
        for (int i = 0; i < jumlah; i++) {

            abstrak t = daftarTiket[i];

            System.out.println("Kode Booking : " + t.getKodeTiket());
            System.out.println("Jadwal       : " + t.getDetailJadwal());
            System.out.println("Total Harga  : " + t.hitungHarga());

            if (t instanceof tiketeksekutif) {
            System.out.println("Fasilitas    : Makan Siang");
} 
            else if (t instanceof tiketluxury) {
            System.out.println("Fasilitas    : Makan + Kursi Pijat");
}
            System.out.println("-----------------------------------------");
        }
    }
}