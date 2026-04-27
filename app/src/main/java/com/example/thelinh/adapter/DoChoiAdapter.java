package com.example.thelinh.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.thelinh.R;
import com.example.thelinh.model.DoChoi;
import java.util.List;

public class DoChoiAdapter extends RecyclerView.Adapter<DoChoiAdapter.DoChoiViewHolder> {
    private List<DoChoi> list;

    public DoChoiAdapter(List<DoChoi> list) {
        this.list = list;
    }

    public void setData(List<DoChoi> list) {
        this.list = list;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public DoChoiViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_do_choi, parent, false);
        return new DoChoiViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull DoChoiViewHolder holder, int position) {
        DoChoi dc = list.get(position);
        if (dc == null) return;

        holder.tvTenDoChoi.setText(dc.getTenDoChoi());
        holder.tvLoai.setText("Loại: " + dc.getTenLoai());
        holder.tvGia.setText(String.format("Giá: %,.0f đ", dc.getGia()));
        holder.tvLuaTuoi.setText("Độ tuổi: " + dc.getLuaTuoi() + "+");
    }

    @Override
    public int getItemCount() {
        return list != null ? list.size() : 0;
    }

    class DoChoiViewHolder extends RecyclerView.ViewHolder {
        TextView tvTenDoChoi, tvLoai, tvGia, tvLuaTuoi;

        public DoChoiViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTenDoChoi = itemView.findViewById(R.id.tvTenDoChoi);
            tvLoai = itemView.findViewById(R.id.tvLoai);
            tvGia = itemView.findViewById(R.id.tvGia);
            tvLuaTuoi = itemView.findViewById(R.id.tvLuaTuoi);
        }
    }
}
