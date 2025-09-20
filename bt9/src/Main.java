import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        QuanLyMuonSach ql303 = new QuanLyMuonSach();
        Scanner sc303 = new Scanner(System.in);
        int chon303;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Nhập thẻ mượn");
            System.out.println("2. Hiển thị tất cả thẻ mượn");
            System.out.println("3. Danh sách sách cần trả cuối tháng");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            chon303 = sc303.nextInt();
            sc303.nextLine();

            switch (chon303) {
                case 1:
                    ql303.nhapTheMuon();
                    break;
                case 2:
                    ql303.hienThiTatCa();
                    break;
                case 3:
                    ql303.hienThiTraCuoiThang();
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
