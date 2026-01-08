import java.util.ArrayList;
import java.util.Scanner;

public class bai3sessions3 {
    private static ArrayList<Double> luongNhanVien = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int luaChon;

        do {
            hienThiMenu();
            System.out.print("Lựa chọn của bạn: ");
            luaChon = scanner.nextInt();

            switch (luaChon) {
                case 1:
                    nhapLuongNhanVien();
                    break;
                case 2:
                    hienThiThongKe();
                    break;
                case 3:
                    tinhTongTienThuong();
                    break;
                case 4:
                    thoatChuongTrinh();
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn lại.");
            }
        } while (luaChon != 4);
    }

    private static void hienThiMenu() {
        System.out.println("\n" + "*".repeat(40) + " MENU NHẬP LƯƠNG " + "*".repeat(40));
        System.out.println("1. Nhập lương nhân viên");
        System.out.println("2. Hiển thị thống kê");
        System.out.println("3. Tính tổng số tiền thưởng cho nhân viên");
        System.out.println("4. Thoát");
    }

    private static void nhapLuongNhanVien() {
        System.out.println("\n--- Nhập lương nhân viên (nhập -1 để kết thúc) ---");

        while (true) {
            System.out.print("Nhập lương: ");
            double luong;

            try {
                luong = scanner.nextDouble();
            } catch (Exception e) {
                System.out.println("Lương không hợp lệ. Nhập lại.");
                scanner.nextLine(); // Xóa bộ đệm
                continue;
            }

            // Kiểm tra nếu là -1 thì dừng
            if (luong == -1) {
                break;
            }

            // Kiểm tra lương hợp lệ (0-500 triệu)
            if (luong < 0 || luong > 500000000) {
                System.out.println("Lương không hợp lệ. Nhập lại.");
                continue;
            }

            // Thêm lương vào danh sách
            luongNhanVien.add(luong);

            // Phân loại lương nhân viên
            String phanLoai = phanLoaiLuong(luong);
            System.out.println("→ Phân loại: " + phanLoai);
        }
    }

    private static String phanLoaiLuong(double luong) {
        if (luong < 5000000) {
            return "Thu nhập thấp";
        } else if (luong >= 5000000 && luong < 15000000) {
            return "Thu nhập trung bình";
        } else if (luong >= 15000000 && luong < 50000000) {
            return "Thu nhập khá";
        } else {
            return "Thu nhập cao";
        }
    }

    private static void hienThiThongKe() {
        System.out.println("\n--- Thống kê ---");

        if (luongNhanVien.isEmpty()) {
            System.out.println("Chưa có dữ liệu");
            return;
        }

        // Tính toán thống kê
        int soNhanVien = luongNhanVien.size();
        double tongLuong = 0;
        double luongCaoNhat = luongNhanVien.get(0);
        double luongThapNhat = luongNhanVien.get(0);

        for (double luong : luongNhanVien) {
            tongLuong += luong;

            if (luong > luongCaoNhat) {
                luongCaoNhat = luong;
            }

            if (luong < luongThapNhat) {
                luongThapNhat = luong;
            }
        }

        double luongTrungBinh = tongLuong / soNhanVien;

        // Hiển thị kết quả
        System.out.printf("Số nhân viên: %d\n", soNhanVien);
        System.out.printf("Tổng lương: %,.0f VND\n", tongLuong);
        System.out.printf("Lương trung bình: %,.0f VND\n", luongTrungBinh);
        System.out.printf("Lương cao nhất: %,.0f VND\n", luongCaoNhat);
        System.out.printf("Lương thấp nhất: %,.0f VND\n", luongThapNhat);
    }

    private static void tinhTongTienThuong() {
        System.out.println("\n--- Tính tổng số tiền thưởng nhân viên ---");

        if (luongNhanVien.isEmpty()) {
            System.out.println("Chưa có dữ liệu");
            return;
        }

        double tongTienThuong = 0;

        for (double luong : luongNhanVien) {
            double tiLeThuong = tinhTiLeThuong(luong);
            double tienThuong = luong * tiLeThuong;
            tongTienThuong += tienThuong;
        }

        System.out.printf("Tổng tiền thưởng nhân viên: %,.0f VND\n", tongTienThuong);
    }

    private static double tinhTiLeThuong(double luong) {
        if (luong >= 0 && luong < 5000000) {
            return 0.05; // 5%
        } else if (luong >= 5000000 && luong < 15000000) {
            return 0.10; // 10%
        } else if (luong >= 15000000 && luong < 50000000) {
            return 0.15; // 15%
        } else if (luong >= 50000000 && luong <= 100000000) {
            return 0.20; // 20%
        } else {
            return 0.25; // 25% cho lương > 100 triệu
        }
    }

    private static void thoatChuongTrinh() {
        System.out.println("Kết thúc chương trình.");
        scanner.close();
        System.exit(0);
    }
}