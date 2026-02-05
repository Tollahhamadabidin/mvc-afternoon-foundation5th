package controller;

import dao.StudentDao;
import database.StudentDb;
import model.Student;
import view.StudentView;

import java.time.LocalDate;
import java.util.Scanner;

public class StudentController {

    private final StudentDao dao;
    private final StudentView studentView;

    public StudentController(StudentDao dao, StudentView studentView){
        this.dao = dao;
        this.studentView = studentView;
    }

    public void create(Scanner scanner){
        System.out.print("Enter ID: ");
        Long id = Long.parseLong(scanner.nextLine());

        System.out.print("Enter your Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter your DateOFBirth(Year-moths-day): ");
        String dateOfBirth = scanner.nextLine();
        String[] parts = dateOfBirth.split("-");
        int year = Integer.parseInt(parts[0]);
        int months = Integer.parseInt(parts[1]);
        int day = Integer.parseInt(parts[2]);
        LocalDate dob = LocalDate.of(year, months, day);

        Student newStudent = new Student(id, name, dob);

        dao.create(newStudent);

    }
    public void showData(){
        studentView.displayStudent(dao.getAll());
    }

}
