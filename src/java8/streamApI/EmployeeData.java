package java8.streamApI;

import java.time.LocalDate;
import java.util.List;

public class EmployeeData
{
    public static List<EmployeeObj> getEmployeeObjs() {
        return List.of(
                new EmployeeObj(
                        101,
                        "Rajesh",
                        "Kumar",
                        "rajesh.kumar@example.com",
                        "+91-9876543210",
                        "IT",
                        "Senior Software Engineer",
                        LocalDate.of(2020, 3, 15),
                        85000.00,
                        "M-201",
                        "Bangalore",
                        "Full-time",
                        true
                ),

                new EmployeeObj(
                        102,
                        "Priya",
                        "Sharma",
                        "priya.sharma@example.com",
                        "+91-9988776655",
                        "IT",
                        "Software Engineer",
                        LocalDate.of(2021, 6, 10),
                        85000.00,
                        "M-202",
                        "Bangalore",
                        "Full-time",
                        true
                ),

                new EmployeeObj(
                        103,
                        "Anand",
                        "Patel",
                        "anand.patel@example.com",
                        "+91-9087654321",
                        "HR",
                        "HR Executive",
                        LocalDate.of(2019, 11, 5),
                        52000.00,
                        "M-204",
                        "Hyderabad",
                        "Full-time",
                        true
                ),

                new EmployeeObj(
                        104,
                        "Meera",
                        "Reddy",
                        "meera.reddy@example.com",
                        "+91-9871234567",
                        "Finance",
                        "Accounts Manager",
                        LocalDate.of(2018, 1, 20),
                        75000.00,
                        "M-205",
                        "Chennai",
                        "Full-time",
                        true
                ),

                new EmployeeObj(
                        105,
                        "Vikas",
                        "Yadav",
                        "vikas.yadav@example.com",
                        "+91-8765432109",
                        "IT",
                        "DevOps Engineer",
                        LocalDate.of(2021, 9, 12),
                        78000.00,
                        "M-201",
                        "Bangalore",
                        "Full-time",
                        true
                ),

                new EmployeeObj(
                        106,
                        "Sneha",
                        "Gupta",
                        "sneha.gupta@example.com",
                        "+91-7654321098",
                        "Sales",
                        "Sales Executive",
                        LocalDate.of(2022, 4, 8),
                        45000.00,
                        "M-206",
                        "Pune",
                        "Full-time",
                        true
                ),

                new EmployeeObj(
                        107,
                        "Ramesh",
                        "Iyer",
                        "ramesh.iyer@example.com",
                        "+91-9012345678",
                        "Finance",
                        "Senior Accountant",
                        LocalDate.of(2017, 5, 30),
                        68000.00,
                        "M-205",
                        "Chennai",
                        "Full-time",
                        true
                ),

                new EmployeeObj(
                        108,
                        "Lakshmi",
                        "Nair",
                        "lakshmi.nair@example.com",
                        "+91-9876123456",
                        "Marketing",
                        "Marketing Specialist",
                        LocalDate.of(2020, 8, 22),
                        54000.00,
                        "M-207",
                        "Delhi",
                        "Full-time",
                        true
                ),

                new EmployeeObj(
                        109,
                        "Sunil",
                        "Verma",
                        "sunil.verma@example.com",
                        "+91-9087651234",
                        "IT",
                        "Junior Developer",
                        LocalDate.of(2023, 1, 10),
                        42000.00,
                        "M-202",
                        "Bangalore",
                        "Full-time",
                        true
                ),

                new EmployeeObj(
                        110,
                        "Neha",
                        "Kapoor",
                        "neha.kapoor@example.com",
                        "+91-9012349876",
                        "HR",
                        "Talent Acquisition Lead",
                        LocalDate.of(2019, 4, 5),
                        63000.00,
                        "M-204",
                        "Hyderabad",
                        "Full-time",
                        true
                )
        );
    }
}
