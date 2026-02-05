package view;

import model.Student;
import org.nocrala.tools.texttablefmt.BorderStyle;
import org.nocrala.tools.texttablefmt.CellStyle;
import org.nocrala.tools.texttablefmt.Table;

public class StudentView {

    public void displayStudent(Student student){
        Table table = new Table(
                3, BorderStyle.CLASSIC
        );
        table.addCell("Student Details", new CellStyle(CellStyle.HorizontalAlign.center), 3);

//        Student data
//        student ID
        table.addCell("ID");
        table.addCell(student.getId().toString(), 2);

//        Student Name
        table.addCell("Name");
        table.addCell(student.getName(), 2);

//        Student DateOfBirth
        table.addCell("DATE OF BIRTH");
        table.addCell(student.getDateOfBirth().toString(),2);

        System.out.println(table.render());

    }

}
