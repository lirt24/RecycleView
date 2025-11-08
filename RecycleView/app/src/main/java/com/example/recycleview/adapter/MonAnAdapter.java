package com.example.recycleview.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

// Import 2 lớp quan trọng
import com.example.recycleview.R;
import com.example.recycleview.model.MonAn;

import java.util.List;

public class MonAnAdapter extends RecyclerView.Adapter<MonAnAdapter.MonAnViewHolder> {

    // 1. Interface để xử lý click
    public interface OnItemClickListener {
        void onItemClick(MonAn monAn);
    }

    private List<MonAn> dsMonAn;
    private OnItemClickListener listener;

    // 2. Constructor
    public MonAnAdapter(List<MonAn> dsMonAn, OnItemClickListener listener) {
        this.dsMonAn = dsMonAn;
        this.listener = listener;
    }

    // 3. Lớp ViewHolder bên trong
    public class MonAnViewHolder extends RecyclerView.ViewHolder {
        // Khai báo các View trong item_mon_an.xml
        TextView tvTenMonAn, tvMoTa, tvGiaTien;

        public MonAnViewHolder(@NonNull View itemView) {
            super(itemView);
            // Ánh xạ View
            tvTenMonAn = itemView.findViewById(R.id.tvTenMonAn);
            tvMoTa = itemView.findViewById(R.id.tvMoTa);
            tvGiaTien = itemView.findViewById(R.id.tvGiaTien);

            // 4. Gắn sự kiện click vào itemView (toàn bộ cái thẻ)
            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    int position = getAdapterPosition();
                    if (position != RecyclerView.NO_POSITION && listener != null) {
                        listener.onItemClick(dsMonAn.get(position));
                    }
                }
            });
        }
    }

    // 5. onCreateViewHolder: Tạo ViewHolder mới
    @NonNull
    @Override
    public MonAnViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // "Thổi phồng" (inflate) layout item_mon_an.xml
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_mon_an, parent, false);
        return new MonAnViewHolder(view);
    }

    // 6. onBindViewHolder: Gắn dữ liệu vào ViewHolder
    @Override
    public void onBindViewHolder(@NonNull MonAnViewHolder holder, int position) {
        MonAn monAnHienTai = dsMonAn.get(position);

        holder.tvTenMonAn.setText(monAnHienTai.getTenMon());
        holder.tvMoTa.setText(monAnHienTai.getMoTa());
        holder.tvGiaTien.setText(monAnHienTai.getGiaTien());
    }

    // 7. getItemCount: Trả về số lượng item
    @Override
    public int getItemCount() {
        return dsMonAn.size();
    }
}
