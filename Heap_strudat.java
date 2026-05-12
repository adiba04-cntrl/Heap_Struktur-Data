import java.io.*;
import java.util.*;

class Mahasiswa {
    int id;
    String nama;

    public Mahasiswa(int id, String nama) {
        this.id = id;
        this.nama = nama;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Nama: " + nama;
    }
}

public class Heap_strudat{
    private static PriorityQueue<Mahasiswa> minHeap = new PriorityQueue<>(Comparator.comparingInt(m -> m.id));
    private static PriorityQueue<Mahasiswa> maxHeap = new PriorityQueue<>((m1, m2) -> Integer.compare(m2.id, m1.id));

    public static void main(String[] args) {
        // --- AUTO LOAD DATA SAAT STARTUP ---
        loadDataCSV("data100.xlsx-data_barang.csv");
        // ------------------------------------

        Scanner scanner = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n=== MENU HEAP STRUDAT ===");
            System.out.println("1. Tambah Data Baru (Manual)");
            System.out.println("2. Tampilkan Ascending (Min-Heap)");
            System.out.println("3. Tampilkan Descending (Max-Heap)");
            System.out.println("4. Hapus Root Min-Heap");
            System.out.println("5. Hapus Root Max-Heap");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            
            while (!scanner.hasNextInt()) { // Validasi jika user input bukan angka
                System.out.println("Input harus angka!");
                scanner.next();
            }
            pilihan = scanner.nextInt();
            scanner.nextLine(); 

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Masukkan Nama: ");
                    String nama = scanner.nextLine();
                    tambahData(id, nama, true);
                    break;
                case 2:
                    tampilkanUrut(new PriorityQueue<>(minHeap), "Ascending");
                    break;
                case 3:
                    tampilkanUrut(new PriorityQueue<>(maxHeap), "Descending");
                    break;
                case 4:
                    hapusRoot(minHeap, maxHeap, "Min-Heap");
                    break;
                case 5:
                    hapusRoot(maxHeap, minHeap, "Max-Heap");
                    break;
                case 0:
                    System.out.println("Keluar program...");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 0);
    }

    private static void tambahData(int id, String nama, boolean showMessage) {
        Mahasiswa m = new Mahasiswa(id, nama);
        minHeap.add(m);
        maxHeap.add(m);
        if (showMessage) System.out.println("Data berhasil ditambahkan.");
    }

    private static void tampilkanUrut(PriorityQueue<Mahasiswa> tempHeap, String label) {
        System.out.println("\n--- Menampilkan Data " + label + " ---");
        if (tempHeap.isEmpty()) {
            System.out.println("Heap kosong.");
            return;
        }
        while (!tempHeap.isEmpty()) {
            System.out.println(tempHeap.poll());
        }
    }

    private static void hapusRoot(PriorityQueue<Mahasiswa> targetHeap, PriorityQueue<Mahasiswa> partnerHeap, String label) {
        Mahasiswa removed = targetHeap.poll(); 
        
        if (removed != null) {
            partnerHeap.remove(removed); 
            
            System.out.println("Berhasil menghapus " + removed + " dari sistem.");
        } else {
            System.out.println(label + " kosong.");
        }
    }

    private static void loadDataCSV(String fileName) {
        int count = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            boolean isHeader = true;
            while ((line = br.readLine()) != null) {
                if (isHeader) { isHeader = false; continue; }
                
                String[] data = line.split(","); 
                if (data.length >= 2) {
                    try {
                        int id = Integer.parseInt(data[0].trim());
                        String nama = data[1].trim();
                        tambahData(id, nama, false); // false agar tidak spam message
                        count++;
                    } catch (NumberFormatException e) {
                        // Lewati baris jika ID bukan angka
                    }
                }
            }
            System.out.println(">>> System: Berhasil memuat " + count + " data dari file CSV.");
        } catch (IOException e) {
            System.out.println(">>> System Warning: File " + fileName + " tidak ditemukan. Memulai dengan heap kosong.");
        }
    }
}