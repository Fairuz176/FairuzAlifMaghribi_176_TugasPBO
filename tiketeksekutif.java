/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas.pbo;

/**
 *
 * @author ASUS
 */
public class tiketeksekutif extends abstrak implements interfacelayananekslusif {

    public tiketeksekutif(String kode, jadwal jadwal, double harga) 
            throws tiketdatainvalidexception {
        super(kode, jadwal, harga);
    }
    
    @Override
    public double hitungHarga(){
        return hargaDasar + 50000;
    }

    @Override
    public String getFasilitasTambahan(){
        return "Makan Siang";
    }
}

