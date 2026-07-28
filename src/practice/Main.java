package practice;

import java.util.ArrayList;
import java.util.Scanner;

class Student {
    private int id;
    private String name;
    private double gpa;

    private static int counter = 1;

    public Student(String name, double gpa) {
        this.id = counter++;
        this.name = name;
        this.gpa = gpa;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public String getClassification() {
        if (gpa >= 8.5) {
            return "Xuất sắc";
        } else if (gpa >= 7.0) {
            return "Giỏi";
        } else if (gpa >= 5.5) {
            return "Khá";
        } else {
            return "Trung bình / Yếu";
        }
    }

    @Override
    public String toString() {
        return "Mã SV: " + id + " | Họ tên: " + name + " | GPA: " + gpa + " | Xếp loại: " + getClassification();
    }
}

public class Main {
    public static void main(String[] args) {
        ArrayList<Student> studentList = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n============ MENU ============");
            System.out.println("1. Nhập danh sách sinh viên");
            System.out.println("2. Hiển thị danh sách sinh viên");
            System.out.println("3. Tìm kiếm sinh viên theo tên");
            System.out.println("4. Phân loại sinh viên theo GPA");
            System.out.println("0. Thoát chương trình");
            System.out.println("==============================");
            System.out.print("Lựa chọn của bạn: ");

            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                choice = -1;
            }

            switch (choice) {
                case 1:
                    System.out.print("Nhập số lượng sinh viên muốn thêm: ");
                    int n = 0;
                    try {
                        n = Integer.parseInt(scanner.nextLine().trim());
                    } catch (NumberFormatException e) {
                        System.out.println("Số lượng không hợp lệ!");
                        break;
                    }

                    for (int i = 0; i < n; i++) {
                        System.out.println("--- Nhập thông tin sinh viên thứ " + (i + 1) + " ---");

                        String name;
                        while (true) {
                            System.out.print("Nhập họ tên sinh viên: ");
                            name = scanner.nextLine().trim();
                            if (name.isEmpty()) {
                                System.out.println("Tên không được để trống!");
                            } else {
                                break;
                            }
                        }

                        double gpa = -1;
                        while (true) {
                            System.out.print("Nhập điểm trung bình (GPA): ");
                            try {
                                gpa = Double.parseDouble(scanner.nextLine().trim());
                                if (gpa < 0.0 || gpa > 10.0) {
                                    System.out.println("GPA phải nằm trong khoảng từ 0.0 đến 10.0!");
                                } else {
                                    break;
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Vui lòng nhập một số thực hợp lệ!");
                            }
                        }

                        studentList.add(new Student(name, gpa));
                        System.out.println("Thêm sinh viên thành công!");
                    }
                    break;

                case 2:
                    if (studentList.isEmpty()) {
                        System.out.println("Danh sách sinh viên trống.");
                    } else {
                        System.out.println("\n--- DANH SÁCH SINH VIÊN ---");
                        for (Student s : studentList) {
                            System.out.println(s);
                        }
                    }
                    break;

                case 3:
                    if (studentList.isEmpty()) {
                        System.out.println("Danh sách sinh viên trống.");
                        break;
                    }
                    System.out.print("Nhập tên sinh viên cần tìm: ");
                    String searchName = scanner.nextLine().trim().toLowerCase();
                    boolean found = false;

                    System.out.println("\n--- KẾT QUẢ TÌM KIẾM ---");
                    for (Student s : studentList) {
                        if (s.getName().toLowerCase().contains(searchName)) {
                            System.out.println(s);
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("Không tìm thấy sinh viên có tên chứa: \"" + searchName + "\"");
                    }
                    break;

                case 4:
                    if (studentList.isEmpty()) {
                        System.out.println("Danh sách sinh viên trống.");
                        break;
                    }
                    System.out.println("\n--- PHÂN LOẠI SINH VIÊN THEO GPA ---");
                    for (Student s : studentList) {
                        System.out.println("Họ tên: " + s.getName() + " | GPA: " + s.getGpa() + " --> Xếp loại: " + s.getClassification());
                    }
                    break;

                case 0:
                    System.out.println("Đang thoát chương trình. Tạm biệt!");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng chọn từ 0 đến 4!");
            }
        } while (choice != 0);

        scanner.close();
    }
}