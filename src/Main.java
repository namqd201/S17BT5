import java.util.Scanner;

public class Main {
    private static Management management = new Management();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n========= HỆ THỐNG QUẢN LÝ =========");
            System.out.println("1. Thêm nhân viên mới");
            System.out.println("2. Thêm dự án mới");
            System.out.println("3. Gán nhân viên vào dự án");
            System.out.println("4. Cập nhật lương nhân viên");
            System.out.println("5. Hiển thị danh sách nhân viên & dự án");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");

            int choice = -1;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số!");
                continue;
            }

            switch (choice) {
                case 1:
                    inputEmployee();
                    break;
                case 2:
                    inputProject();
                    break;
                case 3:
                    inputAssignment();
                    break;
                case 4:
                    inputUpdateSalary();
                    break;
                case 5:
                    management.listEmployeesAndProjects();
                    break;
                case 0:
                    System.out.println("Kết thúc chương trình.");
                    System.exit(0);
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    private static void inputEmployee() {
        try {
            System.out.print("Nhập tên nhân viên: ");
            String name = scanner.nextLine().trim();
            if (name.isEmpty()) throw new Exception("Tên không được để trống");

            System.out.print("Nhập phòng ban: ");
            String dept = scanner.nextLine().trim();
            if (dept.isEmpty()) throw new Exception("Phòng ban không được để trống");

            System.out.print("Nhập lương: ");
            double salary = Double.parseDouble(scanner.nextLine());
            if (salary < 0) throw new Exception("Lương phải lớn hơn hoặc bằng 0");

            Employee emp = new Employee(name, dept, salary);
            management.addEmployee(emp);

        } catch (NumberFormatException e) {
            System.out.println("Lỗi: Định dạng số không hợp lệ.");
        } catch (Exception e) {
            System.out.println("Lỗi nhập liệu: " + e.getMessage());
        }
    }

    private static void inputProject() {
        try {
            System.out.print("Nhập tên dự án: ");
            String name = scanner.nextLine().trim();
            if (name.isEmpty()) throw new Exception("Tên dự án không được để trống");

            System.out.print("Nhập ngân sách (Budget): ");
            double budget = Double.parseDouble(scanner.nextLine());
            if (budget < 0) throw new Exception("Ngân sách phải lớn hơn 0");

            Project proj = new Project(name, budget);
            management.addProject(proj);

        } catch (NumberFormatException e) {
            System.out.println("Lỗi: Định dạng số không hợp lệ.");
        } catch (Exception e) {
            System.out.println("Lỗi nhập liệu: " + e.getMessage());
        }
    }

    private static void inputAssignment() {
        try {
            System.out.print("Nhập ID Nhân viên: ");
            int empId = Integer.parseInt(scanner.nextLine());

            System.out.print("Nhập ID Dự án: ");
            int projId = Integer.parseInt(scanner.nextLine());

            System.out.print("Nhập Vai trò (Role): ");
            String role = scanner.nextLine().trim();
            if (role.isEmpty()) throw new Exception("Vai trò không được để trống");

            management.assignEmployeeToProject(empId, projId, role);

        } catch (NumberFormatException e) {
            System.out.println("Lỗi: ID phải là số nguyên.");
        } catch (Exception e) {
            System.out.println("Lỗi nhập liệu: " + e.getMessage());
        }
    }

    private static void inputUpdateSalary() {
        try {
            System.out.print("Nhập ID Nhân viên cần sửa lương: ");
            int empId = Integer.parseInt(scanner.nextLine());

            System.out.print("Nhập mức lương mới: ");
            double newSalary = Double.parseDouble(scanner.nextLine());
            if (newSalary < 0) throw new Exception("Lương phải lớn hơn hoặc bằng 0");

            management.updateEmployeeSalary(empId, newSalary);

        } catch (NumberFormatException e) {
            System.out.println("Lỗi: Định dạng số không hợp lệ.");
        } catch (Exception e) {
            System.out.println("Lỗi nhập liệu: " + e.getMessage());
        }
    }
}