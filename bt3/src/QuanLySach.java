import java.util.ArrayList;
import java.util.Scanner;

public class QuanLySach {
    private ArrayList<TaiLieu> danhSach303 = new ArrayList<>();
    private Scanner sc303 = new Scanner(System.in);

    // Nhập tài liệu
    public void nhapThongTin() {
        System.out.println("Chọn loại tài liệu (1. Sách, 2. Tạp chí, 3. Báo): ");
        int chon303 = Integer.parseInt(sc303.nextLine());

        System.out.print("Nhập mã tài liệu: ");
        String ma303 = sc303.nextLine();
        System.out.print("Nhập tên NXB: ");
        String nxb303 = sc303.nextLine();
        System.out.print("Nhập số bản phát hành: ");
        int soBan303 = Integer.parseInt(sc303.nextLine());

        TaiLieu tl303 = null;

        switch (chon303) {
            case 1:
                System.out.print("Nhập tên tác giả: ");
                String tg303 = sc303.nextLine();
                System.out.print("Nhập số trang: ");
                int trang303 = Integer.parseInt(sc303.nextLine());
                tl303 = new Sach(ma303, nxb303, soBan303, tg303, trang303);
                break;
            case 2:
                System.out.print("Nhập số phát hành: ");
                int soPH303 = Integer.parseInt(sc303.nextLine());
                System.out.print("Nhập tháng phát hành: ");
                int thang303 = Integer.parseInt(sc303.nextLine());
                tl303 = new TapChi(ma303, nxb303, soBan303, soPH303, thang303);
                break;
            case 3:
                System.out.print("Nhập ngày phát hành: ");
                String ngay303 = sc303.nextLine();
                tl303 = new Bao(ma303, nxb303, soBan303, ngay303);
                break;
            default:
                System.out.println("Lựa chọn không hợp lệ!");
                return;
        }

        danhSach303.add(tl303);
        System.out.println(">>> Đã thêm tài liệu thành công!");
    }

    // Tìm kiếm theo mã
    public void timKiemTheoMa() {
        System.out.print("Nhập mã tài liệu cần tìm: ");
        String ma303 = sc303.nextLine();

        for (TaiLieu tl303 : danhSach303) {
            if (tl303.getMaTaiLieu().equalsIgnoreCase(ma303)) {
                tl303.hienThiThongTin();
                return;
            }
        }
        System.out.println("Không tìm thấy tài liệu có mã: " + ma303);
    }

    // Tìm kiếm theo loại
    public void timKiemTheoLoai() {
        System.out.println("Chọn loại (1. Sách, 2. Tạp chí, 3. Báo): ");
        int loai303 = Integer.parseInt(sc303.nextLine());

        for (TaiLieu tl303 : danhSach303) {
            switch (loai303) {
                case 1:
                    if (tl303 instanceof Sach) tl303.hienThiThongTin();
                    break;
                case 2:
                    if (tl303 instanceof TapChi) tl303.hienThiThongTin();
                    break;
                case 3:
                    if (tl303 instanceof Bao) tl303.hienThiThongTin();
                    break;
            }
        }
    }

    // Hiển thị tất cả
    public void hienThiTatCa() {
        for (TaiLieu tl303 : danhSach303) {
            tl303.hienThiThongTin();
            System.out.println("-------------------");
        }
    }
}
