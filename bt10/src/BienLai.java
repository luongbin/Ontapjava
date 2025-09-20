import java.util.ArrayList;
import java.util.Scanner;

public class BienLai extends KhachHang {
    private int chiSoCu303;
    private int chiSoMoi303;

    private static ArrayList<BienLai> danhSach303 = new ArrayList<>();
    private static Scanner sc303 = new Scanner(System.in);

    public BienLai(String hoTenChuHo303, String soNha303, String maSoCongTo303,
                   int chiSoCu303, int chiSoMoi303) {
        super(hoTenChuHo303, soNha303, maSoCongTo303);
        this.chiSoCu303 = chiSoCu303;
        this.chiSoMoi303 = chiSoMoi303;
    }

    public double tinhTienDien() {
        return (chiSoMoi303 - chiSoCu303) * 750;
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Chỉ số cũ: " + chiSoCu303);
        System.out.println("Chỉ số mới: " + chiSoMoi303);
        System.out.println("Số tiền phải trả: " + tinhTienDien());
    }
    public static void nhapDanhSach() {
        System.out.print("Nhập số hộ dân: ");
        int n303 = Integer.parseInt(sc303.nextLine());

        for (int i = 0; i < n303; i++) {
            System.out.println("\n--- Hộ dân thứ " + (i + 1) + " ---");
            System.out.print("Họ tên chủ hộ: ");
            String hoTen303 = sc303.nextLine();
            System.out.print("Số nhà: ");
            String soNha303 = sc303.nextLine();
            System.out.print("Mã số công tơ: ");
            String maSo303 = sc303.nextLine();
            System.out.print("Chỉ số cũ: ");
            int chiSoCu303 = Integer.parseInt(sc303.nextLine());
            System.out.print("Chỉ số mới: ");
            int chiSoMoi303 = Integer.parseInt(sc303.nextLine());

            BienLai bl = new BienLai(hoTen303, soNha303, maSo303, chiSoCu303, chiSoMoi303);
            danhSach303.add(bl);
            System.out.println(">> Đã thêm biên lai.");
        }
    }

    public static void hienThiTatCa() {
        System.out.println("\n=== Danh sách biên lai ===");
        if (danhSach303.isEmpty()) {
            System.out.println("(Trống)");
            return;
        }
        for (BienLai bl : danhSach303) {
            bl.hienThiThongTin();
            System.out.println("----------------------------");
        }
    }

        // ================== Quản lý danh sách ==================
    public static void timTheoMaCongTo() {
        if (danhSach303.isEmpty()) {
            System.out.println("Danh sách biên lai trống!");
            return;
        }
        System.out.print("Nhập mã số công tơ cần tìm: ");
        String maSo303 = sc303.nextLine();

        boolean timThay303 = false;
        for (BienLai bl : danhSach303) {
            if (bl.getMaSoCongTo303().equalsIgnoreCase(maSo303)) {
                System.out.println("\n=== Thông tin biên lai ===");
                bl.hienThiThongTin();
                timThay303 = true;
                break;
            }
        }
        if (!timThay303) {
            System.out.println("Không tìm thấy hộ dân với mã công tơ: " + maSo303);
        }
    }

}
