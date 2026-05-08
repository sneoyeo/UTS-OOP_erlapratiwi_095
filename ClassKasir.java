public class Kasir extends User{
    private String idKasir;
    private String shift;
    
    public Kasir(String idUser, String nama, String email, String password, String idKasir, String shift){
        super(idUser, nama, email, password);
        this.idKasir = idKasir;
        this.shift = shift;
    }
    public void mencatatPesanan(){
        System.out.println("Pesanan berhasil dicatat");
    }
    public void cekMeja(){
        System.out.println("Meja tersedia");
    }
    public double totalHarga(double harga, int jumlah){
        double total = harga * jumlah;
        System.out.println("Total harga: " + total);
        return total;
    }
}
