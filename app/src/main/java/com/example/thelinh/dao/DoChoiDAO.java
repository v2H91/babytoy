package com.example.thelinh.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.example.thelinh.database.DbHelper;
import com.example.thelinh.model.DoChoi;
import java.util.ArrayList;
import java.util.List;

public class DoChoiDAO {
    private DbHelper dbHelper;

    public DoChoiDAO(Context context) {
        dbHelper = new DbHelper(context);
    }

    // Thêm đồ chơi
    public long insert(DoChoi dc) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("tenDoChoi", dc.getTenDoChoi());
        values.put("maLoai", dc.getMaLoai());
        values.put("luaTuoi", dc.getLuaTuoi());
        values.put("hinhAnh", dc.getHinhAnh());
        values.put("gia", dc.getGia());
        return db.insert("DoChoi", null, values);
    }

    // Cập nhật đồ chơi
    public int update(DoChoi dc) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("tenDoChoi", dc.getTenDoChoi());
        values.put("maLoai", dc.getMaLoai());
        values.put("luaTuoi", dc.getLuaTuoi());
        values.put("hinhAnh", dc.getHinhAnh());
        values.put("gia", dc.getGia());
        return db.update("DoChoi", values, "maDoChoi = ?", new String[]{String.valueOf(dc.getMaDoChoi())});
    }

    // Xóa đồ chơi
    public int delete(int maDoChoi) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        return db.delete("DoChoi", "maDoChoi = ?", new String[]{String.valueOf(maDoChoi)});
    }

    // Lấy toàn bộ đồ chơi (JOIN với LoaiDoChoi để lấy tên loại)
    public List<DoChoi> getAll() {
        String sql = "SELECT dc.*, ldc.tenLoai FROM DoChoi dc " +
                     "INNER JOIN LoaiDoChoi ldc ON dc.maLoai = ldc.maLoai";
        return getListFromSql(sql, null);
    }

    // Liệt kê đồ chơi theo loại
    public List<DoChoi> getDoChoiByLoai(int maLoai) {
        String sql = "SELECT dc.*, ldc.tenLoai FROM DoChoi dc " +
                     "INNER JOIN LoaiDoChoi ldc ON dc.maLoai = ldc.maLoai " +
                     "WHERE dc.maLoai = ?";
        return getListFromSql(sql, new String[]{String.valueOf(maLoai)});
    }

    // Tìm đồ chơi theo yêu cầu linh hoạt
    public List<DoChoi> searchDoChoi(int maxAge, double minPrice, double maxPrice) {
        String sql = "SELECT dc.*, ldc.tenLoai FROM DoChoi dc " +
                     "INNER JOIN LoaiDoChoi ldc ON dc.maLoai = ldc.maLoai " +
                     "WHERE dc.luaTuoi < ? AND dc.gia BETWEEN ? AND ?";
        return getListFromSql(sql, new String[]{
                String.valueOf(maxAge), 
                String.valueOf(minPrice), 
                String.valueOf(maxPrice)
        });
    }

    // Helper method để tránh lặp lại code cursor
    private List<DoChoi> getListFromSql(String sql, String[] args) {
        List<DoChoi> list = new ArrayList<>();
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery(sql, args);
        if (cursor.moveToFirst()) {
            do {
                DoChoi dc = new DoChoi();
                dc.setMaDoChoi(cursor.getInt(0));
                dc.setTenDoChoi(cursor.getString(1));
                dc.setMaLoai(cursor.getInt(2));
                dc.setLuaTuoi(cursor.getInt(3));
                dc.setHinhAnh(cursor.getString(4));
                dc.setGia(cursor.getDouble(5));
                dc.setTenLoai(cursor.getString(6)); // Lấy tên loại từ kết quả JOIN
                list.add(dc);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }
}
