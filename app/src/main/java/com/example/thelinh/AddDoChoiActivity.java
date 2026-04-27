package com.example.thelinh;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.thelinh.dao.DoChoiDAO;
import com.example.thelinh.dao.LoaiDoChoiDAO;
import com.example.thelinh.model.DoChoi;
import com.example.thelinh.model.LoaiDoChoi;
import java.util.List;

public class AddDoChoiActivity extends AppCompatActivity {
    private EditText etTen, etTuoi, etGia, etHinh;
    private Spinner spLoai;
    private Button btnSave;
    private DoChoiDAO doChoiDAO;
    private LoaiDoChoiDAO loaiDAO;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_do_choi);

        doChoiDAO = new DoChoiDAO(this);
        loaiDAO = new LoaiDoChoiDAO(this);

        etTen = findViewById(R.id.etTenDoChoi);
        etTuoi = findViewById(R.id.etLuaTuoi);
        etGia = findViewById(R.id.etGia);
        etHinh = findViewById(R.id.etHinhAnh);
        spLoai = findViewById(R.id.spLoaiDoChoi);
        btnSave = findViewById(R.id.btnSave);

        // Đổ dữ liệu vào Spinner LoaiDoChoi
        List<LoaiDoChoi> listLoai = loaiDAO.getAll();
        ArrayAdapter<LoaiDoChoi> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, listLoai);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spLoai.setAdapter(adapter);

        btnSave.setOnClickListener(v -> {
            try {
                String ten = etTen.getText().toString();
                int tuoi = Integer.parseInt(etTuoi.getText().toString());
                double gia = Double.parseDouble(etGia.getText().toString());
                String hinh = etHinh.getText().toString();
                LoaiDoChoi selectedLoai = (LoaiDoChoi) spLoai.getSelectedItem();

                if (selectedLoai == null) {
                    Toast.makeText(this, "Vui lòng chọn loại đồ chơi", Toast.LENGTH_SHORT).show();
                    return;
                }

                DoChoi dc = new DoChoi(0, ten, selectedLoai.getMaLoai(), tuoi, hinh, gia);
                if (doChoiDAO.insert(dc) > 0) {
                    Toast.makeText(this, "Thêm thành công", Toast.LENGTH_SHORT).show();
                    finish();
                }
            } catch (Exception e) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
