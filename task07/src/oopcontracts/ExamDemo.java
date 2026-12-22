package oopcontracts;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ExamDemo {
    void main() {
        List<Exam> exams = new ArrayList<>();
        exams.add(new Exam("Philosophy", 78));
        exams.add(new Exam("Math", 92));
        exams.add(new Exam("Accounting", 78));

        Collections.sort(exams);
        IO.println(exams);

        exams.sort(new ExamPointsComparator());
        IO.println(exams);
    }
}
