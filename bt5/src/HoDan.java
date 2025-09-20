import java.util.*;

public class HoDan {
    private int soThanhVien303;
    private String soNha303;
    private List<Nguoi> thanhVien303;

    public void nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số nhà: ");
        soNha303 = sc.nextLine();
        System.out.print("Nhập số thành viên trong hộ: ");
        soThanhVien303 = Integer.parseInt(sc.nextLine());
        thanhVien303 = new ArrayList<>();

        for (int i = 0; i < soThanhVien303; i++) {
            System.out.println("==> Nhập thông tin thành viên " + (i + 1));
            Nguoi ng303 = new Nguoi();
            ng303.nhap();
            thanhVien303.add(ng303);
        }
    }

    public void hienThi() {
        System.out.println("Số nhà: " + soNha303 + ", Số thành viên: " + soThanhVien303);
        for (Nguoi ng : thanhVien303) {
            ng.hienThi();
        }
    }

    public boolean coNguoiTren80Tuoi() {
        int namHienTai303 = Calendar.getInstance().get(Calendar.YEAR);
        for (Nguoi ng : thanhVien303) {
            int tuoi303 = namHienTai303 - ng.getNgaySinh303();
            if (tuoi303 >= 80) {
                return true;
            }
        }
        return false;
    }
}
