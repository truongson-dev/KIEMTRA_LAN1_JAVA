package KTRA_LAN1;
import java.util.ArrayList;

public class Quanlytheloai {
    public ArrayList<TheLoai> danhSachTheLoai = new ArrayList<>();

    // Thêm thể loại mới
    public void themTheLoai(String tenTheLoai) {
        TheLoai tl = new TheLoai(tenTheLoai);
        danhSachTheLoai.add(tl);
    }

    // Tìm thể loại theo tên
    public TheLoai timTheLoai(String tenTheLoai) {
        for (TheLoai tl : danhSachTheLoai) {
            if (tl.tenTheLoai.equalsIgnoreCase(tenTheLoai)) {
                return tl;
            }
        }
        return null;
    }

    // Thêm CD vào thể loại
    public boolean themCDVaoTheLoai(String tenTheLoai, CD cd) {
        TheLoai tl = timTheLoai(tenTheLoai);
        if (tl != null) {
            // Kiểm tra trùng mã CD trong thể loại
            for (CD existing : tl.danhSachCD) {
                if (existing.maCD == cd.maCD) {
                    return false;
                }
            }
            tl.danhSachCD.add(cd);
            return true;
        }
        return false;
    }

    // Thống kê số lượng CD theo thể loại
    public void thongKe() {
        for (TheLoai tl : danhSachTheLoai) {
            System.out.println(tl.tenTheLoai + ": " + tl.danhSachCD.size() + " CD");
        }
    }
}