package org.store.service.model;

public class Artikel {

    private String name;
    private String beschreibung;
    private String bild;
    private String telefon;
    private String preis;
    private String ort;
    private String typ;

    public Artikel(String name, String beschreibung, String bild,
                   String telefon, String preis, String ort, String typ) {
        this.name = name;
        this.beschreibung = beschreibung;
        this.bild = bild;
        this.telefon = telefon;
        this.preis = preis;
        this.ort = ort;
        this.typ = typ;
    }

    public String getName() { return name; }
    public String getBeschreibung() { return beschreibung; }
    public String getBild() { return bild; }
    public String getTelefon() { return telefon; }
    public String getPreis() { return preis; }
    public String getOrt() { return ort; }
    public String getTyp() { return typ; }
}