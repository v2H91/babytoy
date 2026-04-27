package com.example.thelinh.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.example.thelinh.database.DbHelper;
import com.example.thelinh.model.LoaiDoChoi;
import java.util.ArrayList;
import java.util.List;

public class LoaiDoChoiDAO {
    private DbHelper dbHelper;

    public LoaiDoChoiDAO(Context context) {
        dbHelper = new DbHelper(context);
    }

    // Lấy toàn bộ danh sách loại đồ chơi
    public List<LoaiDoChoi> getAll() {
        List<LoaiDoChoi> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM LoaiDoChoi", null);
        if (cursor.moveToFirst()) {
            do {
                LoaiDoChoi ldc = new LoaiDoChoi();
                ldc.setMaLoai(cursor.getInt(0));
                ldc.setTenLoai(cursor.getString(1));
                ldc.setMoTa(cursor.getString(2));
                list.add(ldc);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }

    // Thêm loại đồ chơi mới
    public long insert(LoaiDoChoi ldc) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("tenLoai", ldc.getTenLoai());
        values.put("moTa", ldc.getMoTa());
        return db.insert("LoaiDoChoi", null, values);
    }

    // Cập nhật loại đồ chơi
    public int update(LoaiDoChoi ldc) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("tenLoai", ldc.getTenLoai());
        values.put("moTa", ldc.getMoTa());
        return db.update("LoaiDoChoi", values, "maLoai = ?", new String[]{String.valueOf(ldc.getMaLoai())});
    }

    // Xóa loại đồ chơi
    public int delete(int maLoai) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        return db.delete("LoaiDoChoi", "maLoai = ?", new String[]{String.valueOf(maLoai)});
    }
}
