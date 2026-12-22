package oopcontracts;

import java.util.Comparator;

public class ExamPointsComparator implements Comparator<Exam> {
    @Override
    public int compare(Exam a, Exam b) {
        int byPoints = Integer.compare(b.points, a.points);
        if (byPoints != 0) {
            return byPoints;
        }
        return a.module.compareTo(b.module);
    }

}
