package ra.business;

import ra.entity.Student;
import java.util.*;
import java.util.stream.Collectors;

public class StudentBusiness {
    private static StudentBusiness instance;
    private List<Student> students = new ArrayList<>();

    private StudentBusiness() {}

    public static StudentBusiness getInstance() {
        if (instance == null) {
            instance = new StudentBusiness();
        }
        return instance;
    }

    // Hiển thị danh sách
    public void displayStudentList() {
        if (students.isEmpty()) {
            System.out.println("Danh sach trong!");
            return;
        }
        students.forEach(Student::displayData);
    }

    // Thêm sinh viên
    public void addStudent(Scanner sc) {
        Student newStudent = new Student();
        newStudent.inputData(sc);
        students.add(newStudent);
        System.out.println("Them thanh cong!");
    }

    // Cập nhật theo ID
    public void updateStudent(Scanner sc) {
        System.out.print("Nhap ID can sua: ");
        String id = sc.nextLine();
        students.stream()
                .filter(s -> s.getStudentId().equals(id))
                .findFirst()
                .ifPresentOrElse(s -> {
                    s.inputData(sc);
                    System.out.println("Cap nhat thanh cong!");
                }, () -> System.out.println("Khong tim thay ID!"));
    }

    // Xóa sinh viên
    public void deleteStudent(Scanner sc) {
        System.out.print("Nhap ID can xoa: ");
        String id = sc.nextLine();
        boolean removed = students.removeIf(s -> s.getStudentId().equals(id));
        System.out.println(removed ? "Xoa thanh cong!" : "Khong tim thay ID!");
    }

    //  Tìm kiếm theo tên
    public void searchByName(Scanner sc) {
        System.out.print("Nhap ten can tim: ");
        String name = sc.nextLine();
        List<Student> result = students.stream()
                .filter(s -> s.getStudentName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
        result.forEach(Student::displayData);
    }

    // Lọc sinh viên giỏi
    public void filterGoodStudents() {
        students.stream()
                .filter(s -> s.getGpa() >= 8.0)
                .forEach(Student::displayData);
    }

    // Sắp xếp giảm dần theo điểm
    public void sortStudentDescending() {

    }
}