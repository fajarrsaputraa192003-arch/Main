/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.manajemenperpustakaan;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author Sani Rahmatani
 */

public class Main {
    
    // List untuk menyimpan objek Buku
    private static List<Buku> daftarBuku = new ArrayList<>();
    // List untuk menyimpan objek Peminjaman
    private static List<Peminjaman> daftarPeminjaman = new ArrayList<>();
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int pilihan;

        // ** DATA AWAL (DEMO) **
        // Tambah data awal
        Anggota anggota1 = new Anggota("242011009", "Fajar Saputra", "089684559433");
        
        // Object dari Subclass: Inheritance
        Buku buku1 = new BukuFiksi("Misteri Gunung", "Andi", 2020, "Thriller");
        Buku buku2 = new BukuNonFiksi("Pemrograman Java", "Budi", 2023, "Informatika");
        
        daftarBuku.add(buku1); // Objek Buku 1
        daftarBuku.add(buku2); // Objek Buku 2
        
        // Peminjaman (Relasi Composition)
        Peminjaman pinjam1 = new Peminjaman("P001", anggota1, buku1, 7);
        daftarPeminjaman.add(pinjam1);
        
        // Komentar: Program dimulai dengan Menu
        do {
            tampilkanMenu();
            System.out.print("Pilih menu: ");
            try {
                pilihan = Integer.parseInt(scanner.nextLine());
                switch (pilihan) {
                    case 1:
                        tambahDataBuku(scanner); // Tambah data
                        break;
                    case 2:
                        tampilkanDataBuku(); // Tampilkan data
                        break;
                    case 3:
                        cariDataBuku(scanner); // Cari data
                        break;
                    case 4:
                        ubahStatusBuku(scanner); // Ubah data (simulasi status)
                        break;
                    case 5:
                        cekStatusDataPeminjaman(); // Cek status data
                        break;
                    case 6:
                        System.out.println("Terima kasih! Program selesai.");
                        break;
                    default:
                        System.out.println("Pilihan tidak valid.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka.");
                pilihan = 0;
            }
        } while (pilihan != 6);
        
        scanner.close();
    }
    
    // Method untuk menampilkan menu
    private static void tampilkanMenu() {
        System.out.println("\n===== MANAJEMEN PERPUSTAKAAN =====");
        System.out.println("1. Tambah Data Buku");
        System.out.println("2. Tampilkan Semua Data Buku");
        System.out.println("3. Cari Data Buku berdasarkan Judul");
        System.out.println("4. Ubah Status Buku (Kembalikan)");
        System.out.println("5. Cek Data Peminjaman");
        System.out.println("6. Keluar dari Program");
        System.out.println("==================================");
    }
    
    // Implementasi Method 1: Tambah data (sederhana)
    private static void tambahDataBuku(Scanner scanner) {
        // Komentar: Penerapan pembuatan objek dari Subclass (Inheritance)
        System.out.println("\n--- TAMBAH DATA BUKU ---");
        System.out.print("Judul: ");
        String judul = scanner.nextLine();
        System.out.print("Penulis: ");
        String penulis = scanner.nextLine();
        System.out.print("Tahun Terbit: ");
        int tahun = Integer.parseInt(scanner.nextLine());
        System.out.print("Jenis (F/NF): ");
        String jenis = scanner.nextLine().toUpperCase();
        
        Buku bukuBaru;
        if (jenis.equals("F")) {
            System.out.print("Genre Fiksi: ");
            String genre = scanner.nextLine();
            bukuBaru = new BukuFiksi(judul, penulis, tahun, genre);
        } else if (jenis.equals("NF")) {
            System.out.print("Bidang Ilmu Non-Fiksi: ");
            String bidang = scanner.nextLine();
            bukuBaru = new BukuNonFiksi(judul, penulis, tahun, bidang);
        } else {
            System.out.println("Jenis buku tidak valid. Menggunakan jenis Umum.");
            bukuBaru = new Buku(judul, penulis, tahun); 
        }
        
        daftarBuku.add(bukuBaru);
        System.out.println("\nBuku '" + judul + "' berhasil ditambahkan.");
    }
    
    // Implementasi Method 2: Tampilkan data
    private static void tampilkanDataBuku() {
        // Komentar: Penerapan Method dari Superclass dan Subclass
        if (daftarBuku.isEmpty()) {
            System.out.println("\nBelum ada data buku.");
            return;
        }
        System.out.println("\n--- DAFTAR SEMUA BUKU ---");
        for (int i = 0; i < daftarBuku.size(); i++) {
            System.out.println("\n[Buku ke-" + (i + 1) + "]");
            daftarBuku.get(i).tampilkanInfo();
        }
    }
    
    // Implementasi Method 3: Cari data
    private static void cariDataBuku(Scanner scanner) {
        // Komentar: Penerapan Getter untuk mengakses atribut (Encapsulation)
        System.out.print("\nMasukkan judul buku yang dicari: ");
        String judulCari = scanner.nextLine();
        boolean ditemukan = false;
        
        for (Buku buku : daftarBuku) {
            if (buku.getJudul().equalsIgnoreCase(judulCari)) {
                System.out.println("\n--- BUKU DITEMUKAN ---");
                buku.tampilkanInfo();
                ditemukan = true;
                break;
            }
        }
        
        if (!ditemukan) {
            System.out.println("Buku dengan judul '" + judulCari + "' tidak ditemukan.");
        }
    }
    
    // Implementasi Method 4: Ubah data (Simulasi Pengembalian/Ubah Status)
    private static void ubahStatusBuku(Scanner scanner) {
        // Komentar: Penerapan Setter untuk mengubah status (Encapsulation)
        System.out.print("\nMasukkan Kode Peminjaman buku yang dikembalikan: ");
        String kodeCari = scanner.nextLine();
        boolean ditemukan = false;
        
        for (Peminjaman pinjam : daftarPeminjaman) {
            if (pinjam.getKodePeminjaman().equalsIgnoreCase(kodeCari)) {
                // Mengubah status buku melalui objek Peminjaman
                pinjam.kembalikanBuku();
                // Opsional: hapus dari daftar peminjaman
                // daftarPeminjaman.remove(pinjam); 
                ditemukan = true;
                break;
            }
        }
        
        if (!ditemukan) {
            System.out.println("Peminjaman dengan kode '" + kodeCari + "' tidak ditemukan.");
        }
    }
    
    // Implementasi Method 5: Cek status data (Peminjaman)
    private static void cekStatusDataPeminjaman() {
        // Komentar: Menampilkan relasi antar kelas
        if (daftarPeminjaman.isEmpty()) {
            System.out.println("\nTidak ada data peminjaman aktif.");
            return;
        }
        System.out.println("\n--- DATA PEMINJAMAN AKTIF ---");
        for (Peminjaman pinjam : daftarPeminjaman) {
            pinjam.tampilkanDataPeminjaman();
            System.out.println("---------------------------------");
        }
    }
}
