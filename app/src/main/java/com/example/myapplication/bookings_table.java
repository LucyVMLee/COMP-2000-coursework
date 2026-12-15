package com.example.myapplication;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class bookings_table extends SQLiteOpenHelper {
    public bookings_table(Context context){
        super(context, "bookings_table", null, 1);
    }
    @Override
    public void onCreate(SQLiteDatabase db){
        String createTable = "CREATE TABLE Bookings (id INTEGER PRIMARY KEY, userID INTEGER," +
                "Date_Time DATE, Status TEXT)";
        db.execSQL(createTable);

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion){
        db.execSQL("DROP TABLE IF EXISTS Bookings");
        onCreate(db);
    }
}
