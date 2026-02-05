import controller.StudentController;
import dao.StudentDao;
import dao.StudentDaoImpl;
import model.Student;
import view.StudentView;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

//        Student student = new Student();
        StudentDao dao = new StudentDaoImpl();
        StudentView studentView = new StudentView();
        StudentController studentController = new StudentController(dao, studentView);


        studentController.create(new Scanner(System.in));
        studentController.showData();
    }
}
