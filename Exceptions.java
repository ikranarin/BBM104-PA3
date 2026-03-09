/**
 * Exception thrown when an invalid letter grade is encountered
 */
class InvalidLetterGradeException extends Exception {
    /**
     * Constructor for InvalidLetterGradeException
     * @param message The error message
     */
    public InvalidLetterGradeException(String message) {
        super(message);
    }
}

/**
 * Exception thrown when an invalid person type is encountered
 */
class InvalidPersonTypeException extends Exception {
    /**
     * Constructor for InvalidPersonTypeException
     * @param message The error message
     */
    public InvalidPersonTypeException(String message) {
        super(message);
    }
}

/**
 * Exception thrown when a non-existent academic member is referenced
 */
class NonExistentAcademicMemberException extends Exception {
    /**
     * Constructor for NonExistentAcademicMemberException
     * @param message The error message
     */
    public NonExistentAcademicMemberException(String message) {
        super(message);
    }
}

/**
 * Exception thrown when a non-existent course is referenced
 */
class NonExistentCourseException extends Exception {
    /**
     * Constructor for NonExistentCourseException
     * @param message The error message
     */
    public NonExistentCourseException(String message) {
        super(message);
    }
}

/**
 * Exception thrown when a non-existent department is referenced
 */
class NonExistentDepartmentException extends Exception {
    /**
     * Constructor for NonExistentDepartmentException
     * @param message The error message
     */
    public NonExistentDepartmentException(String message) {
        super(message);
    }
}

/**
 * Exception thrown when a non-existent program is referenced
 */
class NonExistentProgramException extends Exception {
    /**
     * Constructor for NonExistentProgramException
     * @param message The error message
     */
    public NonExistentProgramException(String message) {
        super(message);
    }
}

/**
 * Exception thrown when a non-existent student is referenced
 */
class NonExistentStudentException extends Exception {
    /**
     * Constructor for NonExistentStudentException
     * @param message The error message
     */
    public NonExistentStudentException(String message) {
        super(message);
    }
}