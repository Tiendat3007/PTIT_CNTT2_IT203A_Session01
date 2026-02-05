import java.util.Scanner;
public class bt1 {
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        System.out.println("nhap ma sach");
        String bookID=sc.nextLine();

          System.out.println("nhap ten sach:");
        String bookName =sc.nextLine();
        
          System.out.println("nhap nam xuat ban sach:");
        int publishYear =sc.nextInt();
        
          System.out.println("nhap gia sach:");
        Double price =sc.nextDouble();
        
          System.out.println("nhap trinh trang sach sach(true/false:)");
        Boolean isAvailable =sc.nextBoolean();
        
        int tuoitho = 2026 - publishYear;

        System.out.printf("---PHIEU THONG TIN SACH---\nten sach: %s\nma so: %s | tuoi tho: %d nam\n gia ban: %f VND\ntrinh trang: %s",bookName,bookID,tuoitho,price,(isAvailable ? "con ban" : "het") );
    }
    
    
}
