void main() {
    GradeCalculatorProcessor calc = new GradeCalculatorProcessor();
    int tries = 6;

    String[] selectedSubjects = new String[5];
    int[] grades = new int[5];

    while (true) {
        try {
            calc.selectedSubjectsError1 = false;
            calc.selectedSubjectsError2 = false;

            calc.selectSubjects(selectedSubjects);
            calc.readGrades(grades);

            for (int grade : grades) {
                if (grade < 1 || grade > 6) {
                    throw new InvalidGradeException(GradeCalculatorMessages.NUMBER_OUT_OF_RANGE);
                }
            }

            StringJoiner subjectGradePairs = new StringJoiner(", ", "[", "]");
            for (int i = 0; i < selectedSubjects.length; i++) {
                subjectGradePairs.add(selectedSubjects[i] + ": " + grades[i]);
            }
            IO.println("Subjects & Grades: " + subjectGradePairs);
            IO.println("Sum: " + calc.sum(grades));
            IO.println("Average: " + calc.average(grades));
            IO.println("Best: " + calc.bestGrade(grades));
            IO.println("Worst: " + calc.worstGrade(grades));
            break;
        } catch (InvalidSubjectSelectionException | DuplicateSubjectException | InvalidGradeException |
                 NumberFormatException ex) {
            if (ex instanceof InvalidSubjectSelectionException) {
                if (calc.selectedSubjectsError1) {
                    IO.println(GradeCalculatorMessages.NOT_EXACTLY_FIVE_COMMA_SEPARATED_SUBJECTS);
                } else if (calc.selectedSubjectsError2) {
                    IO.println(GradeCalculatorMessages.INDEX_OUT_OF_RANGE.formatted(calc.index));
                }

            } else if (ex instanceof DuplicateSubjectException) {
                IO.println(GradeCalculatorMessages.DUPLICATE_SUBJECTS);
            } else if (ex instanceof InvalidGradeException) {
                IO.println(GradeCalculatorMessages.NUMBER_OUT_OF_RANGE);
            } else if (ex instanceof NumberFormatException) {
                IO.println(GradeCalculatorMessages.NOT_AN_INTEGER);
            }

            tries--;
            if (tries >= 2) {
                IO.println(GradeCalculatorMessages.MORE_TRIES.formatted(tries));
            } else if (tries == 1) {
                IO.println(GradeCalculatorMessages.ONE_TRY.formatted(tries));
            } else if (tries == 0) {
                System.err.println(GradeCalculatorMessages.TERMINATED);
                break;
            }
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
