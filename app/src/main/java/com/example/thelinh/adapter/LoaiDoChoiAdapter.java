package com.example.thelinh.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.thelinh.R;
import com.example.thelinh.model.LoaiDoChoi;
import java.util.List;

public class LoaiDoChoiAdapter extends RecyclerView.Adapter<LoaiDoChoiAdapter.ViewHolder> {
    private List<LoaiDoChoi> list;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onEdit(LoaiDoChoi loai);
        void onDelete(int maLoai);
    }

    public LoaiDoChoiAdapter(List<LoaiDoChoi> list, OnItemClickListener listener) {
        this.list = list;
        this.listener = listener;
    }

    public void setData(List<LoaiDoChoi> list) {
        this.list = list;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_loai_do_choi, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        LoaiDoChoi item = list.get(position);
        holder.tvTenLoai.setText(item.getTenLoai());
        holder.tvMoTa.setText(item.getMoTa());
        holder.btnEdit.setOnClickListener(v -> listener.onEdit(item));
        holder.btnDelete.setOnClickListener(v -> listener.onDelete(item.getMaLoai()));
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTenLoai, tvMoTa;
        ImageButton btnEdit, btnDelete;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTenLoai = itemView.findViewById(R.id.tvTenLoai);
            tvMoTa = itemView.findViewById(R.id.tvMoTa);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}
