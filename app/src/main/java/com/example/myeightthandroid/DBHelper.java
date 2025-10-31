package com.example.myeightthandroid;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.List;

public class DBHelper extends SQLiteOpenHelper {
    public static final String DATABASE_NAME = "osteria.db";
    public static final int DATABASE_VERSION = 2; // naikkan versi agar tabel baru dibuat

    // Tabel People (sudah ada)
    public static final String TABLE_PEOPLE = "people";
    public static final String COL_ID = "id";
    public static final String COL_FULL_NAME = "full_name";
    public static final String COL_DOB = "dob";
    public static final String COL_GENDER = "gender";
    public static final String COL_ADDRESS = "address";
    public static final String COL_PHONE = "phone";
    public static final String COL_EMAIL = "email";
    public static final String COL_OCCUPATION = "occupation";
    public static final String COL_COMPANY = "company";
    public static final String COL_EDUCATION = "education";
    public static final String COL_NOTES = "notes";

    // 🔸 Tabel Users (baru)
    public static final String TABLE_USERS = "users";
    public static final String COL_USER_ID = "id";
    public static final String COL_USERNAME = "username";
    public static final String COL_PASSWORD = "password";

    public DBHelper(@Nullable Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Buat tabel people
        String createPeople = "CREATE TABLE " + TABLE_PEOPLE + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_FULL_NAME + " TEXT, " +
                COL_DOB + " TEXT, " +
                COL_GENDER + " TEXT, " +
                COL_ADDRESS + " TEXT, " +
                COL_PHONE + " TEXT, " +
                COL_EMAIL + " TEXT, " +
                COL_OCCUPATION + " TEXT, " +
                COL_COMPANY + " TEXT, " +
                COL_EDUCATION + " TEXT, " +
                COL_NOTES + " TEXT);";
        db.execSQL(createPeople);

        // Buat tabel users (baru)
        String createUsers = "CREATE TABLE " + TABLE_USERS + " (" +
                COL_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_USERNAME + " TEXT UNIQUE, " +
                COL_PASSWORD + " TEXT);";
        db.execSQL(createUsers);

        // Masukkan contoh data ke people
        ContentValues cv = new ContentValues();
        cv.put(COL_FULL_NAME, "Contoh Nama");
        cv.put(COL_DOB, "1990-01-01");
        cv.put(COL_GENDER, "Laki-laki");
        cv.put(COL_ADDRESS, "Jakarta");
        cv.put(COL_PHONE, "08123456789");
        cv.put(COL_EMAIL, "contoh@osteria.com");
        cv.put(COL_OCCUPATION, "Chef");
        cv.put(COL_COMPANY, "Osteria Gia");
        cv.put(COL_EDUCATION, "S1");
        cv.put(COL_NOTES, "Sample record");
        db.insert(TABLE_PEOPLE, null, cv);

        // Masukkan akun contoh
        ContentValues user = new ContentValues();
        user.put(COL_USERNAME, "admin");
        user.put(COL_PASSWORD, "12345");
        db.insert(TABLE_USERS, null, user);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Drop tabel jika ada versi baru
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PEOPLE);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_USERS);
        onCreate(db);
    }

    // =============================
    // CRUD untuk tabel PEOPLES
    // =============================
    public long insertPerson(Person p) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_FULL_NAME, p.getFullName());
        cv.put(COL_DOB, p.getDob());
        cv.put(COL_GENDER, p.getGender());
        cv.put(COL_ADDRESS, p.getAddress());
        cv.put(COL_PHONE, p.getPhone());
        cv.put(COL_EMAIL, p.getEmail());
        cv.put(COL_OCCUPATION, p.getOccupation());
        cv.put(COL_COMPANY, p.getCompany());
        cv.put(COL_EDUCATION, p.getEducation());
        cv.put(COL_NOTES, p.getNotes());
        long id = db.insert(TABLE_PEOPLE, null, cv);
        db.close();
        return id;
    }

    public int updatePerson(Person p) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_FULL_NAME, p.getFullName());
        cv.put(COL_DOB, p.getDob());
        cv.put(COL_GENDER, p.getGender());
        cv.put(COL_ADDRESS, p.getAddress());
        cv.put(COL_PHONE, p.getPhone());
        cv.put(COL_EMAIL, p.getEmail());
        cv.put(COL_OCCUPATION, p.getOccupation());
        cv.put(COL_COMPANY, p.getCompany());
        cv.put(COL_EDUCATION, p.getEducation());
        cv.put(COL_NOTES, p.getNotes());
        int rows = db.update(TABLE_PEOPLE, cv, COL_ID + "=?", new String[]{String.valueOf(p.getId())});
        db.close();
        return rows;
    }

    public int deletePerson(long id) {
        SQLiteDatabase db = getWritableDatabase();
        int rows = db.delete(TABLE_PEOPLE, COL_ID + "=?", new String[]{String.valueOf(id)});
        db.close();
        return rows;
    }

    public Person getPerson(long id) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.query(TABLE_PEOPLE, null, COL_ID + "=?",
                new String[]{String.valueOf(id)}, null, null, null);
        Person p = null;
        if (c != null && c.moveToFirst()) {
            p = new Person(
                    c.getLong(c.getColumnIndexOrThrow(COL_ID)),
                    c.getString(c.getColumnIndexOrThrow(COL_FULL_NAME)),
                    c.getString(c.getColumnIndexOrThrow(COL_DOB)),
                    c.getString(c.getColumnIndexOrThrow(COL_GENDER)),
                    c.getString(c.getColumnIndexOrThrow(COL_ADDRESS)),
                    c.getString(c.getColumnIndexOrThrow(COL_PHONE)),
                    c.getString(c.getColumnIndexOrThrow(COL_EMAIL)),
                    c.getString(c.getColumnIndexOrThrow(COL_OCCUPATION)),
                    c.getString(c.getColumnIndexOrThrow(COL_COMPANY)),
                    c.getString(c.getColumnIndexOrThrow(COL_EDUCATION)),
                    c.getString(c.getColumnIndexOrThrow(COL_NOTES))
            );
            c.close();
        }
        db.close();
        return p;
    }

    public List<Person> getAllPeople() {
        List<Person> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.query(TABLE_PEOPLE, null, null, null, null, null, COL_FULL_NAME + " ASC");
        if (c != null) {
            while (c.moveToNext()) {
                Person p = new Person(
                        c.getLong(c.getColumnIndexOrThrow(COL_ID)),
                        c.getString(c.getColumnIndexOrThrow(COL_FULL_NAME)),
                        c.getString(c.getColumnIndexOrThrow(COL_DOB)),
                        c.getString(c.getColumnIndexOrThrow(COL_GENDER)),
                        c.getString(c.getColumnIndexOrThrow(COL_ADDRESS)),
                        c.getString(c.getColumnIndexOrThrow(COL_PHONE)),
                        c.getString(c.getColumnIndexOrThrow(COL_EMAIL)),
                        c.getString(c.getColumnIndexOrThrow(COL_OCCUPATION)),
                        c.getString(c.getColumnIndexOrThrow(COL_COMPANY)),
                        c.getString(c.getColumnIndexOrThrow(COL_EDUCATION)),
                        c.getString(c.getColumnIndexOrThrow(COL_NOTES))
                );
                list.add(p);
            }
            c.close();
        }
        db.close();
        return list;
    }

    // =============================
    // 🔸 Fungsi Login & Register
    // =============================
    public boolean registerUser(String username, String password) {
        SQLiteDatabase db = getWritableDatabase();

        // Cek apakah username sudah ada
        Cursor c = db.query(TABLE_USERS, null, COL_USERNAME + "=?", new String[]{username}, null, null, null);
        if (c.getCount() > 0) {
            c.close();
            db.close();
            return false; // username sudah dipakai
        }

        ContentValues cv = new ContentValues();
        cv.put(COL_USERNAME, username);
        cv.put(COL_PASSWORD, password);
        long result = db.insert(TABLE_USERS, null, cv);
        c.close();
        db.close();
        return result != -1;
    }

    public boolean checkUser(String username, String password) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.query(TABLE_USERS, null,
                COL_USERNAME + "=? AND " + COL_PASSWORD + "=?",
                new String[]{username, password}, null, null, null);
        boolean exists = (c.getCount() > 0);
        c.close();
        db.close();
        return exists;
    }
}
