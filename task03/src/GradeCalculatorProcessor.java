/**
 * * Task revised in accordance with the German grading system
 **/

class GradeCalculatorProcessor {
    int total = 0;
    int index;
    boolean selectedSubjectsError1 = false;
    boolean selectedSubjectsError2 = false;

    void selectSubjects(String[] selectedSubjects) {
        IO.println("Select your subjects: ");
        for (int i = 0; i < GradeCalculatorMessages.SUBJECTS.length; i++) {
            IO.println(i + ". " + GradeCalculatorMessages.SUBJECTS[i]);
        }

        String input = IO.readln("Enter the number of 5 selected subjects (comma-separated): ");
        String[] parts = input.split(",");

        if (parts.length != selectedSubjects.length) {
            selectedSubjectsError1 = true;
            throw new InvalidSubjectSelectionException(GradeCalculatorMessages.NOT_EXACTLY_FIVE_COMMA_SEPARATED_SUBJECTS);
        }

        for (int i = 0; i < selectedSubjects.length; i++) {
            index = Integer.parseInt(parts[i].trim());
            if (index < 0 || index >= GradeCalculatorMessages.SUBJECTS.length) {
                selectedSubjectsError2 = true;
                throw new InvalidSubjectSelectionException(GradeCalculatorMessages.INDEX_OUT_OF_RANGE.formatted(index));
            }
            for (int j = 0; j < i; j++) {
                if (selectedSubjects[j].equals(GradeCalculatorMessages.SUBJECTS[index])) {
                    throw new DuplicateSubjectException(GradeCalculatorMessages.INDEX_OUT_OF_RANGE);
                }
            }
            selectedSubjects[i] = GradeCalculatorMessages.SUBJECTS[index];
        }

    }

    void readGrades(int[] grades) {
        IO.println("Enter your grades: ");
        for (int i = 0; i < grades.length; i++) {
            grades[i] = Integer.parseInt(IO.readln((i + 1) + ". Grade: "));
        }
    }


    int sum(int[] grades) {
        for (int grade : grades) {
            total += grade;
        }
        return total;
    }

    double average(int[] grades) {
        if (grades == null || grades.length == 0) {
            return 0.0;
        }

        return (double) total / grades.length;
    }

    int bestGrade(int[] arr) {
        int bestGrade = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < bestGrade) {
                bestGrade = arr[i];
            }
        }
        return bestGrade;
    }

    int worstGrade(int[] arr) {
        int worstGrade = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > worstGrade) {
                worstGrade = arr[i];
            }
        }
        return worstGrade;
    }
}