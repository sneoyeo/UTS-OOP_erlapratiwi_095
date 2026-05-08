public class Admin extends User {
    private String idAdmin;
    private String jabatan; 
    public Admin(String idUser, String nama, String email, String password, String idAdmin, String jabatan){
        super(idUser, nama, email, password);
        this.idAdmin = idAdmin;
        this.jabatan = jabatan;
    }
    public string TambahMenu(){
        return "Menu berhasil ditambahkan";
    }
    public String HapusMenu(){
        return "Menu berhasil dihapus";
    }
}
