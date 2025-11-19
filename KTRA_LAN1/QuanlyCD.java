package KTRA_LAN1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class QuanlyCD {
    public ArrayList<CD> danhSachCD = new ArrayList<>();

    // Kiểm tra trùng mã CD
    public boolean kiemTraTrungMa(int maCD) {
        for (CD cd : danhSachCD) {
            if (cd.maCD == maCD) {
                return true;
            }
        }
        return false;
    }

    // Thêm CD mới
    public void themCD(int maCD, String tuaCD, String caSy, int soBaiHat, double giaThanh) {
        CD cd = new CD(maCD, tuaCD, caSy, soBaiHat, giaThanh);
        danhSachCD.add(cd);
    }

    // Tính tổng giá thành
    public double tinhTongGia() {
        double tong = 0;
        for (CD cd : danhSachCD) {
            tong += cd.giaThanh;
        }
        return tong;
    }

    // Sắp xếp theo tựa CD
    public void sapXepTheoTua() {
        Collections.sort(danhSachCD, new Comparator<CD>() {
            public int compare(CD cd1, CD cd2) {
                return cd1.tuaCD.compareToIgnoreCase(cd2.tuaCD);
            }
        });
    }

    // Tìm CD theo ca sỹ
    public ArrayList<CD> timTheoCaSy(String tenCaSy) {
        ArrayList<CD> ketQua = new ArrayList<>();
        for (CD cd : danhSachCD) {
            if (cd.caSy.equalsIgnoreCase(tenCaSy)) {
                ketQua.add(cd);
            }
        }
        return ketQua;
    }
}
