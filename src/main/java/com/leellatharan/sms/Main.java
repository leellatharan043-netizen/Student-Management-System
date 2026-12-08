package com.leellatharan.sms;

import com.leellatharan.sms.util.InputHandler;

import Database.DBConnection;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import Model.Fee;
import Model.Student;
import Repository.FeeRepository;
import Repository.FeeRepositoryImpl;
import Repository.FeeRepositoryMySQL;
import Repository.StudentRepository;
import Repository.StudentRepositoryImpl;
import Repository.StudentRepositoryMySQL;
import Service.StudentService;
import enums.StudentStatus;
import enums.UserRole;



public class Main {

    // ==============================
    // Display Methods
    // ==============================

    public static void display(Student student)
    {
        System.out.println();
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║           STUDENT DETAILS            ║");
        System.out.println("╠══════════════════════════════════════╣");
        System.out.printf ("║ %-18s : %-15s ║%n", "Student ID", student.getStudentId());
        System.out.printf ("║ %-18s : %-15s ║%n", "Name", student.getName());
        System.out.printf ("║ %-18s : %-15s ║%n", "Age", student.getAge());
        System.out.printf ("║ %-18s : %-15s ║%n", "Email", student.getEmail());
        System.out.printf ("║ %-18s : %-15s ║%n", "Status", student.getStatus());
        System.out.println("╚══════════════════════════════════════╝");
    }

    public static void showHeader()
    {
        System.out.println();
        System.out.println("╔════════════════════════════════════════════╗");
        System.out.println("║                                            ║");
        System.out.println("║        STUDENT MANAGEMENT SYSTEM           ║");
        System.out.println("║                                            ║");
        System.out.println("╚════════════════════════════════════════════╝");
    }

    public static void showMenu()
    {
        System.out.println();
        System.out.println("┌────────────── MAIN MENU ──────────────┐");
        System.out.println("│                                       │");
        System.out.println("│  1.  Add Fee                          │");
        System.out.println("│  2.  Enroll Student                   │");
        System.out.println("│  3.  Display All Students             │");
        System.out.println("│  4.  Find Student                     │");
        System.out.println("│  5.  Update Student                   │");
        System.out.println("│  6.  Deactivate Student               │");
        System.out.println("│  7.  Exit                             │");
        System.out.println("│                                       │");
        System.out.println("└───────────────────────────────────────┘");
    }

    public static void success(String message)
    {
        System.out.println();
        System.out.println("[SUCCESS] " + message);
    }

    public static void error(String message)
    {
        System.out.println();
        System.out.println("[ERROR] " + message);
    }

    public static void separator()
    {
        System.out.println("----------------------------------------------");
    }


    // ==============================
    // Main
    // ==============================

    public static void main(String[] args)
    {
    
    	try(Connection connection=DBConnection.getConnection())
    	{
        
        

       
       StudentRepository studentRepository=new StudentRepositoryMySQL(connection);
	

        FeeRepository feeRepository =
                new FeeRepositoryMySQL(connection);

        StudentService studentService =
                new StudentService(studentRepository, feeRepository);


        Scanner sc = new Scanner(System.in);
        InputHandler inputHandler = new InputHandler(sc);


        showHeader();

        outer:
        while(true)
        {
            showMenu();

            System.out.print("\nEnter your choice: ");
            int choice = inputHandler.readInt();

            switch(choice)
            {

            // =================================
            // 1. ADD FEE
            // =================================

            case 1:

                System.out.println();
                System.out.println("========== ADD FEE ==========");

                System.out.print("Enter Student ID     : ");
                int studentId = inputHandler.readInt();

                System.out.print("Enter Total Fee      : ");
                BigDecimal totalAmount =
                        new BigDecimal(inputHandler.readString());

                System.out.print("Enter Paid Amount    : ");
                BigDecimal paidAmount =
                        new BigDecimal(inputHandler.readString());

                try
                {
                    Fee fee =
                            new Fee(studentId, totalAmount, paidAmount);

                    studentService.addFee(fee);

                    success("Fee added successfully.");
                }
                catch(InvalidFeeException | DuplicateFeeException e)
                {
                    error(e.getMessage());
                }

                break;


            // =================================
            // 2. ADD STUDENT
            // =================================

            case 2:

                System.out.println();
                System.out.println("======== ENROLL STUDENT ========");

                System.out.print("Enter Student ID     : ");
                int id = inputHandler.readInt();

                System.out.print("Enter Name           : ");
                String name = inputHandler.readString();

                System.out.print("Enter Age            : ");
                int age = inputHandler.readInt();

                System.out.print("Enter Email          : ");
                String email = inputHandler.readString();

                try
                {
                    Student student =
                            new Student(id, name, age, email);

                    studentService.addStudent(student);

                    success("Student enrolled successfully.");
                }
                catch(InvalidStudentException |
                      StudentNotEnrolledException |DuplicateStudentException e )
                {
                    error(e.getMessage());
                }

                break;


            // =================================
            // 3. DISPLAY ALL STUDENTS
            // =================================

            case 3:

                System.out.println();
                System.out.println("======= ALL STUDENTS =======");

                List<Student> students = studentService.getAllStudents();

                if(students.isEmpty())
                {
                    System.out.println();
                    System.out.println("No students found.");
                }
                else
                {
                    for(Student student : students)
                    {
                        display(student);
                    }
                }

                break;


            // =================================
            // 4. FIND STUDENT
            // =================================

            case 4:

                System.out.println();
                System.out.println("========== FIND STUDENT ==========");

                System.out.print("Enter operator (FACULTY/STUDENT): ");

                UserRole operator =
                        UserRole.valueOf(
                                inputHandler.readString()
                                .trim()
                                .toUpperCase()
                        );

                System.out.print("Enter Student ID: ");
                int searchId = inputHandler.readInt();

                try
                {
                    Student student =
                            studentService.findStudent(operator, searchId);

                    display(student);
                }
                catch(UnauthorizedAccessException |
                      StudentNotFoundException e)
                {
                    error(e.getMessage());
                }
                catch(IllegalArgumentException e)
                {
                    error("Enter a valid operator.");
                }

                break;


            // =================================
            // 5. UPDATE STUDENT
            // =================================

            case 5:

                System.out.println();
                System.out.println("======== UPDATE STUDENT ========");

                System.out.print("Enter Student ID     : ");
                int existingId = inputHandler.readInt();

                System.out.print("Enter New Name       : ");
                String newName = inputHandler.readString();

                System.out.print("Enter New Age        : ");
                int newAge = inputHandler.readInt();

                System.out.print("Enter New Email      : ");
                String newEmail = inputHandler.readString();

                try
                {
                    studentService.updateStudent(
                            existingId,
                            newName,
                            newAge,
                            newEmail
                    );

                    success("Student details updated successfully.");
                }
                catch(StudentNotFoundException e)
                {
                    error(e.getMessage());
                }
                catch(InvalidStudentException|StudentUpdateNotAllowedException e)
                {
                    error(e.getMessage());
                }

                break;


            // =================================
            // 6. DEACTIVATE STUDENT
            // =================================

            case 6:

                System.out.println();
                System.out.println("====== DEACTIVATE STUDENT ======");

                System.out.print("Enter Student ID: ");
                int inactiveId = inputHandler.readInt();

                try
                {
                    studentService.deactivateStudent(inactiveId);

                    success("Student deactivated successfully.");
                }
                catch(StudentNotFoundException|StudentAlreadyInactiveException e)
                {
                    error(e.getMessage());
                }

                break;


            // =================================
            // 7. EXIT
            // =================================

            case 7:

                System.out.println();
                separator();
                System.out.println("Thank you for using");
                System.out.println("Student Management System!");
                separator();

                break outer;


            default:

                error("Invalid choice. Please select 1-7.");

            }
        }

        sc.close();
        
   
    }
    
    catch (SQLException e) {
        e.printStackTrace();
    }
}
}