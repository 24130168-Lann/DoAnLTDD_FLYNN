package com.example.doanltdd_flynn.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.doanltdd_flynn.MainActivity;
import com.example.doanltdd_flynn.R;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class HomeFragment extends Fragment {

    private boolean laKhach;

    public HomeFragment() {

    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

   
        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();

        
        laKhach = user == null || user.isAnonymous();

       
        if (laKhach) {
            return inflater.inflate(
                    R.layout.fragment_home_guest,
                    container,
                    false
            );
        }

        return inflater.inflate(
                R.layout.fragment_home,
                container,
                false
        );
    }

    @Override
    public void onViewCreated(
            @NonNull View view,
            @Nullable Bundle savedInstanceState) {

        super.onViewCreated(view, savedInstanceState);

      
        TextView tvDate = view.findViewById(R.id.tvDate);
        TextView tvGreeting = view.findViewById(R.id.tvGreeting);
        TextView tvUserName = view.findViewById(R.id.tvUserName);
        EditText edtSearch = view.findViewById(R.id.edtSearch);

      
        capNhatNgayThang(tvDate);

        
        capNhatThongTinNguoiDung(tvUserName, tvGreeting);

        
        xuLyTimKiem(edtSearch);

        if (laKhach) {
           
            xuLyGiaoDienKhach(view);
        } else {
          
            xuLyGiaoDienNguoiDung(view);
        }

       
        xuLyKhuVucKhamPha(view);
    }

    private void capNhatNgayThang(TextView tvDate) {

        if (tvDate == null) return;

        Locale locale = new Locale("vi", "VN");

        SimpleDateFormat sdf = new SimpleDateFormat(
                "EEEE, 'ngày' dd 'tháng' MM 'năm' yyyy",
                locale
        );

        String ngayHienTai = sdf.format(new Date());

        ngayHienTai = ngayHienTai.substring(0, 1).toUpperCase(locale)
                + ngayHienTai.substring(1);

        tvDate.setText(ngayHienTai);
    }

    private void capNhatThongTinNguoiDung(
            TextView tvUserName,
            TextView tvGreeting) {

        if (tvUserName == null || tvGreeting == null) return;

        String tenNguoiDung = tvUserName.getText().toString().trim();

        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();

        if (!laKhach && user != null) {

            if (user.getDisplayName() != null
                    && !user.getDisplayName().trim().isEmpty()) {

                tenNguoiDung = user.getDisplayName().trim();
                tvUserName.setText(tenNguoiDung);
            }

            if (tenNguoiDung.isEmpty()) {
                tenNguoiDung = "Bạn";
                tvUserName.setText(tenNguoiDung);
            }

        } else {
            tenNguoiDung = "bạn";
        }

        Calendar calendar = Calendar.getInstance();
        int gioHienTai = calendar.get(Calendar.HOUR_OF_DAY);

        String loiChao;

        if (gioHienTai >= 5 && gioHienTai < 12) {
            loiChao = "Chào buổi sáng, ";

        } else if (gioHienTai >= 12 && gioHienTai < 18) {
            loiChao = "Chào buổi chiều, ";

        } else {
            loiChao = "Chào buổi tối, ";
        }

        tvGreeting.setText(loiChao + tenNguoiDung + "!");
    }

    private void xuLyGiaoDienKhach(View view) {

        Button btnGuestLogin = view.findViewById(R.id.btnGuestLogin);

        if (btnGuestLogin != null) {

            btnGuestLogin.setOnClickListener(v -> {
                // Kết nối màn hình Đăng nhập / Đăng ký.
                // sang màn hình đăng nhập hoặc đăng ký tại đây.

                hienThongBao(
                        "Màn hình Đăng nhập / Đăng ký sẽ được kết nối sau."
                );
            });
        }
    }

    private void xuLyGiaoDienNguoiDung(View view) {

        Button btnDiary = view.findViewById(R.id.btnDiary);
        TextView tvSeeAll = view.findViewById(R.id.tvSeeAll);
        if (btnDiary != null) {

            btnDiary.setOnClickListener(v -> {
                // Kết nối nút này với chức năng Ghi nhật ký chăm sóc cây.

                hienThongBao(
                        "Chức năng Ghi nhật ký sẽ được kết nối sau."
                );
            });
        }
        if (tvSeeAll != null) {

            tvSeeAll.setOnClickListener(v -> {

                if (getActivity() instanceof MainActivity) {

                    ((MainActivity) requireActivity())
                            .openFragment(R.id.nav_my_plants);
                }
            });
        }
    }

    private void xuLyTimKiem(EditText edtSearch) {

        if (edtSearch == null) return;

        edtSearch.setOnEditorActionListener((textView, actionId, event) -> {

            if (actionId == EditorInfo.IME_ACTION_SEARCH
                    || actionId == EditorInfo.IME_ACTION_DONE) {

                String tuKhoa = edtSearch.getText().toString().trim();

                if (tuKhoa.isEmpty()) {
                    hienThongBao("Vui lòng nhập nội dung cần tìm.");
                    return true;
                }
                // Kết nối từ khóa tìm kiếm với chức năng tìm kiếm cây, bệnh cây hoặc kiến thức.

                hienThongBao("Từ khóa tìm kiếm: " + tuKhoa);

                return true;
            }

            return false;
        });
    }

    private void xuLyKhuVucKhamPha(View view) {

        ganSuKienTODO(
                view,
                R.id.tvSeeEncyclopedia,
                "PHẦN NÀY BẠN LÀM: Kết nối màn hình Bách khoa."
        );

        ganSuKienTODO(
                view,
                R.id.cardLeafyVegetables,
                "PHẦN NÀY BẠN LÀM: Mở danh mục Rau ăn lá."
        );

        ganSuKienTODO(
                view,
                R.id.cardFruitTrees,
                "PHẦN NÀY BẠN LÀM: Mở danh mục Cây ăn quả."
        );

        ganSuKienTODO(
                view,
                R.id.cardFlowers,
                "PHẦN NÀY BẠN LÀM: Mở danh mục Hoa."
        );

        ganSuKienTODO(
                view,
                R.id.cardMedicinalPlants,
                "PHẦN NÀY BẠN LÀM: Mở danh mục Dược liệu."
        );

        ganSuKienTODO(
                view,
                R.id.tvSeeKnowledge,
                "PHẦN NÀY BẠN LÀM: Kết nối danh sách Kiến thức hữu ích."
        );

        ganSuKienTODO(
                view,
                R.id.cardKnowledgeOne,
                "PHẦN NÀY BẠN LÀM: Mở bài viết Cách nhận biết cây thiếu nước."
        );

        ganSuKienTODO(
                view,
                R.id.cardKnowledgeTwo,
                "PHẦN NÀY BẠN LÀM: Mở bài viết Phòng sâu bệnh cho lá cây."
        );

        // CỘNG ĐỒNG
        ganSuKienTODO(
                view,
                R.id.tvSeeCommunity,
                "PHẦN NÀY BẠN LÀM: Kết nối màn hình Cộng đồng."
        );

        ganSuKienTODO(
                view,
                R.id.cardCommunityPost,
                "PHẦN NÀY BẠN LÀM: Mở chi tiết bài đăng cộng đồng."
        );
    }
    private void ganSuKienTODO(
            View root,
            int viewId,
            String thongBao) {

        View item = root.findViewById(viewId);

        if (item != null) {
            item.setOnClickListener(v -> hienThongBao(thongBao));
        }
    }
    private void hienThongBao(String noiDung) {

        if (isAdded()) {
            Toast.makeText(
                    requireContext(),
                    noiDung,
                    Toast.LENGTH_SHORT
            ).show();
        }
    }
}
