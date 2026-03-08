/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas.pbo;

/**
 *
 * @author ASUS
 */
public class tiketekonomi extends abstrak {

    public tiketekonomi(String kode, jadwal jadwal, double harga) 
            throws tiketdatainvalidexception {
        super(kode, jadwal, harga);
    }
    
    @Override
    public double hitungHarga(){
        return hargaDasar;
    }
}

