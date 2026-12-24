package com.example.multiplechoicetest;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;
import java.util.List;

public class ResultsDb extends SQLiteOpenHelper {

    private static final String DB_NAME = "results.db";
    private static final int DB_VERSION = 1;

    private static final String TABLE = "results";
    private static final String COL_ID = "id";
    private static final String COL_NAME = "name";
    private static final String COL_TEST_TIME = "test_time";
    private static final String COL_SCORE = "score";
    private static final String COL_TOTAL = "total";
    private static final String COL_DURATION = "duration";

    public ResultsDb(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    // Runs once, the first time the database is used
    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE + " ("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_NAME + " TEXT NOT NULL, "
                + COL_TEST_TIME + " INTEGER NOT NULL, "
                + COL_SCORE + " INTEGER NOT NULL, "
                + COL_TOTAL + " INTEGER NOT NULL, "
                + COL_DURATION + " INTEGER NOT NULL)");
    }

    // Runs when DB_VERSION goes up. Simplest option: start again with an empty table
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE);
        onCreate(db);
    }

    public void save(TestResult result) {
        ContentValues values = new ContentValues();
        values.put(COL_NAME, result.getName());
        values.put(COL_TEST_TIME, result.getTestTime());
        values.put(COL_SCORE, result.getScore());
        values.put(COL_TOTAL, result.getTotal());
        values.put(COL_DURATION, result.getDuration());

        getWritableDatabase().insertOrThrow(TABLE, null, values);
    }

    // All saved results, newest first
    public List<TestResult> getAll() {
        List<TestResult> results = new ArrayList<>();

        try (Cursor cursor = getReadableDatabase().query(
                TABLE, null, null, null, null, null, COL_TEST_TIME + " DESC")) {
            while (cursor.moveToNext()) {
                results.add(new TestResult(
                        cursor.getString(cursor.getColumnIndexOrThrow(COL_NAME)),
                        cursor.getLong(cursor.getColumnIndexOrThrow(COL_TEST_TIME)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_SCORE)),
                        cursor.getInt(cursor.getColumnIndexOrThrow(COL_TOTAL)),
                        cursor.getLong(cursor.getColumnIndexOrThrow(COL_DURATION))));
            }
        }
        return results;
    }
}