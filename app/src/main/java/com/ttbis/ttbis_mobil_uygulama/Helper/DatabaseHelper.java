package com.ttbis.ttbis_mobil_uygulama.Helper;

import android.content.Context;

import androidx.room.Room;

import com.ttbis.ttbis_mobil_uygulama.Database.DatabaseContext;

public class DatabaseHelper {

    public static DatabaseContext GetDbContext(Context mContext){

        DatabaseContext dbContext = Room.databaseBuilder(mContext,
                DatabaseContext.class, "TTBISMOBILDB")
                .allowMainThreadQueries()
                .build();

        return dbContext;

    }

}
