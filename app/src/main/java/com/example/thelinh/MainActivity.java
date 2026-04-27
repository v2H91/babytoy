package com.example.thelinh;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.thelinh.adapter.DoChoiAdapter;
import com.example.thelinh.dao.DoChoiDAO;
import com.example.thelinh.model.DoChoi;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private DoChoiDAO doChoiDAO;
    private DoChoiAdapter adapter;
    private RecyclerView rvDoChoi;
    private Button btnAll, btnSearch, btnManageLoai, btnAddDoChoi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        doChoiDAO = new DoChoiDAO(this);

        rvDoChoi = findViewById(R.id.rvDoChoi);
        btnAll = findViewById(R.id.btnAll);
        btnSearch = findViewById(R.id.btnSearch);
        btnManageLoai = findViewById(R.id.btnManageLoai);
        btnAddDoChoi = findViewById(R.id.btnAddDoChoi);

        rvDoChoi.setLayoutManager(new LinearLayoutManager(this));
        
        adapter = new DoChoiAdapter(doChoiDAO.getAll());
        rvDoChoi.setAdapter(adapter);

        btnAll.setOnClickListener(v -> {
            adapter.setData(doChoiDAO.getAll());
        });

        btnSearch.setOnClickListener(v -> {
            showFilterDialog();
        });

        btnManageLoai.setOnClickListener(v -> {
            startActivity(new Intent(this, LoaiDoChoiActivity.class));
        });

        btnAddDoChoi.setOnClickListener(v -> {
            startActivity(new Intent(this, AddDoChoiActivity.class));
        });
    }

    private void showFilterDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        LayoutInflater inflater = getLayoutInflater();
        View dialogView = inflater.inflate(R.layout.dialog_filter, null);
        builder.setView(dialogView);

        EditText etMaxAge = dialogView.findViewById(R.id.etMaxAge);
        EditText etMinPrice = dialogView.findViewById(R.id.etMinPrice);
        EditText etMaxPrice = dialogView.findViewById(R.id.etMaxPrice);
        Button btnApply = dialogView.findViewById(R.id.btnApply);
        Button btnCancel = dialogView.findViewById(R.id.btnCancel);

        AlertDialog dialog = builder.create();

        btnApply.setOnClickListener(v -> {
            try {
                String ageStr = etMaxAge.getText().toString();
                String minPriceStr = etMinPrice.getText().toString();
                String maxPriceStr = etMaxPrice.getText().toString();

                // Giá trị mặc định nếu để trống
                int maxAge = ageStr.isEmpty() ? 100 : Integer.parseInt(ageStr);
                double minPrice = minPriceStr.isEmpty() ? 0 : Double.parseDouble(minPriceStr);
                double maxPrice = maxPriceStr.isEmpty() ? 999999999 : Double.parseDouble(maxPriceStr);

                List<DoChoi> filteredList = doChoiDAO.searchDoChoi(maxAge, minPrice, maxPrice);
                adapter.setData(filteredList);
                dialog.dismiss();
            } catch (Exception e) {
                // Xử lý lỗi định dạng số nếu cần
            }
        });

        btnCancel.setOnClickListener(v -> dialog.dismiss());

        dialog.show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        adapter.setData(doChoiDAO.getAll());
    }
}
