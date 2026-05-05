package com.club.ui;

public class clubui {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

        Scanner sc = new Scanner(System.in);
        EmployeeService service = new EmployeeServiceImpl();

        while (true) {

            System.out.println("\n========= XYZ SPORTS CLUB =========");
            System.out.println("1. Add Salaried Employee");
            System.out.println("2. Add Contract Employee");
            System.out.println("3. Add Vendor");
            System.out.println("4. Display All Employees");
            System.out.println("5. Display By Type");
            System.out.println("6. Search By ID");
            System.out.println("7. Search By Name");
            System.out.println("8. Salary By Designation");
            System.out.println("9. Display By Department (max 5)");
            System.out.println("10. Exit");

            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    service.addEmployee(new SalariedEmployee(
                            "Amit", "9999", "a@gmail.com",
                            "IT", "Developer", new Date(), 50000));
                    break;

                case 2:
                    service.addEmployee(new ContractEmployee(
                            "Neha", "8888", "n@gmail.com",
                            "HR", "Trainer", new Date(), 40, 500));
                    break;

                case 3:
                    service.addEmployee(new Vendor(
                            "Raj", "7777", "r@gmail.com",
                            "Admin", "Vendor", new Date(), 5, 10000));
                    break;

                case 4:
                    service.displayAllEmployees();
                    break;

                case 5:
                    System.out.print("Enter type (salaried/contract/vendor): ");
                    service.displayByType(sc.next());
                    break;

                case 6:
                    System.out.print("Enter ID: ");
                    service.searchById(sc.nextInt());
                    break;

                case 7:
                    System.out.print("Enter Name: ");
                    service.searchByName(sc.next());
                    break;

                case 8:
                    System.out.print("Enter Designation: ");
                    service.salaryByDesignation(sc.next());
                    break;

                case 9:
                    System.out.print("Enter Department: ");
                    service.displayByDepartment(sc.next());
                    break;

                case 10:
                    System.exit(0);
            }
        }
    }

	}

}
