import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc303 = new Scanner(System.in);
        int chon303;
        do {
            System.out.println("\n===== MENU QUẢN LÝ LƯƠNG CBGV =====");
            System.out.println("1. Nhập danh sách cán bộ giáo viên");
            System.out.println("2. Hiển thị tất cả cán bộ");
            System.out.println("3. Hiển thị lương thực lĩnh từng cán bộ");
            System.out.println("4. In danh sách cán bộ có lương thực lĩnh > 8,000,000");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            String line = sc303.nextLine();
            try {
                chon303 = Integer.parseInt(line);
            } catch (NumberFormatException e) {
                chon303 = -1;
            }

            switch (chon303) {
                case 1:
                    CBGV.nhapDanhSach();
                    break;
                case 2:
                    CBGV.hienThiTatCa();
                    break;
                case 3:
                    CBGV.tinhLuongThucLinhChoTatCa();
                    break;
                case 4:
                    CBGV.hienThiLuongLonHon8Tr();
                    break;
                case 0:
                    System.out.println("Thoát chương trình.");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (chon303 != 0);

        sc303.close();
    }
}
