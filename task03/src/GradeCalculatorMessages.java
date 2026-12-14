class GradeCalculatorMessages {
    static final String NOT_EXACTLY_FIVE_COMMA_SEPARATED_SUBJECTS =
            "Error: The input does not contain exactly five comma-separated subjects.";
    static final String INDEX_OUT_OF_RANGE =
            "Error: The typed index \"%d\" is out of range.";
    static final String DUPLICATE_SUBJECTS =
            "Error: Some of the selected Subjects are duplicated.";
    static final String NUMBER_OUT_OF_RANGE =
            "Error: The number is out of range.";
    static final String NOT_AN_INTEGER =
            "Error: The input is not an integer.";
    static final String ONE_TRY =
            "You have only %d try left to correct your input.";
    static final String MORE_TRIES =
            "You have %d tries left to correct your input.";
    static final String TERMINATED =
            "GradeCalculator has been terminated.";

    static final String[] SUBJECTS = {
            /* [0 - 5] */ "German", "English", "French", "Spanish", "Latin", "Ancient Greek",
            /* [6 - 11] */ "Russian", "Italian", "Chinese", "Art", "Music", "Mathematics",
            /* [12 - 17] */ "Computer Science", "Biology", "Chemistry", "Physics", "Technology", "Home Economics",
            /* [18 - 23] */ "History", "Geography", "Politics", "Economics", "Law", "Psychology",
            /* [24 - 29] */ "Philosophy", "Religious Education", "Ethics", "Physical Education", "Business Administration", "Accounting"
    };
}
