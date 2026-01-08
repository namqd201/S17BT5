import java.sql.*;

public class Management {

    // 1. Thêm nhân viên mới (Kiểm tra trùng tên)
    public void addEmployee(Employee employee) {
        if (isEmployeeNameExists(employee.getName())) {
            System.out.println("Lỗi: Tên nhân viên '" + employee.getName() + "' đã tồn tại!");
            return;
        }

        String sql = "INSERT INTO Employee (name, department, salary) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, employee.getName());
            pstmt.setString(2, employee.getDepartment());
            pstmt.setDouble(3, employee.getSalary());

            int rows = pstmt.executeUpdate();
            if (rows > 0) System.out.println("Thêm nhân viên thành công!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 2. Thêm dự án mới (Kiểm tra trùng tên)
    public void addProject(Project project) {
        if (isProjectNameExists(project.getName())) {
            System.out.println("Lỗi: Tên dự án '" + project.getName() + "' đã tồn tại!");
            return;
        }

        String sql = "INSERT INTO Project (name, budget) VALUES (?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, project.getName());
            pstmt.setDouble(2, project.getBudget());

            int rows = pstmt.executeUpdate();
            if (rows > 0) System.out.println("Thêm dự án thành công!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 3. Gán nhân viên vào dự án (Kiểm tra tồn tại cả 2 ID)
    public void assignEmployeeToProject(int empId, int projId, String role) {
        if (!isEmployeeExists(empId)) {
            System.out.println("Lỗi: Nhân viên ID " + empId + " không tồn tại.");
            return;
        }
        if (!isProjectExists(projId)) {
            System.out.println("Lỗi: Dự án ID " + projId + " không tồn tại.");
            return;
        }

        String sql = "INSERT INTO Assignment (employee_id, project_id, role) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, empId);
            pstmt.setInt(2, projId);
            pstmt.setString(3, role);

            pstmt.executeUpdate();
            System.out.println("Phân công thành công!");

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("Lỗi: Nhân viên này đã được phân công vào dự án này rồi.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 4. Cập nhật lương nhân viên
    public void updateEmployeeSalary(int empId, double newSalary) {
        if (!isEmployeeExists(empId)) {
            System.out.println("Lỗi: Nhân viên ID " + empId + " không tồn tại.");
            return;
        }

        String sql = "UPDATE Employee SET salary = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setDouble(1, newSalary);
            pstmt.setInt(2, empId);

            pstmt.executeUpdate();
            System.out.println("Cập nhật lương thành công!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 5. Hiển thị nhân viên và dự án họ tham gia (JOIN tables)
    public void listEmployeesAndProjects() {
        String sql = "SELECT e.id, e.name, e.department, p.name AS project_name, a.role " +
                "FROM Employee e " +
                "LEFT JOIN Assignment a ON e.id = a.employee_id " +
                "LEFT JOIN Project p ON a.project_id = p.id " +
                "ORDER BY e.id";

        System.out.println("\n--- DANH SÁCH NHÂN VIÊN & DỰ ÁN ---");
        System.out.printf("%-5s %-20s %-15s %-20s %-15s\n", "ID", "Tên NV", "Phòng ban", "Dự án", "Vai trò");
        System.out.println("-------------------------------------------------------------------------------");

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String dept = rs.getString("department");
                String projName = rs.getString("project_name");
                String role = rs.getString("role");

                if (projName == null) {
                    projName = "(Chưa tham gia)";
                    role = "-";
                }

                System.out.printf("%-5d %-20s %-15s %-20s %-15s\n", id, name, dept, projName, role);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // --- Các hàm phụ trợ kiểm tra dữ liệu ---

    private boolean isEmployeeNameExists(String name) {
        String sql = "SELECT count(*) FROM Employee WHERE name = ?";
        return checkCount(sql, name);
    }

    private boolean isProjectNameExists(String name) {
        String sql = "SELECT count(*) FROM Project WHERE name = ?";
        return checkCount(sql, name);
    }

    private boolean checkCount(String sql, String param) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, param);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    private boolean isEmployeeExists(int id) {
        String sql = "SELECT count(*) FROM Employee WHERE id = ?";
        return checkIdExists(sql, id);
    }

    private boolean isProjectExists(int id) {
        String sql = "SELECT count(*) FROM Project WHERE id = ?";
        return checkIdExists(sql, id);
    }

    private boolean checkIdExists(String sql, int id) {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}