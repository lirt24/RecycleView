package com.example.recycleview;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.widget.Toast;
import com.example.recycleview.adapter.MonAnAdapter;
import com.example.recycleview.model.MonAn;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity implements MonAnAdapter.OnItemClickListener{
    private RecyclerView recyclerView;
    private MonAnAdapter monAnAdapter;
    private List<MonAn> dsMonAn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        // 3. Ánh xạ RecyclerView
        recyclerView = findViewById(R.id.recyclerViewMonAn);

        // 4. Khởi tạo danh sách dữ liệu
        dsMonAn = new ArrayList<>();
        taoDuLieuMau(); // Gọi hàm tạo dữ liệu

        // 5. Khởi tạo Adapter
        // Truyền vào (danh sách dữ liệu, this)
        // "this" nghĩa là "Chính Activity này" sẽ xử lý click
        monAnAdapter = new MonAnAdapter(dsMonAn, this);

        // 6. Cấu hình RecyclerView
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(monAnAdapter);
    }
    private void taoDuLieuMau() {
        dsMonAn.add(new MonAn("Phở Bò", "Nước dùng đậm đà, bánh phở mềm", "50.000đ"));
        dsMonAn.add(new MonAn("Bánh Mì", "Pate, thịt nướng, rau thơm", "25.000đ"));
        dsMonAn.add(new MonAn("Cơm Tấm", "Sườn, bì, chả, trứng ốp la", "45.000đ"));
        dsMonAn.add(new MonAn("Bún Chả", "Thịt nướng than hoa, bún, rau sống", "40.000đ"));
        dsMonAn.add(new MonAn("Gỏi Cuốn", "Tôm, thịt, bún, rau, chấm mắm nêm", "30.000đ"));
        dsMonAn.add(new MonAn("Bún Bò", "Nước lèo đậm vị sả, giò heo, chả cua", "45.000đ"));
        dsMonAn.add(new MonAn("Bún Thịt Nướng", "Thịt nướng, đậu phộng, nước mắm chua ngọt", "40.000đ"));
        dsMonAn.add(new MonAn("Bún Mắm Nêm", "Mắm nêm đặc trưng, thịt heo quay", "35.000đ"));
        dsMonAn.add(new MonAn("Cơm Hến", "Đặc sản Huế, hến xào cay, mắm ruốc", "30.000đ"));
        dsMonAn.add(new MonAn("Cháo Lòng", "Cháo sệt, dồi, gan, phèo, quẩy giòn", "30.000đ"));
        dsMonAn.add(new MonAn("Cơm Chiên", "Cơm chiên Dương Châu, lạp xưởng, trứng", "40.000đ"));
    }

    // 7. Hàm xử lý khi item được click (Bắt buộc phải có)

    public void onItemClick(MonAn monAn) {
        // Hiển thị Toast với tên món ăn
        Toast.makeText(
                this,
                "Bạn đã chọn: " + monAn.getTenMon(),
                Toast.LENGTH_SHORT
        ).show();
    }
}