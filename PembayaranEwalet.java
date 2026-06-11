/*
 Nama  : Rafi Alkabir
 No Bp : 2501083001
 */
package pratikum21052026;

/**
 *
 * @author asus-
 */
public class PembayaranEwalet extends Pembayaran {
   private  String namaEwalet;

    public PembayaranEwalet(String namaEwalet, double JumlahBayar, String idTransaksi) {
        super(JumlahBayar, idTransaksi);
        this.namaEwalet = namaEwalet;
    }

    public String getNamaEwalet() {
        return namaEwalet;
    }

    public void setNamaEwalet(String namaEwalet) {
        this.namaEwalet = namaEwalet;
    }
   
   @Override
   public void prosesPembayaran(){
     System.out.println("Proses Pembayaran Melalui Ewalet");
        System.out.println("Nama E-walet          :"+namaEwalet);
        System.out.println("Id Transaksi   :"+idTransaksi);
        System.out.println("Jumlah Bayar   :Rp. "+JumlahBayar);  
   }
   
}
