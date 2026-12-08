package com.eusebiu.pregtest;

import java.io.Serializable;

public class Student implements Serializable {
    private String nume;
    private int anStudiu;
    private float medie;
    private String specializare;
    private boolean esteIntegralist;

    public Student(String nume, int anStudiu, float medie, String specializare, boolean esteIntegralist) {
        this.nume = nume;
        this.anStudiu = anStudiu;
        this.medie = medie;
        this.specializare = specializare;
        this.esteIntegralist = esteIntegralist;
    }

    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }

    public int getAnStudiu() {
        return anStudiu;
    }

    public void setAnStudiu(int anStudiu) {
        this.anStudiu = anStudiu;
    }

    public float getMedie() {
        return medie;
    }

    public void setMedie(float medie) {
        this.medie = medie;
    }

    public String getSpecializare() {
        return specializare;
    }

    public void setSpecializare(String specializare) {
        this.specializare = specializare;
    }

    public boolean isEsteIntegralist() {
        return esteIntegralist;
    }

    public void setEsteIntegralist(boolean esteIntegralist) {
        this.esteIntegralist = esteIntegralist;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Student{");
        sb.append("nume='").append(nume).append('\'');
        sb.append(", anStudiu=").append(anStudiu);
        sb.append(", medie=").append(medie);
        sb.append(", specializare='").append(specializare).append('\'');
        sb.append(", esteIntegralist=").append(esteIntegralist);
        sb.append('}');
        return sb.toString();
    }

}
