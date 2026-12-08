package com.eusebiu.lab4seminar;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface EcranDAO {
    @Insert
    long insert(Ecran ecran);
    @Query("SELECT * FROM ecrane")
    List<Ecran> getAll();
    @Query("SELECT * FROM ecrane WHERE producator =:producator")
    List<Ecran> getByProducator(String producator);
    @Update
    void update(Ecran ecran);
    @Delete
    void delete(Ecran ecran);
    @Query("SELECT COUNT(*) FROM ecrane")
    int count();
}
