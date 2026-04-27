package com.example.thelinh;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.thelinh.adapter.LoaiDoChoiAdapter;
import com.example.thelinh.dao.LoaiDoChoiDAO;
import com.example.thelinh.model.LoaiDoChoi;
import java.util.List;

public class LoaiDoChoiActivity extends AppCompatActivity {
    private LoaiDoChoiDAO dao;
    private LoaiDoChoiAdapter adapter;
    private EditText etTenLoai, etMoTa;
    private Button btnAdd;
    private LoaiDoChoi editingLoai = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_loai_do_choi);

        dao = new LoaiDoChoiDAO(this);
        etTenLoai = findViewById(R.id.etTenLoai);
        etMoTa = findViewById(R.id.etMoTa);
        btnAdd = findViewById(R.id.btnAddLoai);
        RecyclerView rv = findViewById(R.id.rvLoaiDoChoi);

        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new LoaiDoChoiAdapter(dao.getAll(), new LoaiDoChoiAdapter.OnItemClickListener() {
            @Override
            public void onEdit(LoaiDoChoi loai) {
                editingLoai = loai;
                etTenLoai.setText(loai.getTenLoai());
                etMoTa.setText(loai.getMoTa());
                btnAdd.setText("Cập nhật");
            }

            @Override
            public void onDelete(int maLoai) {
                dao.delete(maLoai);
                refreshData();
            }
        });
        rv.setAdapter(adapter);

        btnAdd.setOnClickListener(v -> {
            String ten = etTenLoai.getText().toString();
            String moTa = etMoTa.getText().toString();

            if (editingLoai == null) {
                LoaiDoChoi newLoai = new LoaiDoChoi(0, ten, moTa);
                dao.insert(newLoai);
            } else {
                editingLoai.setTenLoai(ten);
                editingLoai.setMoTa(moTa);
                dao.update(editingLoai);
                editingLoai = null;
                btnAdd.setText("Thêm Loại Mới");
            }
            etTenLoai.setText("");
            etMoTa.setText("");
            refreshData();
        });
    }

    private void refreshData() {
        adapter.setData(dao.getAll());
    }
}
