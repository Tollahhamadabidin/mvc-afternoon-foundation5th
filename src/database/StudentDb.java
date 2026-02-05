package database;

import model.Student;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class StudentDb {

    public static List<Student> students = new ArrayList<>(){{
       add(new Student(1L, "Jackbernal", LocalDate.of(200, 2, 12)));
        add(new Student(2L, "dffhb", LocalDate.of(2788, 2, 22)));
        add(new Student(3L, "Jgfgg", LocalDate.of(2977, 3, 2)));
        add(new Student(4L, "Jackbbgl", LocalDate.of(2007, 9, 19)));
    }};
}
