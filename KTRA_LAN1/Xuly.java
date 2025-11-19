package KTRA_LAN1;
import java.util.ArrayList;

public class Xuly {
    QuanlyCD qlCD = new QuanlyCD();
    Quanlytheloai qlTL = new Quanlytheloai();
    nhapLieu nhapLieu = new nhapLieu();

    public void themCD() {
        System.out.println("\n--- Thêm CD ---");
        int maCD = nhapLieu.nhapSo("Nhập mã CD: ");
        
        if (qlCD.kiemTraTrungMa(maCD)) {
            System.out.println("Mã CD đã tồn tại!");
            return;
        }
        
        String tuaCD = nhapLieu.nhapChuoi("Nhập tựa CD: ");
        String caSy = nhapLieu.nhapChuoi("Nhập tên ca sỹ: ");
        int soBaiHat = nhapLieu.nhapSoDuong("Nhập số bài hát: ");
        double giaThanh = nhapLieu.nhapSoThucDuong("Nhập giá thành: ");
        
        qlCD.themCD(maCD, tuaCD, caSy, soBaiHat, giaThanh);
        System.out.println("Thêm CD thành công!");
    }

    public void thongKeCD() {
        System.out.println("\n--- Thống kê CD ---");
        System.out.println("Số lượng CD: " + qlCD.danhSachCD.size());
        System.out.println("Tổng giá thành: " + qlCD.tinhTongGia());
    }

    public void sapXepCD() {
        qlCD.sapXepTheoTua();
        System.out.println("Đã sắp xếp CD theo tên!");
    }

    public void xemTatCaCD() {
        System.out.println("\n--- DANH SÁCH CD ---");
        if (qlCD.danhSachCD.isEmpty()) {
            System.out.println("Chưa có CD nào!");
            return;
        }
        
        // In tiêu đề bảng
        System.out.println("┌───────┬──────────────────────────────┬────────────────────┬──────────┬──────────────┐");
        System.out.println("│ Mã CD │ Tựa CD                       │ Ca sỹ              │ Số bài   │ Giá thành   │");
        System.out.println("├───────┼──────────────────────────────┼────────────────────┼──────────┼──────────────┤");
        
        // In dữ liệu
        for (CD cd : qlCD.danhSachCD) {
            System.out.printf("│ %-5d │ %-28s │ %-18s │ %-8d │ %,-12.2f │\n", 
                            cd.maCD, cd.tuaCD, cd.caSy, cd.soBaiHat, cd.giaThanh);
        }
        
        // In chân bảng
        System.out.println("└───────┴──────────────────────────────┴────────────────────┴──────────┴──────────────┘");
    }

    public void timCDTheoCaSy() {
        System.out.println("\n--- Tìm CD theo ca sỹ ---");
        String tenCaSy = nhapLieu.nhapChuoi("Nhập tên ca sỹ: ");
        ArrayList<CD> ketQua = qlCD.timTheoCaSy(tenCaSy);
        
        if (ketQua.isEmpty()) {
            System.out.println("Không tìm thấy CD của ca sỹ: " + tenCaSy);
        } else {
            System.out.println("\n--- KẾT QUẢ TÌM KIẾM ---");
            System.out.println("┌───────┬──────────────────────────────┬────────────────────┬──────────┬──────────────┐");
            System.out.println("│ Mã CD │ Tựa CD                       │ Ca sỹ              │ Số bài   │ Giá thành   │");
            System.out.println("├───────┼──────────────────────────────┼────────────────────┼──────────┼──────────────┤");
            
            for (CD cd : ketQua) {
                System.out.printf("│ %-5d │ %-28s │ %-18s │ %-8d │ %,-12.2f │\n", 
                                cd.maCD, cd.tuaCD, cd.caSy, cd.soBaiHat, cd.giaThanh);
            }
            
            System.out.println("└───────┴──────────────────────────────┴────────────────────┴──────────┴──────────────┘");
        }
    }

    public void themTheLoai() {
        System.out.println("\n--- Thêm thể loại ---");
        String tenTheLoai = nhapLieu.nhapChuoi("Nhập tên thể loại: ");
        qlTL.themTheLoai(tenTheLoai);
        System.out.println("Thêm thể loại thành công!");
    }

    public void themCDVaoTheLoai() {
        System.out.println("\n--- Thêm CD vào thể loại ---");
        
        if (qlCD.danhSachCD.isEmpty()) {
            System.out.println("Chưa có CD nào!");
            return;
        }
        
        if (qlTL.danhSachTheLoai.isEmpty()) {
            System.out.println("Chưa có thể loại nào!");
            return;
        }
        
        // Hiển thị CD dạng bảng
        System.out.println("Danh sách CD:");
        System.out.println("┌───┬──────────────────────────────┬────────────────────┐");
        System.out.println("│ # │ Tựa CD                       │ Ca sỹ              │");
        System.out.println("├───┼──────────────────────────────┼────────────────────┤");
        for (int i = 0; i < qlCD.danhSachCD.size(); i++) {
            CD cd = qlCD.danhSachCD.get(i);
            System.out.printf("│ %-1d │ %-28s │ %-18s │\n", 
                            (i+1), cd.tuaCD, cd.caSy);
        }
        System.out.println("└───┴──────────────────────────────┴────────────────────┘");
        
        int chonCD = nhapLieu.nhapSo("Chọn CD (theo số): ") - 1;
        if (chonCD < 0 || chonCD >= qlCD.danhSachCD.size()) {
            System.out.println("Chọn CD sai!");
            return;
        }
        
        // Hiển thị thể loại dạng bảng
        System.out.println("Danh sách thể loại:");
        System.out.println("┌───┬──────────────────────────────┐");
        System.out.println("│ # │ Tên thể loại                 │");
        System.out.println("├───┼──────────────────────────────┤");
        for (int i = 0; i < qlTL.danhSachTheLoai.size(); i++) {
            TheLoai tl = qlTL.danhSachTheLoai.get(i);
            System.out.printf("│ %-1d │ %-28s │\n", (i+1), tl.tenTheLoai);
        }
        System.out.println("└───┴──────────────────────────────┘");
        
        int chonTL = nhapLieu.nhapSo("Chọn thể loại (theo số): ") - 1;
        if (chonTL < 0 || chonTL >= qlTL.danhSachTheLoai.size()) {
            System.out.println("Chọn thể loại sai!");
            return;
        }
        
        CD cdChon = qlCD.danhSachCD.get(chonCD);
        TheLoai tlChon = qlTL.danhSachTheLoai.get(chonTL);
        
        if (qlTL.themCDVaoTheLoai(tlChon.tenTheLoai, cdChon)) {
            System.out.println("Thêm CD vào thể loại thành công!");
        } else {
            System.out.println("CD đã có trong thể loại này!");
        }
    }

    public void xemCDTheoTheLoai() {
        System.out.println("\n--- Xem CD theo thể loại ---");
        String tenTheLoai = nhapLieu.nhapChuoi("Nhập tên thể loại: ");
        TheLoai tl = qlTL.timTheLoai(tenTheLoai);
        
        if (tl == null) {
            System.out.println("Không tìm thấy thể loại!");
            return;
        }
        
        System.out.println("\n--- THỂ LOẠI: " + tl.tenTheLoai.toUpperCase() + " ---");
        if (tl.danhSachCD.isEmpty()) {
            System.out.println("Chưa có CD nào trong thể loại này!");
        } else {
            System.out.println("┌───────┬──────────────────────────────┬────────────────────┬──────────┬──────────────┐");
            System.out.println("│ Mã CD │ Tựa CD                       │ Ca sỹ              │ Số bài   │ Giá thành   │");
            System.out.println("├───────┼──────────────────────────────┼────────────────────┼──────────┼──────────────┤");
            
            for (CD cd : tl.danhSachCD) {
                System.out.printf("│ %-5d │ %-28s │ %-18s │ %-8d │ %,-12.2f │\n", 
                                cd.maCD, cd.tuaCD, cd.caSy, cd.soBaiHat, cd.giaThanh);
            }
            
            System.out.println("└───────┴──────────────────────────────┴────────────────────┴──────────┴──────────────┘");
        }
    }

    public void thongKeTheLoai() {
        System.out.println("\n--- THỐNG KÊ THEO THỂ LOẠI ---");
        if (qlTL.danhSachTheLoai.isEmpty()) {
            System.out.println("Chưa có thể loại nào!");
            return;
        }
        
        System.out.println("┌──────────────────────────────┬──────────┐");
        System.out.println("│ Thể loại                     │ Số CD    │");
        System.out.println("├──────────────────────────────┼──────────┤");
        
        for (TheLoai tl : qlTL.danhSachTheLoai) {
            System.out.printf("│ %-28s │ %-8d │\n", 
                            tl.tenTheLoai, tl.danhSachCD.size());
        }
        
        System.out.println("└──────────────────────────────┴──────────┘");
        
        // Thống kê tổng
        int tongCD = 0;
        for (TheLoai tl : qlTL.danhSachTheLoai) {
            tongCD += tl.danhSachCD.size();
        }
        System.out.printf("Tổng số CD trong tất cả thể loại: %d\n", tongCD);
    }
}