package org.store.service.model;

public class User {
    private String vorname;
    private String nachname;
    private String email;
    private String passwort;
    private String role;

    public User(String vorname, String nachname, String email, String password, String typ) {
        this.vorname = vorname;
        this.nachname = nachname;
        this.email = email;
        this.passwort = password;
        this.role = typ;
    }

    public void setVorname(String vorname) {
        this.vorname = vorname;
    }

    public void setNachname(String nachname) {
        this.nachname = nachname;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPasswort(String password) {
        this.passwort = password;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getVorname() { return vorname; }
    public String getNachname() { return nachname; }
    public String getEmail() { return email; }
    public String getPasswort() { return passwort; }
    public String getRole() { return role; }

    @Override
    public String toString() {
        return "User{" +
                "vorname='" + vorname + '\'' +
                ", nachname='" + nachname + '\'' +
                ", email='" + email + '\'' +
                ", passwort='" + passwort + '\'' +
                ", role='" + role + '\'' +
                '}';
    }
}