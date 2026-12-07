/**
 * Task revised in accordance with the German grading system
 */

import java.util.Arrays;

String numberOutOfRange = "Error: The number is out of range.";
String notAnInteger = "Error: The input is not an integer.";
String oneTry = "You have only one try left to correct your input.";
String twoTries = "You have two tries left to correct your input.";
String terminated = "GradeCalculator has been terminated.";

void readGrades(int[] grades) {
    IO.println("Enter your grades: ");
    for (int i = 0; i < grades.length; i++) {
        grades[i] = Integer.parseInt(IO.readln((i + 1) + ". Grade: "));
    }
}


int sum(int[] grades) {
    int total = 0;
    for (int grade : grades) {
        total += grade;
    }
    return total;
}

double average(int[] grades) {
    if (grades == null || grades.length == 0) {
        return 0.0;
    }

    int gradesSum = 0;
    int index = grades.length - 1;

    do {
        gradesSum += grades[index];
        index--;
    } while (index >= 0);

    return (double) gradesSum / grades.length;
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

void main() {
    int tries = 0;
    int[] grades = new int[5];
    while (true) {
        try {
            readGrades(grades);

            for (int grade : grades) {
                if (grade < 1 || grade > 6) {
                    throw new ArrayIndexOutOfBoundsException(numberOutOfRange);
                }
            }
            IO.println("Grades: " + Arrays.toString(grades));
            IO.println("Sum: " + sum(grades));
            IO.println("Average: " + average(grades));
            IO.println("Best: " + bestGrade(grades));
            IO.println("Worst: " + worstGrade(grades));
            break;
        } catch (ArrayIndexOutOfBoundsException | NumberFormatException e) {
            if (e instanceof NumberFormatException) {
                IO.println(notAnInteger);
            }
            else {
                IO.println(numberOutOfRange);
            }
            tries++;
            if (tries == 1) {
                IO.println(twoTries);
            } else if (tries == 2) {
                IO.println(oneTry);
            } else if (tries == 3) {
                System.err.println(terminated);
                break;
            }
        }
    }
}