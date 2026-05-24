package PraktikumPemlan.Bab11;

import java.util.*;

public class DataAnggotaTimFutsal{
    public static void main(String[] args) {
        // Data Tim A
        System.out.println("Data Tim A");
        Integer[] tinggiBadanA = {168, 170, 165, 168, 172, 170, 169, 165, 171, 166};
        Integer[] beratBadanA = {50, 60, 56, 55, 60, 70, 66, 56, 72, 56};

        System.out.print("Tinggi badan Tim A yang belum diurutkan: ");
        for (int i : tinggiBadanA) {
            System.out.printf("%d ", i);
        }
        System.out.println("");

        System.out.print("Berat badan Tim A yang belum diurutkan: ");
        for (int i : beratBadanA) {
            System.out.printf("%d, ", i);
        }
        System.out.println("");

        // List Tim A
        List<Integer> listTinggiBadanA = Arrays.asList(tinggiBadanA);
        List<Integer> listBeratBadanA = Arrays.asList(beratBadanA);

        // Mengurutkan data
        Collections.sort(listTinggiBadanA);
        Collections.sort(listBeratBadanA);

        // Urutan Tinggi Badan A
        System.out.print("Data tinggi badan Tim A yang sudah diurutkan(Ascending): ");
        for (int i : listTinggiBadanA) {
            System.out.printf("%d, ", i);
        }
        System.out.println("");

        Collections.reverse(listTinggiBadanA);
        System.out.print("Data tinggi badan Tim A yang sudah diurutkan(Descending): ");
        for (int i : listTinggiBadanA) {
            System.out.printf("%d, ", i);
        }
        System.out.println("");

        // Urutan Berat Badan A
        System.out.print("Data berat badan Tim A yang sudah diurutkan(Ascending): ");
        for (int i : listBeratBadanA) {
            System.out.printf("%d, ", i);
        }
        System.out.println("");

        Collections.reverse(listBeratBadanA);
        System.out.print("Data berat badan Tim A yang sudah diurutkan(Descending): ");
        for (int i : listBeratBadanA) {
            System.out.printf("%d, ", i);
        }
        System.out.println("");

        // Max & Min Tinggi Badan A
        System.out.println("Tinggi badan maksimum dari Tim A: " + Collections.max(listTinggiBadanA) +
                            "\nTinggi badan minimum dari Tim A: " + Collections.min(listTinggiBadanA));
                            
        // Max & Min Berat Badan A
        System.out.println("Berat badan maksimum dari Tim A: " + Collections.max(listBeratBadanA) + 
                            "\nBerat badan minimum dari Tim A: " + Collections.min(listBeratBadanA));
        System.out.println("");


        // Data Tim B
        System.out.println("Data Tim B");
        Integer[] tinggiBadanB = {170, 167, 165, 166, 168, 175, 172, 171, 168, 169};
        Integer[] beratBadanB = {66, 60, 59, 58, 58, 71, 68, 68, 65, 60};

        System.out.print("Tinggi badan Tim B yang belum diurutkan: ");
        for (int i : tinggiBadanB) {
            System.out.printf("%d ", i);
        }
        System.out.println("");

        System.out.print("Berat badan Tim B yang belum diurutkan: ");
        for (int i : beratBadanB) {
           System.out.printf("%d ", i);
        }
        System.out.println("");

        // List Tim b
        List<Integer> listTinggiBadanB = Arrays.asList(tinggiBadanB);
        List<Integer> listBeratBadanB = Arrays.asList(beratBadanB);

        // Mengurutkan data
        Collections.sort(listTinggiBadanB);
        Collections.sort(listBeratBadanB);

        // Urutan Tinggi Badan B
        System.out.print("Data tinggi badan Tim B yang sudah diurutkan(Ascending): ");
        for (int i : listTinggiBadanB) {
            System.out.printf("%d, ", i);
        }
        System.out.println("");
        
        Collections.reverse(listTinggiBadanB);
        System.out.print("Data tinggi badan Tim B yang sudah diurutkan(Descending): ");
        for (int i : listTinggiBadanB) {
            System.out.printf("%d, ", i);
        }
        System.out.println("");

        // Urutan Berat Badan B
        System.out.print("Data berat badan Tim B yang sudah diurutkan(Ascending): ");
        for (int i : listBeratBadanB) {
            System.out.printf("%d, ", i);
        }
        System.out.println("");

        Collections.reverse(listBeratBadanB);
        System.out.print("Data tinggi badan Tim B yang sudah diurutkan(Descending): ");
        for (int i : listBeratBadanB) {
            System.out.printf("%d, ", i);
        }
        System.out.println("");

        // Max & Min Tinggi Badan B
        System.out.println("Tinggi badan maksimum dari Tim B: " + Collections.max(listTinggiBadanB) +
                            "\nTinggi badan minimum dari Tim B: " + Collections.min(listTinggiBadanB));
                            
        // Max & Min Berat Badan B
        System.out.println("Berat badan maksimum dari Tim B: " + Collections.max(listBeratBadanB) + 
                            "\nBerat badan minimum dari Tim B: " + Collections.min(listBeratBadanB));
        System.out.println("");


        // Tim C
        System.out.println("Data Tim C");
        Integer[] tinggiBadanC = new Integer[10];
        List<Integer> listTinggiBadanC = Arrays.asList(tinggiBadanC);
        Integer[] beratBadanC = new Integer[10];
        List<Integer> listBeratBadanC = Arrays.asList(beratBadanC);

        // Copy B to C
        Collections.copy(listTinggiBadanC, listTinggiBadanB);
        Collections.copy(listBeratBadanC, listBeratBadanB);

        System.out.println("Data tinggi badan Tim C: ");
        for (int i : listTinggiBadanC) {
            System.out.printf("%d ", i);
        }
        System.out.println("");

        System.out.println("Data berat badan Tim C: ");
        for (int i : listBeratBadanC) {
            System.out.printf("%d ", i);
        }
    }
}