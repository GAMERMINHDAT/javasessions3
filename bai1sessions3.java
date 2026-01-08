import java.util.Scanner;

public class bai1sessions3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Nhập thông tin từ người dùng
        System.out.print("Tên khách hàng: ");
        String tenKhachHang = scanner.nextLine();

        System.out.print("Tên sản phẩm: ");
        String tenSanPham = scanner.nextLine();

        System.out.print("Giá sản phẩm: ");
        double giaSanPham = scanner.nextDouble();

        System.out.print("Số lượng mua: ");
        int soLuong = scanner.nextInt();

        System.out.print("Khách có thẻ thành viên hay không (true/false): ");
        boolean laThanhVien = scanner.nextBoolean();

        // Tính toán
        double thanhTien = giaSanPham * soLuong;
        double giamGia = 0;

        if (laThanhVien) {
            giamGia = thanhTien * 0.1;
        }

        double tienVAT = (thanhTien - giamGia) * 0.08;
        double tongTienThanhToan = thanhTien - giamGia + tienVAT;

        // In kết quả
        System.out.println("\n=== HÓA ĐƠN THANH TOÁN ===");
        System.out.printf("Khách hàng: %s%n", tenKhachHang);
        System.out.printf("Sản phẩm: %s%n", tenSanPham);
        System.out.printf("Giá: %,.0f VNĐ%n", giaSanPham);
        System.out.printf("Số lượng: %d%n", soLuong);
        System.out.printf("Thành tiền: %,.0f VNĐ%n", thanhTien);
        System.out.printf("Giảm giá: %,.0f VNĐ%n", giamGia);
        System.out.printf("Tiền VAT: %,.0f VNĐ%n", tienVAT);
        System.out.printf("Tổng tiền thanh toán: %,.0f VNĐ%n", tongTienThanhToan);

        scanner.close();
    }
}