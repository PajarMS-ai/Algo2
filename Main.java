import java.io.*;
import java.util.*;

public class Main {
    private static final String FILE_NAME = "mahasiswa.txt";
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int pilihan;

        do {
            System.out.println("\n=== PROGRAM DATA MAHASISWA ===");
            System.out.println("1. Input dan Simpan Data ke File");
            System.out.println("2. Tampilkan Data dari File");
            System.out.println("3. Pencarian Rekursif (berdasarkan NIM)");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");

            pilihan = scanner.nextInt();
            scanner.nextLine(); // buang newline

            switch (pilihan) {
                case 1 -> inputAndSave();
                case 2 -> readAndDisplay();
                case 3 -> recursiveSearchMenu();
                case 4 -> System.out.println("Keluar program...");
                default -> System.out.println("Pilihan tidak valid!");
            }

        } while (pilihan != 4);
    }

    // ===============================
    // 1. INPUT DAN SIMPAN DATA
    // ===============================
    public static void inputAndSave() {
        try {
            System.out.print("Masukkan NIM : ");
            String nim = scanner.nextLine();
            System.out.print("Masukkan Nama: ");
            String nama = scanner.nextLine();
            System.out.print("Masukkan Umur: ");
            int umur = scanner.nextInt();
            System.out.print("Masukkan IPK : ");
            double ipk = scanner.nextDouble();
            scanner.nextLine(); // buang newline

            Mahasiswa mhs = new Mahasiswa(nim, nama, umur, ipk);

            try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME, true))) {
                writer.println(mhs.toString());
                System.out.println("Data berhasil disimpan!");
            }

        } catch (Exception e) {
            System.out.println("Terjadi kesalahan saat menyimpan data!");
        }
    }

    // ===============================
    // 2. TAMPILKAN DATA
    // ===============================
    public static void readAndDisplay() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            System.out.println("\n=== DATA MAHASISWA ===");

            while ((line = reader.readLine()) != null) {
                String[] data = line.split(";");
                System.out.println("NIM : " + data[0]);
                System.out.println("Nama: " + data[1]);
                System.out.println("Umur: " + data[2]);
                System.out.println("IPK : " + data[3]);
                System.out.println("---------------------------");
            }

        } catch (FileNotFoundException e) {
            System.out.println("File belum ditemukan. Silakan input data dahulu.");
        } catch (IOException e) {
            System.out.println("Terjadi kesalahan saat membaca file.");
        }
    }

    // ===============================
    // 3. MENU REKURSIF SEARCH
    // ===============================
    public static void recursiveSearchMenu() {
        List<String> list = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                list.add(line);
            }
        } catch (IOException e) {
            System.out.println("Gagal membaca file!");
            return;
        }

        System.out.print("Masukkan NIM yang dicari: ");
        String nim = scanner.nextLine();

        int result = recursiveSearch(list, nim, 0);

        if (result == -1) {
            System.out.println("Data tidak ditemukan.");
        } else {
            System.out.println("Data ditemukan pada baris ke-" + (result + 1));
            System.out.println("Isi data: " + list.get(result));
        }
    }

    // ===============================
    // 4. METHOD REKURSIF
    // ===============================
    public static int recursiveSearch(List<String> list, String nim, int index) {
        if (index >= list.size()) return -1;

        String[] data = list.get(index).split(";");
        if (data[0].equals(nim)) return index;

        return recursiveSearch(list, nim, index + 1);
    }
}


