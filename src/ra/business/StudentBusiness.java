package ra.business;

import ra.entity.Student;

import java.util.ArrayList;
import java.util.List;

public class StudentBusiness extends Student {
    // studentbusiness ton tai 1 instance (desgin pattern)
    List<Student> students = new ArrayList<>();

    @Override
    public String getStudentId() {
        return super.getStudentId();
    }

    @Override
    public String getStudentName() {
        return super.getStudentName();
    }

    @Override
    public int getAge() {
        return super.getAge();
    }

    @Override
    public void setAge(int age) {
        super.setAge(age);
    }

    @Override
    public double getGpa() {
        return super.getGpa();
    }

    // su dung Java 8
    // hien thi dnah sach sinh vien theo bang
    void displayStudentList() {
        System.out.println("Hien thi danh sach sinh vien theo dang bang:");

    }
    // them sinh vien

    public void addStudent() {
        for (int i = 0; i < students.size(); i++) {
            System.out.println("Them moi sinh viens");
            System.out.println("Nhap id sinh vien");

            if (students.contains(getStudentId() == null)) {
                System.out.println("Nhap lai max sinh vien");
            }
        }
    }

    // cho nhap thong tin muon cap nhat
    public void updateStudent(String idStudent) {
        System.out.println("Ban muon cap nhat theo ma sinh vien?");

    }

    // xoa sinh vien theo m sinh vien
    public void deleteStudent() {
        System.out.println("xoa sinh vien theo ma sinh vien");
        List<Student> deleteStudent = new ArrayList<>();
        if (students.equals(null)) {
            System.out.println("ma sinh vie khong ton tai trong he thong");
        }
    }

    // tim kiem theo ten
    public void searchByName() {
        System.out.println("Tim kiem theo ten sinh vien");
        if (students == null) {
            System.out.println("Khong tim thay snh vien nao");
        } else if (students.equals(students)) {
            System.out.println("Ten trung");
        } else {
            System.out.println("ten sinh vien can tim la:" + getStudentName());
        }

    }

    // loc danh sach sinh vien gioi
    public void goodStudent() {
        System.out.println("lo sinh vien gioi theo gpa >= 8.0");
        List<Student> studentList = new ArrayList<>();
    }

    // sap xep sinh vien theo diem giam dan
    public void sortStudent() {

    }
}