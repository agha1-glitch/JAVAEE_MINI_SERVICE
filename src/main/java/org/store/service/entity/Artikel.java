package org.store.service.entity;

import jakarta.persistence.*;

@Entity
public class Artikel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String beschreibung;
    private String bild;
    private String telefon;
    private String preis;
    private String ort;
    private String typ;

    public Artikel() {
        // JPA benötigt einen no-arg constructor
    }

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

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBeschreibung() {
        return beschreibung;
    }

    public void setBeschreibung(String beschreibung) {
        this.beschreibung = beschreibung;
    }

    public String getBild() {
        return bild;
    }

    public void setBild(String bild) {
        this.bild = bild;
    }

    public String getTelefon() {
        return telefon;
    }

    public void setTelefon(String telefon) {
        this.telefon = telefon;
    }

    public String getPreis() {
        return preis;
    }

    public void setPreis(String preis) {
        this.preis = preis;
    }

    public String getOrt() {
        return ort;
    }

    public void setOrt(String ort) {
        this.ort = ort;
    }

    public String getTyp() {
        return typ;
    }

    public void setTyp(String typ) {
        this.typ = typ;
    }

    @Override
    public String toString() {
        return "Artikel{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", beschreibung='" + beschreibung + '\'' +
                ", bild='" + bild + '\'' +
                ", telefon='" + telefon + '\'' +
                ", preis='" + preis + '\'' +
                ", ort='" + ort + '\'' +
                ", typ='" + typ + '\'' +
                '}';
    }
}
