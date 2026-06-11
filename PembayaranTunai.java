/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pratikum21052026;

/**
 *
 * @author asus-
 */
public  class PembayaranTunai extends Pembayaran  {
    private double Uang;
    double kembalian=0;

    public PembayaranTunai(double Uang, double JumlahBayar, String idTransaksi) {
        super(JumlahBayar, idTransaksi);
        this.Uang = Uang;
    }

    

    public double getUang() {
        return Uang;
    }

    public void setUang(double Uang) {
        this.Uang = Uang;
    }
    
    
    @Override
    public void prosesPembayaran(){
        System.out.println("Proses Pembayaran Melalui Tunai");
        System.out.println("Id Transaksi           :"+idTransaksi);
        System.out.println("Jumlah Bayar           :Rp. "+JumlahBayar);
        if(Uang>=JumlahBayar)
             kembalian = Uang - JumlahBayar;
        System.out.println("Proses Pembayaran Gagal!!!");
        System.out.println("Uang Kembalian :Rp. "+kembalian);
    }
    
    
    
}
