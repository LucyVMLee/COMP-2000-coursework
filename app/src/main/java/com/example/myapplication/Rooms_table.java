package com.example.myapplication;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class Rooms_table extends SQLiteOpenHelper {
    public Rooms_table(Context context){
        super(context, "rooms_database", null, 1);
    }
    @Override
    public void onCreate(SQLiteDatabase db){
        String createTable = "CREATE TABLE Rooms (id INTEGER PRIMARY KEY, roomName TEXT," +
                "type TEXT)";
        db.execSQL(createTable);
        String addMeetingRoom1 = "INSERT INTO Rooms (id, roomName, type) VALUES" +
                "(1, 'Meeting room 1', 'Meeting')";
        db.execSQL(addMeetingRoom1);
        String addMeetingRoom2 = "INSERT INTO Rooms (id, roomName, type) VALUES" +
                "(2, 'Meeting room 2', 'Meeting')";
        db.execSQL(addMeetingRoom2);
        String addMeetingRoom3 = "INSERT INTO Rooms (id, roomName, type) VALUES" +
                "(3, 'Meeting room 3', 'Meeting')";
        db.execSQL(addMeetingRoom3);
        String addMeetingRoom4 = "INSERT INTO Rooms (id, roomName, type) VALUES" +
                "(4, 'Meeting room 4', 'Meeting')";
        db.execSQL(addMeetingRoom4);
        String addMeetingRoom5 = "INSERT INTO Rooms (id, roomName, type) VALUES" +
                "(5, 'Meeting room 5', 'Meeting')";
        db.execSQL(addMeetingRoom5);
        String addSeminarRoom1 = "INSERT INTO Rooms (id, roomName, type) VALUES" +
                "(6, 'Seminar room 1', 'Seminar')";
        db.execSQL(addSeminarRoom1);
        String addSeminarRoom2 = "INSERT INTO Rooms (id, roomName, type) VALUES" +
                "(7, 'Seminar room 2', 'Seminar')";
        db.execSQL(addSeminarRoom2);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion){
        db.execSQL("DROP TABLE IF EXISTS Rooms");
        onCreate(db);
    }

}
