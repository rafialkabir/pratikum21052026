/*
 Nama  : Rafi Alkabir
No Bp : 2501083001 */
package pratikum21052026;

/**
 *
 * @author asus-
 */
public abstract class Pembayaran {
    protected double JumlahBayar;
    protected String idTransaksi;

    public Pembayaran() {
    }
    
    

    public Pembayaran(double JumlahBayar, String idTransaksi) {
        this.JumlahBayar = JumlahBayar;
        this.idTransaksi = idTransaksi;
    }

    public double getJumlahBayar() {
        return JumlahBayar;
    }

    public void setJumlahBayar(double JumlahBayar) {
        this.JumlahBayar = JumlahBayar;
    }
    
    public String getIdTransaksi() {
        return idTransaksi;
    }
    public void setIdTransaksi(String idTransaksi) {
        this.idTransaksi = idTransaksi;
    }
    public abstract void prosesPembayaran();
        
    
    
    
    
    
}
