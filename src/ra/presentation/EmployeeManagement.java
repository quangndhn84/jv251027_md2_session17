package ra.presentation;

import ra.business.EmployeeBusiness;
import ra.entity.Employee;

import java.sql.SQLOutput;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class EmployeeManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        do {
            System.out.println("*********QUẢN LÝ NHÂN VIÊN**************");
            System.out.println("1. Danh sách nhân viên");
            System.out.println("2. Thêm mới nhân viên");
            System.out.println("3. Cập nhật nhân viên");
            System.out.println("4. Xóa nhân viên");
            System.out.println("5. Tra cứu lương nhân viên");
            System.out.println("6. Tìm nhân viên theo tên");
            System.out.println("7. Sắp xếp nhân viên theo lương giảm dần");
            System.out.println("8. Thoát");
            System.out.print("Lựa chọn của bạn:");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    displayListEmployee();
                    break;
                case 2:
                    createEmployee(scanner);
                    break;
                case 3:
                    updateEmployee(scanner);
                    break;
                case 4:
                    deleteEmployee(scanner);
                    break;
                case 5:
                    getSalaryById(scanner);
                    break;
                case 6:
                    break;
                case 7:
                    break;
                case 8:
                    System.exit(0);
                default:
                    System.err.println("Vui lòng nhập từ 1-8");
            }
        } while (true);
    }

    public static void displayListEmployee() {
        List<Employee> listEmployees = EmployeeBusiness.findAll();
        listEmployees.forEach(System.out::println);
    }

    public static void createEmployee(Scanner scanner) {
        //1. Nhập thông tin nhân viên
        Employee employee = new Employee();
        employee.inputData(scanner);
        //2. Gọi business để thực hiện thêm mới
        boolean result = EmployeeBusiness.create(employee);
        if (result) {
            System.out.println("Thêm mới thành công");
        } else {
            System.err.println("Có lỗi trong quá trình thêm mới");
        }
    }

    public static void updateEmployee(Scanner scanner) {
        System.out.println("Nhập vào mã sinh viên cần cập nhật:");
        int empId = Integer.parseInt(scanner.nextLine());
        Employee employee = EmployeeBusiness.findById(empId);
        if (employee == null) {
            System.err.println("Mã nhân viên không tồn tại!!!");
            return;
        }
        boolean isExit = true;
        do {
            System.out.println("1. Cập nhật tên nhân viên");
            System.out.println("2. Cập nhật tuổi");
            System.out.println("3. Cập nhật lương");
            System.out.println("4. Cập nhật trạng thái");
            System.out.println("5. Thoát");
            System.out.print("Lựa chọn của bạn:");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1:
                    System.out.println("Nhập vào tên mới của nhân viên:");
                    employee.setEmpName(scanner.nextLine());
                    break;
                case 2:
                    System.out.println("Nhập vào tuổi mới của nhân viên:");
                    employee.setAge(Integer.parseInt(scanner.nextLine()));
                    break;
                case 3:
                    System.out.println("Nhập vào lương mới của nhân viên:");
                    employee.setSalary(Double.parseDouble(scanner.nextLine()));
                    break;
                case 4:
                    System.out.println("Nhập vào trạng thái mới của nhân viên:");
                    employee.setStatus(Boolean.parseBoolean(scanner.nextLine()));
                    break;
                case 5:
                    isExit = false;
                    break;
                default:
                    System.err.println("Vui lòng chọn từ 1-5");
            }
        } while (isExit);
        boolean result = EmployeeBusiness.updateEmployee(employee);
        if (result) {
            System.out.println("Cập nhật thành công");
        } else {
            System.err.println("Có lỗi trong quá trình cập nhật");
        }
    }

    public static void deleteEmployee(Scanner scanner) {
        System.out.println("Nhập vào mã nhân viên cần xóa:");
        int empId = Integer.parseInt(scanner.nextLine());
        Employee employee = EmployeeBusiness.findById(empId);
        if (employee == null) {
            System.err.println("Mã nhân viên không tồn tại!!!");
            return;
        }
        boolean result = EmployeeBusiness.delete(empId);
        if (result) {
            System.out.println("Xóa thành công");
        } else {
            System.err.println("Có lỗi trong quá trình xóa");
        }
        
    }

    public static void getSalaryById(Scanner scanner) {
        System.out.println("Nhập vào mã nhân viên cần tra cứu lương:");
        int empId = Integer.parseInt(scanner.nextLine());
        double salary = EmployeeBusiness.getSalaryById(empId);
        if (salary == 0) {
            System.err.println("Mã nhân viên không tồn tại!!!");
            return;
        }
        System.out.println("Lương nhân viên là: " + salary);
    }

    public static void sortEmployeeBySalaryDESC(){
        EmployeeBusiness.findAll().stream()
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .forEach(System.out::println);
    }
}
