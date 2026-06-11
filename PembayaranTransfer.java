/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pratikum21052026;

/**
 *
 * @author asus-
 */
public  class PembayaranTransfer extends Pembayaran {
    private String namaBank;

    public PembayaranTransfer(String namaBank, double JumlahBayar, String idTransaksi) {
        super(JumlahBayar, idTransaksi);
        this.namaBank = namaBank;
    }

    public String getNamaBank() {
        return namaBank;
    }

    public void setNamaBank(String namaBank) {
        this.namaBank = namaBank;
    }
 
    @Override
    public void prosesPembayaran(){
        System.out.println("Proses Pembayaran Melalui Transfer");
        System.out.println("Bank           :"+namaBank);
        System.out.println("Id Transaksi   :"+idTransaksi);
        System.out.println("Jumlah Bayar   :Rp. "+JumlahBayar);
    }
    
}
