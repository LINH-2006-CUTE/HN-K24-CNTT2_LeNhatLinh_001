package ra.presentation;

import ra.business.StudentBusiness;

import java.util.Scanner;

public class StudentManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentBusiness business = StudentBusiness.getInstance();
        int choice;

        do {
            System.out.println("\n=== QUAN LY SINH VIEN ===");
            System.out.println("1. Hien thi danh sach");
            System.out.println("2. Them sinh vien");
            System.out.println("3. Cap nhat sinh vien");
            System.out.println("4. Xoa sinh vien");
            System.out.println("5. Tim kiem theo ten");
            System.out.println("6. Loc sinh vien gioi");
            System.out.println("7. Sap xep giam dan");
            System.out.println("8. Thoat");
            System.out.print("Chon: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> business.displayStudentList();
                case 2 -> business.addStudent(sc);
                case 3 -> business.updateStudent(sc);
                case 4 -> business.deleteStudent(sc);
                case 5 -> business.searchByName(sc);
                case 6 -> business.filterGoodStudents();
                case 7 -> business.sortStudentDescending();
                case 8 -> System.out.println("Tam biet!");
                default -> System.out.println("Lua chon khong hop le!");
            }
        } while (choice != 8);
    }
}