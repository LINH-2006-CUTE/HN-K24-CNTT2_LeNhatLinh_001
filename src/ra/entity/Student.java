package ra.entity;

import java.util.Scanner;

public class Student {
    private String studentId;
    private String studentName;
    private int age;
    private double gpa;

    public Student() {
    }

    public Student(String studentId, String studentName, int age, double gpa) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.age = age;
        this.gpa = gpa;
    }

    // Getter và Setter
    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public void inputData(Scanner sc) {
        System.out.print("Nhap ID sinh vien: ");
        this.studentId = sc.nextLine();

        System.out.print("Nhap ten sinh vien: ");
        this.studentName = sc.nextLine();

        // Nhập tuổi có kiểm tra lỗi
        while (true) {
            try {
                System.out.print("Nhap tuoi sinh vien: ");
                String input = sc.nextLine();
                this.age = Integer.parseInt(input);
                if (this.age > 0) break;
                else System.out.println("Tuoi phai lon hon 0");
            } catch (NumberFormatException e) {
                System.out.println("nhap mot so nguyen cho tuoi");
            }
        }

        // Nhập GPA có kiểm tra lỗi
        while (true) {
            try {
                System.out.print("Nhap GPA cua sinh vien: ");
                String input = sc.nextLine();
                this.gpa = Double.parseDouble(input);
                if (this.gpa >= 0 && this.gpa <= 10) break;
                else System.out.println(" nhap dung gpa");
            } catch (NumberFormatException e) {
                System.out.println(" nhap so thap phan cho GPA (vi du: 8.5)!");
            }
        }
    }

    public void displayData() {
        System.out.printf("ID: %-10s | Ten: %-20s | Tuoi: %-5d | GPA: %.2f\n",
                studentId, studentName, age, gpa);
    }
}