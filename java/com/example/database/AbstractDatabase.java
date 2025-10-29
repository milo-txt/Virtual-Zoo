package com.example.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.Dao;

import com.example.entities.Animal;

@Database(entities = {Animal.class}, version = 0)
public abstract class AbstractDatabase extends RoomDatabase {

    public abstract AnimalDao getAnimalDao();
    private static AbstractDatabase instance;

    public static AbstractDatabase getDatabase(Context context){
        synchronized (AbstractDatabase.class){
            instance = Room.databaseBuilder(
                    context.getApplicationContext(), AbstractDatabase.class, "erie-virtual-zoo").build();
        }
        return instance;
    }
}
