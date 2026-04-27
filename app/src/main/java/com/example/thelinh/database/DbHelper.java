package com.example.thelinh.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DbHelper extends SQLiteOpenHelper {
    public static final String DB_NAME = "ToyManager.db";
    public static final int DB_VERSION = 1;

    public DbHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Tạo bảng LoaiDoChoi
        String createTableLoaiDoChoi = "CREATE TABLE LoaiDoChoi (" +
                "maLoai INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "tenLoai TEXT NOT NULL, " +
                "moTa TEXT)";
        db.execSQL(createTableLoaiDoChoi);

        // Tạo bảng DoChoi
        String createTableDoChoi = "CREATE TABLE DoChoi (" +
                "maDoChoi INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "tenDoChoi TEXT NOT NULL, " +
                "maLoai INTEGER, " +
                "luaTuoi INTEGER, " +
                "hinhAnh TEXT, " +
                "gia REAL, " +
                "FOREIGN KEY (maLoai) REFERENCES LoaiDoChoi(maLoai))";
        db.execSQL(createTableDoChoi);

        // Chèn dữ liệu mẫu phong phú để test
        db.execSQL("INSERT INTO LoaiDoChoi (tenLoai, moTa) VALUES ('Gấu bông', 'Các loại gấu bông mềm mại')");
        db.execSQL("INSERT INTO LoaiDoChoi (tenLoai, moTa) VALUES ('Lắp ráp', 'Đồ chơi Lego và phát triển trí tuệ')");
        db.execSQL("INSERT INTO LoaiDoChoi (tenLoai, moTa) VALUES ('Giáo dục', 'Sách vải, thẻ học, bảng chữ cái')");
        db.execSQL("INSERT INTO LoaiDoChoi (tenLoai, moTa) VALUES ('Vận động', 'Xe đạp, bóng, đồ chơi ngoài trời')");

        // Đồ chơi thỏa mãn điều kiện lọc (Tuổi < 3 và Giá 50k - 100k)
        db.execSQL("INSERT INTO DoChoi (tenDoChoi, maLoai, luaTuoi, hinhAnh, gia) VALUES ('Gấu Teddy Nhỏ', 1, 2, 'teddy.png', 75000)");
        db.execSQL("INSERT INTO DoChoi (tenDoChoi, maLoai, luaTuoi, hinhAnh, gia) VALUES ('Bộ chữ cái gỗ', 3, 2, 'go.png', 65000)");
        db.execSQL("INSERT INTO DoChoi (tenDoChoi, maLoai, luaTuoi, hinhAnh, gia) VALUES ('Xe tập đi', 4, 1, 'xe.png', 95000)");
        db.execSQL("INSERT INTO DoChoi (tenDoChoi, maLoai, luaTuoi, hinhAnh, gia) VALUES ('Thú bông Voi Pink', 1, 1, 'voi.png', 80000)");

        // Đồ chơi KHÔNG thỏa mãn điều kiện lọc
        db.execSQL("INSERT INTO DoChoi (tenDoChoi, maLoai, luaTuoi, hinhAnh, gia) VALUES ('Lego City Police', 2, 6, 'lego.png', 120000)");
        db.execSQL("INSERT INTO DoChoi (tenDoChoi, maLoai, luaTuoi, hinhAnh, gia) VALUES ('Búp bê Barbie', 1, 5, 'doll.png', 55000)");
        db.execSQL("INSERT INTO DoChoi (tenDoChoi, maLoai, luaTuoi, hinhAnh, gia) VALUES ('Robot thông minh', 3, 5, 'robot.png', 500000)");
        db.execSQL("INSERT INTO DoChoi (tenDoChoi, maLoai, luaTuoi, hinhAnh, gia) VALUES ('Bóng đá size 4', 4, 4, 'ball.png', 45000)");
        db.execSQL("INSERT INTO DoChoi (tenDoChoi, maLoai, luaTuoi, hinhAnh, gia) VALUES ('Xếp hình mầm non', 2, 2, 'block.png', 30000)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS DoChoi");
        db.execSQL("DROP TABLE IF EXISTS LoaiDoChoi");
        onCreate(db);
    }

    @Override
    public void onConfigure(SQLiteDatabase db) {
        super.onConfigure(db);
        db.setForeignKeyConstraintsEnabled(true);
    }
}
