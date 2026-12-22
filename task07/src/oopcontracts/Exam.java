package oopcontracts;

public class Exam implements Comparable<Exam> {
    public String module;
    public int points;

    public Exam (String module, int points) {
        this.module = module;
        this.points = points;
    }

    @Override
    public int compareTo(Exam other) {
        return Integer.compare(this.points, other.points);
    }

    @Override
    public String toString() {
        return module + ": " + points;
    }
}
