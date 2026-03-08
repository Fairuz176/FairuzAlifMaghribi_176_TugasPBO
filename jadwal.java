/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas.pbo;

/**
 *
 * @author ASUS
 */
public class jadwal {
    private String tanggal;
    private String waktu;
    private String tujuan;

    public jadwal(String tanggal, String waktu, String tujuan) {
        this.tanggal = tanggal;
        this.waktu = waktu;
        this.tujuan = tujuan;
    }

    public String getDetailJadwal() {
        return tanggal + " | " + waktu + " | " + tujuan;
    }
    
    @Override
    public String toString() {
        return tanggal + " | " + waktu + " | " + tujuan;
    }
}

