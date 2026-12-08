package com.eusebiu.lab4seminar;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.PrimaryKey;

import java.io.Serializable;
@Entity(tableName = "ecrane")
public class Ecran implements Parcelable {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String producator;
    private boolean esteOled;
    private String format;
    private String rezolutie;
    private float rating;
    private boolean esteSmart;
    public Ecran(){}
    @Ignore
    public Ecran(String producator,boolean esteOled, String format, String rezolutie, float rating, boolean esteSmart){
        this.producator = producator;
        this.esteOled = esteOled;
        this.format = format;
        this.rezolutie = rezolutie;
        this.rating = rating;
        this.esteSmart = esteSmart;
    }

    @Ignore
    protected Ecran(Parcel in) {
        producator = in.readString();
        esteOled = in.readByte() != 0;
        format = in.readString();
        rezolutie = in.readString();
        rating = in.readFloat();
        esteSmart = in.readByte() != 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(producator);
        dest.writeByte((byte) (esteOled ? 1 : 0));
        dest.writeString(format);
        dest.writeString(rezolutie);
        dest.writeFloat(rating);
        dest.writeByte((byte) (esteSmart ? 1 : 0));
    }

    @Override
    public int describeContents() {
        return 0;
    }

    public static final Creator<Ecran> CREATOR = new Creator<Ecran>() {
        @Override
        public Ecran createFromParcel(Parcel in) {
            return new Ecran(in);
        }

        @Override
        public Ecran[] newArray(int size) {
            return new Ecran[size];
        }
    };

    public String getProducator() {
        return producator;
    }

    public void setProducator(String producator) {
        this.producator = producator;
    }

    public boolean isEsteOled() {
        return esteOled;
    }

    public void setEsteOled(boolean esteOled) {
        this.esteOled = esteOled;
    }

    public String getFormat() {
        return format;
    }

    public void setFormat(String format) {
        this.format = format;
    }

    public String getRezolutie() {
        return rezolutie;
    }

    public void setRezolutie(String rezolutie) {
        this.rezolutie = rezolutie;
    }

    public float getRating() {
        return rating;
    }

    public void setRating(float rating) {
        this.rating = rating;
    }

    public boolean isEsteSmart() {
        return esteSmart;
    }

    public void setEsteSmart(boolean esteSmart) {
        this.esteSmart = esteSmart;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Ecran{");
        sb.append("producator='").append(producator).append('\'');
        sb.append(", esteOled=").append(esteOled);
        sb.append(", format='").append(format).append('\'');
        sb.append(", rezolutie='").append(rezolutie).append('\'');
        sb.append(", rating=").append(rating);
        sb.append(", esteSmart=").append(esteSmart);
        sb.append('}');
        return sb.toString();
    }

}
