import java.util.ArrayList;
import java.util.Scanner;

public class QLCB {
    private ArrayList<CanBo> dsCanBo303 = new ArrayList<>();
    private Scanner sc303 = new Scanner(System.in);

    public void nhapThongTin() {
        System.out.println("Nhập loại cán bộ (1. Công nhân, 2. Kỹ sư, 3. Nhân viên): ");
        int loai303 = Integer.parseInt(sc303.nextLine());

        System.out.print("Họ tên: ");
        String hoTen303 = sc303.nextLine();
        System.out.print("Ngày sinh: ");
        String ngaySinh303 = sc303.nextLine();
        System.out.print("Giới tính: ");
        String gioiTinh303 = sc303.nextLine();
        System.out.print("Địa chỉ: ");
        String diaChi303 = sc303.nextLine();

        switch (loai303) {
            case 1:
                System.out.print("Bậc công nhân (1-7): ");
                int bac303 = Integer.parseInt(sc303.nextLine());
                dsCanBo303.add(new CongNhan(hoTen303, ngaySinh303, gioiTinh303, diaChi303, bac303));
                break;
            case 2:
                System.out.print("Ngành đào tạo: ");
                String nganh303 = sc303.nextLine();
                dsCanBo303.add(new KySu(hoTen303, ngaySinh303, gioiTinh303, diaChi303, nganh303));
                break;
            case 3:
                System.out.print("Công việc: ");
                String congViec303 = sc303.nextLine();
                dsCanBo303.add(new NhanVien(hoTen303, ngaySinh303, gioiTinh303, diaChi303, congViec303));
                break;
            default:
                System.out.println("Loại cán bộ không hợp lệ!");
        }
    }

    public void timKiemTheoTen(String ten303) {
        for (CanBo cb303 : dsCanBo303) {
            if (cb303.getHoTen().equalsIgnoreCase(ten303)) {
                System.out.println("===== Thông tin cán bộ =====");
                cb303.hienThiThongTin();
                return;
            }
        }
        System.out.println("Không tìm thấy cán bộ có tên: " + ten303);
    }

    public void hienThiTatCa() {
        for (CanBo cb303 : dsCanBo303) {
            System.out.println("----------------------------");
            cb303.hienThiThongTin();
        }
    }
}
