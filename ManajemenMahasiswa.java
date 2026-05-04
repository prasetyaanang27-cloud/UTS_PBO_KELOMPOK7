/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package UTS_PBO;

/**
 *
 * @author AnangPrasetya
 * NIM = 25104410010
 * Kelas = Teknik Informatika 2A
 */

import java.util.Scanner;

public class ManajemenMahasiswa {
    

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Array object maksimal 10
        Mahasiswa[] daftarMhs = new Mahasiswa[10];

        int jumlah = 0;
        int pilihan;

        do {

            System.out.println("\n=================================");
            System.out.println("     SISTEM DATA MAHASISWA");
            System.out.println("=================================");
            System.out.println("1. Tambah Mahasiswa");
            System.out.println("2. Tampilkan Semua Mahasiswa");
            System.out.println("3. Cari Mahasiswa Berdasarkan NIM");
            System.out.println("4. Tampilkan Mahasiswa Lulus");
            System.out.println("5. Naikkan Semester Semua");
            System.out.println("6. Keluar");
            System.out.println("=================================");

            System.out.print("Pilih menu : ");
            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {

                // TAMBAH MAHASISWA
                case 1:

                    if (jumlah >= 10) {
                        System.out.println("Array penuh!");
                        break;
                    }

                    String nim;
                    String nama;
                    String jurusan;
                    int semester;
                    double ipk;

                    // Validasi NIM
                    do {
                        System.out.print("Masukkan NIM : ");
                        nim = input.nextLine();

                        if (nim.isEmpty()) {
                            System.out.println("NIM tidak boleh kosong!");
                        }

                    } while (nim.isEmpty());

                    System.out.print("Masukkan Nama : ");
                    nama = input.nextLine();

                    System.out.print("Masukkan Jurusan : ");
                    jurusan = input.nextLine();

                    // Validasi semester
                    do {
                        System.out.print("Masukkan Semester (1-8) : ");
                        semester = input.nextInt();

                        if (semester < 1 || semester > 8) {
                            System.out.println("Semester harus 1 - 8!");
                        }

                    } while (semester < 1 || semester > 8);

                    // Validasi IPK
                    do {
                        System.out.print("Masukkan IPK (0.0 - 4.0) : ");
                        ipk = input.nextDouble();

                        if (ipk < 0 || ipk > 4) {
                            System.out.println("IPK harus antara 0.0 - 4.0");
                        }

                    } while (ipk < 0 || ipk > 4);

                    input.nextLine();

                    // Constructor lengkap
                    daftarMhs[jumlah] = new Mahasiswa(
                            nim,
                            nama,
                            jurusan,
                            semester,
                            ipk
                    );

                    jumlah++;

                    System.out.println("Data mahasiswa berhasil ditambahkan!");

                    break;

                // TAMPILKAN SEMUA
                case 2:

                    if (jumlah == 0) {
                        System.out.println("Belum ada data mahasiswa.");
                    } else {

                        for (int i = 0; i < jumlah; i++) {

                            System.out.println("\nData Ke-" + (i + 1));

                            daftarMhs[i].tampilData(true);
                        }
                    }

                    break;

                // CARI BERDASARKAN NIM
                case 3:

                    if (jumlah == 0) {
                        System.out.println("Data masih kosong.");
                        break;
                    }

                    System.out.print("Masukkan NIM yang dicari : ");
                    String cariNim = input.nextLine();

                    boolean ditemukan = false;

                    for (int i = 0; i < jumlah; i++) {

                        if (daftarMhs[i].getNim().equals(cariNim)) {

                            System.out.println("\nData ditemukan!");
                            daftarMhs[i].tampilData(true);

                            ditemukan = true;
                            break;
                        }
                    }

                    if (!ditemukan) {
                        System.out.println("Data tidak ditemukan.");
                    }

                    break;

                // TAMPILKAN MAHASISWA LULUS
                case 4:

                    boolean adaLulus = false;

                    for (int i = 0; i < jumlah; i++) {

                        if (daftarMhs[i].isLulus()) {

                            daftarMhs[i].tampilData(true);

                            System.out.println("-------------------");

                            adaLulus = true;
                        }
                    }

                    if (!adaLulus) {
                        System.out.println("Tidak ada mahasiswa lulus.");
                    }

                    break;

                // NAIKKAN SEMESTER
                case 5:

                    for (int i = 0; i < jumlah; i++) {

                        daftarMhs[i].naikSemester();
                    }

                    System.out.println("Semester semua mahasiswa berhasil dinaikkan.");

                    break;

                // KELUAR
                case 6:

                    System.out.println("Program selesai.");

                    break;

                default:

                    System.out.println("Menu tidak tersedia.");
            }

        } while (pilihan != 6);

    }
}


