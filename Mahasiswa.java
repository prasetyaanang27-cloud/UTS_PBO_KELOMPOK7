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
public class Mahasiswa {
    

    // Atribut private
    private String nim;
    private String nama;
    private String jurusan;
    private int semester;
    private double ipk;

    // Constructor default
    public Mahasiswa() {
        nim = "-";
        nama = "-";
        jurusan = "-";
        semester = 1;
        ipk = 0.0;
    }

    // Constructor 2 parameter
    public Mahasiswa(String nim, String nama) {
        this.nim = nim;
        this.nama = nama;
        this.jurusan = "-";
        this.semester = 1;
        this.ipk = 0.0;
    }

    // Constructor lengkap
    public Mahasiswa(String nim, String nama,
            String jurusan, int semester, double ipk) {

        this.nim = nim;
        this.nama = nama;
        this.jurusan = jurusan;
        this.semester = semester;
        this.ipk = ipk;
    }

    // Getter dan Setter
    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getJurusan() {
        return jurusan;
    }

    public void setJurusan(String jurusan) {
        this.jurusan = jurusan;
    }

    public int getSemester() {
        return semester;
    }

    public void setSemester(int semester) {
        this.semester = semester;
    }

    public double getIpk() {
        return ipk;
    }

    public void setIpk(double ipk) {
        this.ipk = ipk;
    }

    // Method tampilData()
    public void tampilData() {

        System.out.println("NIM      : " + nim);
        System.out.println("Nama     : " + nama);
        System.out.println("Jurusan  : " + jurusan);
        System.out.println("Semester : " + semester);
        System.out.println("IPK      : " + ipk);
    }

    // Method overloading
    public void tampilData(boolean header) {

        if (header) {
            System.out.println("===== DATA MAHASISWA =====");
        }

        tampilData();
    }

    // Method cek kelulusan
    public boolean isLulus() {
        return ipk >= 3.0;
    }

    // Method naik semester
    public void naikSemester() {

        if (semester < 8) {
            semester++;
        }
    }
}


