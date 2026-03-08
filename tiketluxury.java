/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugas.pbo;

/**
 *
 * @author ASUS
 */
public class tiketluxury extends abstrak implements interfacelayananekslusif {

    public tiketluxury(String kode, jadwal jadwal, double harga) 
            throws tiketdatainvalidexception {
        super(kode, jadwal, harga);
    }

    @Override
    public double hitungHarga(){
        return hargaDasar + 150000;
    }

    @Override
    public String getFasilitasTambahan(){
        return "Makan Siang dan Kursi Sleeper";
    }
}
    

