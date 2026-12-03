package JavaCollection_fk;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    static void main(String[] args) {

        List<Student> students = new ArrayList<>();

        students.add(new Student(19,"Love",60));
                students.add(new Student(23,"paul",73));
         students.add(new Student(24,"raul",80));
        students.add(new Student(22,"raghu",85));

        System.out.println(students);
        Collections.sort(students);
        System.out.println(students);



    }
}
