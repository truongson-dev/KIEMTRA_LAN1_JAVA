package KTRA_LAN1;

import java.util.Scanner;

public class nhapLieu {
    static Scanner sc = new Scanner(System.in);

    public static int nhapSo(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Lỗi: Vui lòng nhập số!");
            }
        }
    }

    public static int nhapSoDuong(String message) {
        while (true) {
            int so = nhapSo(message);
            if (so > 0) {
                return so;
            }
            System.out.println("Lỗi: Số phải lớn hơn 0!");
        }
    }

    public static double nhapSoThuc(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Double.parseDouble(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Lỗi: Vui lòng nhập số thực!");
            }
        }
    }

    public static double nhapSoThucDuong(String message) {
        while (true) {
            double so = nhapSoThuc(message);
            if (so > 0) {
                return so;
            }
            System.out.println("Lỗi: Số phải lớn hơn 0!");
        }
    }

    public static String nhapChuoi(String message) {
        System.out.print(message);
        return sc.nextLine();
    }
}