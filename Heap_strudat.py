import pandas as pd
import heapq
import os

class Node:
    def __init__(self, id, nama):
        self.id = id
        self.nama = nama

    # Diperlukan agar heapq bisa membandingkan objek berdasarkan ID
    def __lt__(self, other):
        return self.id < other.id

    def __repr__(self):
        return f"ID: {self.id} | Nama: {self.nama}"

class MaxNode(Node):
    # Wrapper untuk Max-Heap (membalikkan logika perbandingan)
    def __lt__(self, other):
        return self.id > other.id

# Inisialisasi Storage
min_heap = []
max_heap = []

def tambah_data(idx, nama, show_message=False):
    # Buat dua objek berbeda untuk masing-masing heap
    node_min = Node(idx, nama)
    node_max = MaxNode(idx, nama)
    
    heapq.heappush(min_heap, node_min)
    heapq.heappush(max_heap, node_max)
    
    if show_message:
        print(f"Data {idx} berhasil ditambahkan.")

def hapus_data(target_heap, partner_heap, label):
    if not target_heap:
        print(f"{label} sudah kosong.")
        return

    # 1. Pop dari heap target
    removed_node = heapq.heappop(target_heap)
    
    # 2. Cari dan hapus ID yang sama di heap pasangan
    # Kita cari berdasarkan ID karena objeknya berbeda class (Node vs MaxNode)
    for i, node in enumerate(partner_heap):
        if node.id == removed_node.id:
            partner_heap.pop(i)
            heapq.heapify(partner_heap) # Re-order heap setelah pop manual
            break
            
    print(f"Berhasil menghapus {removed_node} dari sistem.")

def tampilkan_urut(h_type="min"):
    # Gunakan copy agar heap asli tidak rusak saat proses pop
    temp_heap = list(min_heap) if h_type == "min" else list(max_heap)
    heapq.heapify(temp_heap)
    
    label = "Ascending (Min-Heap)" if h_type == "min" else "Descending (Max-Heap)"
    print(f"\n--- Data {label} ---")
    
    if not temp_heap:
        print("Heap kosong.")
        return

    while temp_heap:
        item = heapq.heappop(temp_heap)
        print(item)

def load_data_auto(file_name):
    if os.path.exists(file_name):
        try:
            # Sesuai gambar image_d36b59.png, menggunakan read_csv
            df = pd.read_csv(file_name)
            count = 0
            for _, row in df.iterrows():
                tambah_data(int(row['id']), str(row['nama']), show_message=False)
                count += 1
            print(f">>> System: Berhasil memuat {count} data dari {file_name}")
        except Exception as e:
            print(f">>> System: Gagal membaca file. Error: {e}")
    else:
        print(f">>> System: File {file_name} tidak ditemukan. Memulai dengan heap kosong.")

def main():
    # Load data otomatis saat start
    load_data_auto("data100.xlsx-data_barang.csv")

    while True:
        print("\n=== MENU HEAP PYTHON ===")
        print("1. Tambah Data Baru")
        print("2. Tampilkan Ascending (min-heap)")
        print("3. Tampilkan Descending")
        print("4. Hapus Root Min-Heap")
        print("5. Hapus Root Max-Heap")
        print("0. Keluar")
        
        pilihan = input("Pilih menu: ")

        if pilihan == '1':
            try:
                idx = int(input("Masukkan ID: "))
                nama = input("Masukkan Nama: ")
                tambah_data(idx, nama, True)
            except ValueError:
                print("ID harus berupa angka!")
        elif pilihan == '2':
            tampilkan_urut("min")
        elif pilihan == '3':
            tampilkan_urut("max")
        elif pilihan == '4':
            hapus_data(min_heap, max_heap, "Min-Heap")
        elif pilihan == '5':
            hapus_data(max_heap, min_heap, "Max-Heap")
        elif pilihan == '0':
            print("Keluar...")
            break
        else:
            print("Pilihan tidak valid.")

if __name__ == "__main__":
    main()