package com.example.database;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Update;

import com.example.entities.Animal;

@Dao
public interface AnimalDao{
    @Insert
    void insert(Animal animal);
   @Delete
    void delete(Animal animal);

   @Update
    void update(Animal animal);

}
