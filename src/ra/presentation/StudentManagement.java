package ra.presentation;

import java.util.Scanner;

public class StudentManagement {
    public static void main(String[] args) {

        System.out.println("===QUAN LY SINH VIEN===");
        System.out.print("""
                1. Hien thi danh sach toan bo sinh vien
                2. Them sinh vien moi
                3. Cap nhat sinh vien theo ma sinh vien
                4. Xoa sinh vien theo max sinh vien
                5. Tim kiem sinh vien theo ten
                6. Loc  danh sach sinh vien gioi
                7. Sap xep danh sach sinh vien giam dan theo diem
                8. Thoat
                """);
        System.out.println("Nhap lua chon cua ban:");
        Scanner sc = new Scanner(System.in);
        int choice = Integer.parseInt(sc.nextLine());
        do {
            switch (choice) {
                case 1: {


                }
                case 2: {

                }
                case 3: {

                }
                case 4: {

                }
                case 5:{

                }
                case 6:{

                }
                case 7:{

                }
                case 8:{
                    System.out.println("Thoat chuong trinh");
                }
                default:
                    System.out.println("Nhap lai");
            }

        } while (choice != 8);

    }
}