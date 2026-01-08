import java.util.ArrayList;
import java.util.Scanner;

public class bai2sessions3 {
    private static ArrayList<Double> diemHocVien = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int luaChon;

        do {
            hienThiMenu();
            System.out.print("Lựa chọn của bạn: ");
            luaChon = scanner.nextInt();

            switch (luaChon) {
                case 1:
                    nhapDiemHocVien();
                    break;
                case 2:
                    hienThiThongKe();
                    break;
                case 3:
                    thoatChuongTrinh();
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ. Vui lòng chọn lại.");
            }
        } while (luaChon != 3);
    }

    private static void hienThiMenu() {
        System.out.println("\n=== MENU ===");
        System.out.println("1. Nhập điểm học viên");
        System.out.println("2. Hiển thị thống kê");
        System.out.println("3. Thoát");
    }

    private static void nhapDiemHocVien() {
        System.out.println("\n--- Nhập điểm học viên (nhập -1 để dừng) ---");

        while (true) {
            System.out.print("Nhập điểm: ");
            double diem;

            try {
                diem = scanner.nextDouble();
            } catch (Exception e) {
                System.out.println("Điểm không hợp lệ. Nhập lại.");
                scanner.nextLine(); // Xóa bộ đệm
                continue;
            }

            // Kiểm tra nếu là -1 thì dừng
            if (diem == -1) {
                break;
            }

            // Kiểm tra điểm hợp lệ
            if (diem < 0 || diem > 10) {
                System.out.println("Điểm không hợp lệ. Nhập lại.");
                continue;
            }

            // Thêm điểm vào danh sách
            diemHocVien.add(diem);

            // Xếp loại học lực
            String xepLoai = xepLoaiHocLuc(diem);
            System.out.println("Học lực: " + xepLoai);
        }
    }

    private static String xepLoaiHocLuc(double diem) {
        if (diem >= 0 && diem < 5) {
            return "Yếu";
        } else if (diem >= 5 && diem < 7) {
            return "Trung bình";
        } else if (diem >= 7 && diem < 8) {
            return "Khá";
        } else if (diem >= 8 && diem < 9) {
            return "Giỏi";
        } else if (diem >= 9 && diem <= 10) {
            return "Xuất sắc";
        }
        return "Không xác định";
    }

    private static void hienThiThongKe() {
        System.out.println("\n--- KẾT QUẢ ---");

        if (diemHocVien.isEmpty()) {
            System.out.println("Chưa có dữ liệu");
            return;
        }

        // Tính toán thống kê
        int soHocVien = diemHocVien.size();
        double tongDiem = 0;
        double diemCaoNhat = diemHocVien.get(0);
        double diemThapNhat = diemHocVien.get(0);

        for (double diem : diemHocVien) {
            tongDiem += diem;

            if (diem > diemCaoNhat) {
                diemCaoNhat = diem;
            }

            if (diem < diemThapNhat) {
                diemThapNhat = diem;
            }
        }

        double diemTrungBinh = tongDiem / soHocVien;

        // Hiển thị kết quả
        System.out.printf("Số học viên đã nhập: %d\n", soHocVien);
        System.out.printf("Điểm trung bình: %.2f\n", diemTrungBinh);
        System.out.printf("Điểm cao nhất: %.2f\n", diemCaoNhat);
        System.out.printf("Điểm thấp nhất: %.2f\n", diemThapNhat);
    }

    private static void thoatChuongTrinh() {
        System.out.println("Kết thúc chương trình.");
        scanner.close();
        System.exit(0);
    }
}