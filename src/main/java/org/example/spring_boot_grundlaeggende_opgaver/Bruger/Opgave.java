package org.example.spring_boot_grundlaeggende_opgaver.Bruger;

public class Opgave {
    private int id;
    private String beskrivelse;

    public Opgave() {}

    public Opgave(int id, String beskrivelse) {
        this.id = id;
        this.beskrivelse = beskrivelse;
    }

    public long getId() {return id;}
    public void setId(int id) {this.id = id;}
    public String getBeskrivelse() {return beskrivelse;}
    public void setBeskrivelse(String beskrivelse) {this.beskrivelse = beskrivelse;}
}
