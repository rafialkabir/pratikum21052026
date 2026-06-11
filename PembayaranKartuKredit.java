/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pratikum21052026;

/**
 *
 * @author asus-
 */
public  class PembayaranKartuKredit extends Pembayaran {
   private String noKartu;
   private String namaKartu;

    public PembayaranKartuKredit(String noKartu, String namaKartu, double JumlahBayar, String idTransaksi) {
        super(JumlahBayar, idTransaksi);
        this.noKartu = noKartu;
        this.namaKartu = namaKartu;
    }

    public String getNoKartu() {
        return noKartu;
    }

    public String getNamaKartu() {
        return namaKartu;
    }

    public void setNoKartu(String noKartu) {
        this.noKartu = noKartu;
    }

    public void setNamaKartu(String namaKartu) {
        this.namaKartu = namaKartu;
    }
   @Override
   public void prosesPembayaran(){
      System.out.println("Proses Pembayaran Melalui Transfer");
        System.out.println("Bank Kartu          :"+namaKartu);
        System.out.println("Nomor Kartu Kredit  :"+noKartu);
        System.out.println("Id Transaksi        :"+idTransaksi);
        System.out.println("Jumlah Bayar        :Rp. "+JumlahBayar); 
   }
   
}
