package id.ac.polinema.sidripp.model;

public class User {

    private int idUser;
    private String username;
    private String passwordHash;
    private String namaLengkap;

    public User() {
    }

    public User(int idUser, String username, String passwordHash, String namaLengkap) {
        this.idUser = idUser;
        this.username = username;
        this.passwordHash = passwordHash;
        this.namaLengkap = namaLengkap;
    }
    
    public int getIdUser(){
        return idUser;
    }
    
    public void setIdUser(int idUser){
        this.idUser = idUser;
    }
    
    public String getUsername(){
        return username;
    }
    
    public void setUsername(String username){
        this.username = username;
    }
    
    public String getPasswordHash(){
        return passwordHash;
    }
    
    public void setPasswordHash (String passwordHash){
        this.passwordHash = passwordHash;
    }
    
    public String getNamaLengkap(){
        return namaLengkap;
    }
    
    public void setNamaLengkap(String namaLengkap){
        this.namaLengkap = namaLengkap;
    }
}
