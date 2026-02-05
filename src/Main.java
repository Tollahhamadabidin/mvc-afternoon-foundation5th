import controller.StudentController;
import model.Student;
import view.StudentView;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Student student = new Student();
        StudentView studentView = new StudentView();
        StudentController studentController = new StudentController(student, studentView);


        studentController.create(new Scanner(System.in));
        studentController.showData();
    }
}
