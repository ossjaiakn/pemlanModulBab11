package PraktikumPemlan.Bab11;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class BinarySearchTim {

    static class Pemain {
        int tinggiBadan;
        int beratBadan;

        Pemain(int tinggiBadan, int beratBadan) {
            this.tinggiBadan = tinggiBadan;
            this.beratBadan = beratBadan;
        }

        @Override
        public String toString() {
            return "tinggi=" + tinggiBadan + " cm berat=" + beratBadan + " kg";
        }
    }

    // HITUNG KEMUNCULAN (BINARY SEARCH)
    static int hitungKemunculan(ArrayList<Pemain> daftar, boolean pakaiTinggi, int target) {

        int kiri = 0;
        int kanan = daftar.size() - 1;
        int indeksPertama = -1;

        // cari posisi pertama
        while (kiri <= kanan) {
            int tengah = (kiri + kanan) / 2;
            int nilai = pakaiTinggi ? daftar.get(tengah).tinggiBadan : daftar.get(tengah).beratBadan;

            if (nilai == target) {
                indeksPertama = tengah;
                kanan = tengah - 1;
            } else if (nilai < target) {
                kiri = tengah + 1;
            } else {
                kanan = tengah - 1;
            }
        }

        if (indeksPertama == -1) return 0;

        // cari posisi terakhir
        kiri = 0;
        kanan = daftar.size() - 1;
        int indeksTerakhir = -1;

        while (kiri <= kanan) {
            int tengah = (kiri + kanan) / 2;
            int nilai = pakaiTinggi ? daftar.get(tengah).tinggiBadan : daftar.get(tengah).beratBadan;

            if (nilai == target) {
                indeksTerakhir = tengah;
                kiri = tengah + 1;
            } else if (nilai < target) {
                kiri = tengah + 1;
            } else {
                kanan = tengah - 1;
            }
        }

        return indeksTerakhir - indeksPertama + 1;
    }

    // BINARY SEARCH CEK KEBERADAAN
    static boolean cariDenganBinarySearch(ArrayList<Integer> daftar, int target) {

        int kiri = 0;
        int kanan = daftar.size() - 1;

        while (kiri <= kanan) {
            int tengah = (kiri + kanan) / 2;

            if (daftar.get(tengah) == target) return true;
            else if (daftar.get(tengah) < target) kiri = tengah + 1;
            else kanan = tengah - 1;
        }

        return false;
    }

    
    public static void main(String[] args) {

        // ================= TIM A =================
        ArrayList<Pemain> timA = new ArrayList<>();
        timA.add(new Pemain(168, 50));
        timA.add(new Pemain(170, 60));
        timA.add(new Pemain(165, 56));
        timA.add(new Pemain(168, 55));
        timA.add(new Pemain(172, 60));
        timA.add(new Pemain(170, 70));
        timA.add(new Pemain(169, 66));
        timA.add(new Pemain(165, 56));
        timA.add(new Pemain(171, 72));
        timA.add(new Pemain(166, 56));

        // ================= TIM B =================
        ArrayList<Pemain> timB = new ArrayList<>();
        timB.add(new Pemain(170, 66));
        timB.add(new Pemain(167, 60));
        timB.add(new Pemain(165, 59));
        timB.add(new Pemain(166, 58));
        timB.add(new Pemain(168, 58));
        timB.add(new Pemain(175, 71));
        timB.add(new Pemain(172, 68));
        timB.add(new Pemain(171, 68));
        timB.add(new Pemain(168, 65));
        timB.add(new Pemain(169, 60));

        // TAMPILKAN DATA 
        System.out.println("DATA TIM A");
        for (Pemain p : timA) System.out.println(p);

        System.out.println("\nDATA TIM B");
        for (Pemain p : timB) System.out.println(p);

        // SORT TIM B BERDASARKAN TINGGI
        Collections.sort(timB, Comparator.comparingInt(p -> p.tinggiBadan));

        System.out.println("\nTIM B - CARI TINGGI BADAN");
        int[] targetTinggi = {168, 160};

        for (int t : targetTinggi) {
            int hasil = hitungKemunculan(timB, true, t);
            System.out.println("Tinggi " + t + " cm = " + hasil + " orang");
        }

        // SORT TIM A BERDASARKAN BERAT 
        Collections.sort(timA, Comparator.comparingInt(p -> p.beratBadan));

        System.out.println("\nTIM A - CARI BERAT BADAN");
        int[] targetBerat = {56, 53};

        for (int b : targetBerat) {
            int hasil = hitungKemunculan(timA, false, b);
            System.out.println("Berat " + b + " kg = " + hasil + " orang");
        }

        // PERBANDINGAN TIM A DAN TIM B 
        System.out.println("\nPERBANDINGAN TIM A DAN TIM B");

        ArrayList<Integer> daftarTinggiB = new ArrayList<>();
        ArrayList<Integer> daftarBeratB = new ArrayList<>();

        for (Pemain p : timB) {
            daftarTinggiB.add(p.tinggiBadan);
            daftarBeratB.add(p.beratBadan);
        }

        Collections.sort(daftarTinggiB);
        Collections.sort(daftarBeratB);

        boolean ditemukan = false;

        for (Pemain p : timA) {
            boolean samaTinggi = cariDenganBinarySearch(daftarTinggiB, p.tinggiBadan);
            boolean samaBerat = cariDenganBinarySearch(daftarBeratB, p.beratBadan);

            if (samaTinggi || samaBerat) {
                ditemukan = true;
                System.out.print("Pemain -> ");

                if (samaTinggi) System.out.print("tinggi sama ");
                if (samaBerat) System.out.print("berat sama");

                System.out.println();
            }
        }

        if (!ditemukan) {
            System.out.println("Tidak ada data yang sama.");
        }
    }
}