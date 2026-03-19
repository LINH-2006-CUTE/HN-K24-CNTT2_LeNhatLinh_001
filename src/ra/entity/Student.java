package ra.entity;

import java.util.Scanner;

public class Student {
    String studentId;
    String studentName;
    int age;
    double gpa;

    void inputData(Scanner scanner) {
        System.out.print("Nhap thong tin sinh vien:");
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap ID sinh vien:");
        System.out.println("Nhap ten sinh vien:");
        System.out.println("Nhap tuoi sinh vien:");
        System.out.println("Nhap  GPA cua sinh vien");
    }

    // 2 constructor k tham so va co tham so
    public String getStudentId() {
        return studentId;
    }

    public void setStudentId() {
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


    void displayData() {

        System.out.println("ID: %5s |" + studentId + "Ten: %50s |" + studentName + "Tuoi: %10d |" + age + "GPA: %10d |" + gpa);
    }
}