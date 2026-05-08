package UTSOOP;
import java.util.Scanner;
public class User {
    private String idUser;
    private String nama;
    private String email;
    private String password;
    public User(String idUser, String nama, String email, String password){
        this.idUser = idUser;
        this.nama = nama;
        this.email = email;
        this.password = password;
    }
    public User(){
        Scanner input = new Scanner(System.in);
        System.out.print("Masukan ID User: ");
        this.idUser = input.nextLine(); 
        System.out.print("Masukan nama: ");
        this.nama = input.nextLine();
        System.out.print("Masukan email: ");
        this.email = input.nextLine();
        System.out.print("Masukan password: ");
        this.password = input.nextLine();
        }
    public boolean validasiLogin(){
        if(this.idUser.equals("erlapratiwi") && this.password.equals("lala123")){
            System.out.println("Login berhasil");
            return true;
        }else{
            System.out.println("userId dan password yang anda masukan salah");
            return false;
    }
    }
    public String getIdUser(){
        return this.idUser;
    }
    public void logout(){ 
        System.out.println(getIdUser() +" berhasil keluar dari aplikasi ");
    }
}
