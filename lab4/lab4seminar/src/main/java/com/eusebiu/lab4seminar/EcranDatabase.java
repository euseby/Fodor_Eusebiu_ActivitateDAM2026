package com.eusebiu.lab4seminar;

import androidx.room.Database;
import androidx.room.RoomDatabase;

@Database(entities = {Ecran.class},version = 1)

public abstract class EcranDatabase extends RoomDatabase {
    public abstract EcranDAO ecranDAO();
}
