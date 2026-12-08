package com.eusebiu.pregtestex;

import java.io.Serializable;

public class Film implements Serializable {
    private String titlu;
    private int anAparitie;
    private boolean este3D;

    private float pretBilet;

    public Film(String titlu, int anAparitie, boolean este3D, float pretBilet) {
        this.titlu = titlu;
        this.anAparitie = anAparitie;
        this.este3D = este3D;
        this.pretBilet = pretBilet;
    }

    public String getTitlu() {
        return titlu;
    }

    public void setTitlu(String titlu) {
        this.titlu = titlu;
    }

    public int getAnAparitie() {
        return anAparitie;
    }

    public void setAnAparitie(int anAparitie) {
        this.anAparitie = anAparitie;
    }

    public boolean isEste3D() {
        return este3D;
    }

    public void setEste3D(boolean este3D) {
        this.este3D = este3D;
    }

    public float getPretBilet() {
        return pretBilet;
    }

    public void setPretBilet(float pretBilet) {
        this.pretBilet = pretBilet;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Film{");
        sb.append("titlu='").append(titlu).append('\'');
        sb.append(", anAparitie=").append(anAparitie);
        sb.append(", este3D=").append(este3D);
        sb.append(", pretBilet=").append(pretBilet);
        sb.append('}');
        return sb.toString();
    }

}
