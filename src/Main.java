import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.Table;

import java.math.BigDecimal;
import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Helper helper = new Helper();
        helper.displayLogo();

        Staff staff1 = new Staff(1001, "Panhawath", "Male", "Developer", BigDecimal.valueOf(1000), true);
        Staff staff2 = new Staff(1002, "Hansol", "Male", "Designer", BigDecimal.valueOf(800), false);
        List<Staff> staff = new ArrayList<>();
        staff.add(staff1);
        staff.add(staff2);

        while (true) {
            try {
                helper.displayMenu();
                int opt = Integer.parseInt(input.nextLine());
                switch (opt) {
                    case 0 -> {
                        System.out.println("Exiting Staff Management System...");
                        System.exit(0);
                    }
                    case 1 -> {
                        System.out.println();
                        System.out.println("VIEW ALL STAFF");
                        // 1. Create Table columns and style
                        Table table = new Table(6, BorderStyle.UNICODE_BOX_HEAVY_BORDER_WIDE);

                        // 2. Add Table header
                        table.addCell("ID");
                        table.addCell("NAME");
                        table.addCell("GENDER");
                        table.addCell("POSITION");
                        table.addCell("SALARY");
                        table.addCell("STATUS");

                        // 3. Add table body
                        for (int i = staff.size(); i > 0; i--) {
                            table.addCell(String.valueOf(staff.get(i - 1).getId()));
                            table.addCell(String.valueOf(staff.get(i - 1).getName()));
                            table.addCell(String.valueOf(staff.get(i - 1).getGender()));
                            table.addCell(String.valueOf(staff.get(i - 1).getPosition()));
                            table.addCell(String.valueOf(staff.get(i - 1).getSalary()));
                            table.addCell(staff.get(i - 1).getStatus() ? "Active" : "Inactive");
                        }

                        // 4. Render table
                        System.out.println(table.render());
                    }
                    case 2 -> {
                        Staff newStaff = new Staff();
                        System.out.println();
                        System.out.println("ADD NEW STAFF");

                        System.out.print(">> Enter ID: ");
                        newStaff.setId(Integer.parseInt(input.nextLine()));

                        System.out.print(">> Enter Name: ");
                        newStaff.setName(input.nextLine());

                        System.out.print(">> Enter Gender: ");
                        newStaff.setGender(input.nextLine());

                        System.out.print(">> Enter Position: ");
                        newStaff.setPosition(input.nextLine());

                        System.out.print(">> Enter Salary: ");
                        newStaff.setSalary(BigDecimal.valueOf(Double.parseDouble(input.nextLine())));

                        System.out.print(">> Enter Status (true/false): ");
                        newStaff.setStatus(Boolean.parseBoolean(input.nextLine()));
                        staff.add(newStaff);

                    }
                    default -> {
                        System.out.println("Invalid option. Please try again.");
                    }
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }

    }

}

