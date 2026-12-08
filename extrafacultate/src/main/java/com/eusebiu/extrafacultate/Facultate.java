package com.eusebiu.extrafacultate;

import java.io.Serializable;

public class Facultate implements Serializable {
    private String nume;
    private String domeniu;
    private boolean esteBugetata;
    private float rating;
    private double ultimaMedie;

    public Facultate(String nume, String domeniu, boolean esteBugetata, float rating, double ultimaMedie) {
        this.nume = nume;
        this.domeniu = domeniu;
        this.esteBugetata = esteBugetata;
        this.rating = rating;
        this.ultimaMedie = ultimaMedie;
    }

    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public String getDomeniu() {
        return domeniu;
    }

    public void setDomeniu(String domeniu) {
        this.domeniu = domeniu;
    }

    public boolean isEsteBugetata() {
        return esteBugetata;
    }

    public void setEsteBugetata(boolean esteBugetata) {
        this.esteBugetata = esteBugetata;
    }

    public float getRating() {
        return rating;
    }

    public void setRating(float rating) {
        this.rating = rating;
    }

    public double getUltimaMedie() {
        return ultimaMedie;
    }

    public void setUltimaMedie(double ultimaMedie) {
        this.ultimaMedie = ultimaMedie;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Facultate{");
        sb.append("nume='").append(nume).append('\'');
        sb.append(", domeniu='").append(domeniu).append('\'');
        sb.append(", esteBugetata=").append(esteBugetata);
        sb.append(", rating=").append(rating);
        sb.append(", ultimaMedie=").append(ultimaMedie);
        sb.append('}');
        return sb.toString();
    }

}
