package org.example.spring_boot_grundlaeggende_opgaver.Bruger;

public class Bruger {
    private String navn;
    private String email;


    public Bruger() {}

    public Bruger(String navn, String email) {
        this.navn = navn;
        this.email = email;
    }

    public String getNavn() {return navn;}
    public void setNavn(String navn) {this.navn = navn;}
    public String getEmail() {return email;}
    public void setEmail(String email) {this.email = email;}
}
