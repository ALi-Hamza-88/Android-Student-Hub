package com.example.alihamza.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.example.alihamza.model.Student;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "StudentHub.db";
    private static final int DATABASE_VERSION = 2; // Incremented for safety
    private static final String TABLE_NAME = "students";
    
    private static final String COL_ID = "id";
    private static final String COL_NAME = "name";
    private static final String COL_ROLL = "roll";
    private static final String COL_DEPT = "dept";
    private static final String COL_PHONE = "phone";
    private static final String COL_EMAIL = "email";
    private static final String COL_IMAGE = "image";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_NAME + " (" +
                COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_NAME + " TEXT, " +
                COL_ROLL + " TEXT, " +
                COL_DEPT + " TEXT, " +
                COL_PHONE + " TEXT, " +
                COL_EMAIL + " TEXT, " +
                COL_IMAGE + " TEXT)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion < 2) {
            // Attempt to add the image column if it doesn't exist
            try {
                db.execSQL("ALTER TABLE " + TABLE_NAME + " ADD COLUMN " + COL_IMAGE + " TEXT");
            } catch (Exception e) {
                // If it already exists or other error, just recreate the table
                db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
                onCreate(db);
            }
        } else {
            db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
            onCreate(db);
        }
    }

    public long insertStudent(Student s) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_NAME, s.getName());
        cv.put(COL_ROLL, s.getRollNumber());
        cv.put(COL_DEPT, s.getDepartment());
        cv.put(COL_PHONE, s.getPhoneNumber());
        cv.put(COL_EMAIL, s.getEmail());
        cv.put(COL_IMAGE, s.getImagePath());
        return db.insert(TABLE_NAME, null, cv);
    }

    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.query(TABLE_NAME, null, null, null, null, null, COL_ID + " DESC");
        
        int idIdx = c.getColumnIndex(COL_ID);
        int nameIdx = c.getColumnIndex(COL_NAME);
        int rollIdx = c.getColumnIndex(COL_ROLL);
        int deptIdx = c.getColumnIndex(COL_DEPT);
        int phoneIdx = c.getColumnIndex(COL_PHONE);
        int emailIdx = c.getColumnIndex(COL_EMAIL);
        int imageIdx = c.getColumnIndex(COL_IMAGE);

        if (c.moveToFirst()) {
            do {
                int id = idIdx != -1 ? c.getInt(idIdx) : -1;
                String name = nameIdx != -1 ? c.getString(nameIdx) : "";
                String roll = rollIdx != -1 ? c.getString(rollIdx) : "";
                String dept = deptIdx != -1 ? c.getString(deptIdx) : "";
                String phone = phoneIdx != -1 ? c.getString(phoneIdx) : "";
                String email = emailIdx != -1 ? c.getString(emailIdx) : "";
                String image = imageIdx != -1 ? c.getString(imageIdx) : null;
                
                list.add(new Student(id, name, roll, dept, phone, email, image));
            } while (c.moveToNext());
        }
        c.close();
        return list;
    }

    public int updateStudent(Student s) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_NAME, s.getName());
        cv.put(COL_ROLL, s.getRollNumber());
        cv.put(COL_DEPT, s.getDepartment());
        cv.put(COL_PHONE, s.getPhoneNumber());
        cv.put(COL_EMAIL, s.getEmail());
        cv.put(COL_IMAGE, s.getImagePath());
        return db.update(TABLE_NAME, cv, COL_ID + "=?", new String[]{String.valueOf(s.getId())});
    }

    public void deleteStudent(int id) {
        getWritableDatabase().delete(TABLE_NAME, COL_ID + "=?", new String[]{String.valueOf(id)});
    }

    public Student getStudentById(int id) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.query(TABLE_NAME, null, COL_ID + "=?", new String[]{String.valueOf(id)}, null, null, null);
        Student student = null;
        if (c != null) {
            if (c.moveToFirst()) {
                int nameIdx = c.getColumnIndex(COL_NAME);
                int rollIdx = c.getColumnIndex(COL_ROLL);
                int deptIdx = c.getColumnIndex(COL_DEPT);
                int phoneIdx = c.getColumnIndex(COL_PHONE);
                int emailIdx = c.getColumnIndex(COL_EMAIL);
                int imageIdx = c.getColumnIndex(COL_IMAGE);

                String name = nameIdx != -1 ? c.getString(nameIdx) : "";
                String roll = rollIdx != -1 ? c.getString(rollIdx) : "";
                String dept = deptIdx != -1 ? c.getString(deptIdx) : "";
                String phone = phoneIdx != -1 ? c.getString(phoneIdx) : "";
                String email = emailIdx != -1 ? c.getString(emailIdx) : "";
                String image = imageIdx != -1 ? c.getString(imageIdx) : null;

                student = new Student(id, name, roll, dept, phone, email, image);
            }
            c.close();
        }
        return student;
    }

    public List<Student> searchStudents(String query) {
        List<Student> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        String selection = COL_NAME + " LIKE ? OR " + COL_ROLL + " LIKE ?";
        String[] selectionArgs = new String[]{"%" + query + "%", "%" + query + "%"};
        Cursor c = db.query(TABLE_NAME, null, selection, selectionArgs, null, null, null);
        
        int idIdx = c.getColumnIndex(COL_ID);
        int nameIdx = c.getColumnIndex(COL_NAME);
        int rollIdx = c.getColumnIndex(COL_ROLL);
        int deptIdx = c.getColumnIndex(COL_DEPT);
        int phoneIdx = c.getColumnIndex(COL_PHONE);
        int emailIdx = c.getColumnIndex(COL_EMAIL);
        int imageIdx = c.getColumnIndex(COL_IMAGE);

        if (c.moveToFirst()) {
            do {
                int id = idIdx != -1 ? c.getInt(idIdx) : -1;
                String name = nameIdx != -1 ? c.getString(nameIdx) : "";
                String roll = rollIdx != -1 ? c.getString(rollIdx) : "";
                String dept = deptIdx != -1 ? c.getString(deptIdx) : "";
                String phone = phoneIdx != -1 ? c.getString(phoneIdx) : "";
                String email = emailIdx != -1 ? c.getString(emailIdx) : "";
                String image = imageIdx != -1 ? c.getString(imageIdx) : null;
                
                list.add(new Student(id, name, roll, dept, phone, email, image));
            } while (c.moveToNext());
        }
        c.close();
        return list;
    }
}
