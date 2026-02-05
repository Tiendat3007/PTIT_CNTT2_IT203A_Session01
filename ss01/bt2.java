import java.util.Scanner;

public class bt2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Nhập dữ liệu
        System.out.print("nhap so ngay tre (n): ");
        int n = sc.nextInt();

        System.out.print("nhap so luong sach muon (m): ");
        int m = sc.nextInt();

        double total = n * m * 5000;

        if (n > 7 && m >= 3) {
            total = total * 1.2; 
        }

        System.out.printf("Tổng tiền phạt: %.0f VND%n", total);

        boolean khoaThe = total > 50000;
        System.out.println("Yêu cầu khóa thẻ: " + khoaThe);
    }
}
