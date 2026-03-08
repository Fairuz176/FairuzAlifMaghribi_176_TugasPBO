/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas.pbo;

/**
 *
 * @author ASUS
 */
public abstract class abstrak {
    private String kodeTiket;
    private jadwal jadwal;
    protected double hargaDasar;
    

    public abstrak(String kodeTiket, jadwal jadwal, double hargaDasar) 
            throws tiketdatainvalidexception{

        if(hargaDasar <= 0){
            throw new tiketdatainvalidexception("Harga dasar tidak valid!");
        }

        if(!kodeTiket.startsWith("TIX")){
            throw new tiketdatainvalidexception("Kode tiket harus diawali TIX!");
        }

        this.kodeTiket = kodeTiket;
        this.jadwal = jadwal;
        this.hargaDasar = hargaDasar;
    }

    public String getKodeTiket(){
        return kodeTiket;
    }

    public String getDetailJadwal(){
        return jadwal.toString();
    }
    
    public abstract double hitungHarga();
}

