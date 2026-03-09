import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.InputStreamReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.nio.charset.StandardCharsets;

/**
 * Main class to run the Student Management System
 */
public class Main {

    /**
     * Main method to execute the program
     * @param args Command line arguments: persons.txt, departments.txt, programs.txt, courses.txt, assignments.txt, grades.txt, output.txt
     */
    public static void main(String[] args) {
        if (args.length != 7) {
            System.out.println("Usage: java Main persons.txt departments.txt programs.txt courses.txt assignments.txt grades.txt output.txt");
            return;
        }

        String personsFile = args[0];
        String departmentsFile = args[1];
        String programsFile = args[2];
        String coursesFile = args[3];
        String assignmentsFile = args[4];
        String gradesFile = args[5];
        String outputFile = args[6];

        StudentManagementSystem sms = new StudentManagementSystem();
        
        try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(
                new FileOutputStream(outputFile), StandardCharsets.UTF_8))) {
            // Reading and processing input files
            readPersons(personsFile, sms, writer);
            readDepartments(departmentsFile, sms, writer);
            readPrograms(programsFile, sms, writer);
            readCourses(coursesFile, sms, writer);
            readAssignments(assignmentsFile, sms, writer);
            readGrades(gradesFile, sms, writer);
            
            // Generate reports
            generateReports(sms, writer);
            
        } catch (IOException e) {
            System.err.println("Error processing files: " + e.getMessage());
        }
    }

    /**
     * Read persons information from file
     * @param fileName Input file name
     * @param sms StudentManagementSystem instance
     * @param writer BufferedWriter for output
     * @throws IOException If an I/O error occurs
     */
    private static void readPersons(String fileName, StudentManagementSystem sms, BufferedWriter writer) throws IOException {
        writer.write("Reading Person Information \n");
        
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(
                new FileInputStream(fileName), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                try {
                    if (parts.length >= 5) {
                        String type = parts[0];
                        String id = parts[1];
                        String name = parts[2];
                        String email = parts[3];
                        String department = parts[4];
                        
                        if (type.equals("S")) {
                            sms.addStudent(new Student(id, name, email, department));
                        } else if (type.equals("F")) {
                            sms.addFacultyMember(new FacultyMember(id, name, email, department));
                        } else {
                            throw new InvalidPersonTypeException("Invalid Person Type");
                        }
                    }
                } catch (InvalidPersonTypeException e) {
                    writer.write(e.getMessage() + "\n");
                }
            }
        }
    }

    /**
     * Read departments information from file
     * @param fileName Input file name
     * @param sms StudentManagementSystem instance
     * @param writer BufferedWriter for output
     * @throws IOException If an I/O error occurs
     */
    private static void readDepartments(String fileName, StudentManagementSystem sms, BufferedWriter writer) throws IOException {
        writer.write("Reading Departments \n");
        
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(
                new FileInputStream(fileName), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 4) {
                    String code = parts[0];
                    String name = parts[1];
                    String description = parts[2];
                    String headId = parts[3];
                    
                    Department department = new Department(code, name, description);
                    
                    try {
                        FacultyMember head = sms.getFacultyMember(headId);
                        department.setHead(head);
                        sms.addDepartment(department);
                    } catch (NonExistentAcademicMemberException e) {
                        writer.write(e.getMessage() + "\n");
                        sms.addDepartment(department); // Add department without head
                    }
                }
            }
        }
    }

    /**
     * Read programs information from file
     * @param fileName Input file name
     * @param sms StudentManagementSystem instance
     * @param writer BufferedWriter for output
     * @throws IOException If an I/O error occurs
     */
    private static void readPrograms(String fileName, StudentManagementSystem sms, BufferedWriter writer) throws IOException {
        writer.write("Reading Programs \n");
        
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(
                new FileInputStream(fileName), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 6) {
                    String code = parts[0];
                    String name = parts[1];
                    String description = parts[2];
                    String departmentName = parts[3];
                    String degreeLevel = parts[4];
                    int totalCredits = Integer.parseInt(parts[5]);
                    
                    Program program = new Program(code, name, description, departmentName, degreeLevel, totalCredits);
                    sms.addProgram(program);
                }
            }
        }
    }

    /**
     * Read courses information from file
     * @param fileName Input file name
     * @param sms StudentManagementSystem instance
     * @param writer BufferedWriter for output
     * @throws IOException If an I/O error occurs
     */
    private static void readCourses(String fileName, StudentManagementSystem sms, BufferedWriter writer) throws IOException {
        writer.write("Reading Courses \n");
        
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(
                new FileInputStream(fileName), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 6) {
                    String code = parts[0];
                    String name = parts[1];
                    String department = parts[2];
                    int credits = Integer.parseInt(parts[3]);
                    String semester = parts[4];
                    String programCode = parts[5];
                    
                    Course course = new Course(code, name, department, credits, semester);
                    
                    try {
                        Program program = sms.getProgram(programCode);
                        program.addCourse(course);
                        sms.addCourse(course);
                    } catch (NonExistentProgramException e) {
                        writer.write(e.getMessage() + "\n");
                        sms.addCourse(course); // Add course without program association
                    }
                }
            }
        }
    }

    /**
     * Read assignments information from file
     * @param fileName Input file name
     * @param sms StudentManagementSystem instance
     * @param writer BufferedWriter for output
     * @throws IOException If an I/O error occurs
     */
    private static void readAssignments(String fileName, StudentManagementSystem sms, BufferedWriter writer) throws IOException {
        writer.write("Reading Course Assignments \n");
        
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(
                new FileInputStream(fileName), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 3) {
                    String personType = parts[0];
                    String personId = parts[1];
                    String courseCode = parts[2];
                    
                    try {
                        Course course = sms.getCourse(courseCode);
                        
                        if (personType.equals("F")) {
                            try {
                                FacultyMember facultyMember = sms.getFacultyMember(personId);
                                course.setInstructor(facultyMember);
                                facultyMember.addCourseToTeach(course);
                            } catch (NonExistentAcademicMemberException e) {
                                writer.write(e.getMessage() + "\n");
                            }
                        } else if (personType.equals("S")) {
                            try {
                                Student student = sms.getStudent(personId);
                                course.enrollStudent(student);
                                student.enrollCourse(course);
                            } catch (NonExistentStudentException e) {
                                writer.write(e.getMessage() + "\n");
                            }
                        }
                    } catch (NonExistentCourseException e) {
                        writer.write(e.getMessage() + "\n");
                    }
                }
            }
        }
    }

    /**
     * Read grades information from file
     * @param fileName Input file name
     * @param sms StudentManagementSystem instance
     * @param writer BufferedWriter for output
     * @throws IOException If an I/O error occurs
     */
    private static void readGrades(String fileName, StudentManagementSystem sms, BufferedWriter writer) throws IOException {
        writer.write("Reading Grades \n");
        
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(
                new FileInputStream(fileName), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 3) {
                    String letterGrade = parts[0];
                    String studentId = parts[1];
                    String courseCode = parts[2];
                    
                    try {
                        Course course = sms.getCourse(courseCode);
                        
                        try {
                            Student student = sms.getStudent(studentId);
                            
                            try {
                                double gradeValue = getGradeValue(letterGrade);
                                student.completeCoursewithGrade(course, letterGrade, gradeValue);
                                course.recordGrade(student, letterGrade, gradeValue);
                            } catch (InvalidLetterGradeException e) {
                                writer.write(e.getMessage() + "\n");
                            }
                        } catch (NonExistentStudentException e) {
                            writer.write(e.getMessage() + "\n");
                        }
                    } catch (NonExistentCourseException e) {
                        writer.write(e.getMessage() + "\n");
                    }
                }
            }
        }
    }

    /**
     * Generate academic reports
     * @param sms StudentManagementSystem instance
     * @param writer BufferedWriter for output
     * @throws IOException If an I/O error occurs
     */
    private static void generateReports(StudentManagementSystem sms, BufferedWriter writer) throws IOException {
        // Generate faculty reports
        writer.write("----------------------------------------\n");
        writer.write("            Academic Members\n");
        writer.write("----------------------------------------\n");
        for (FacultyMember facultyMember : sms.getFacultyMembers()) {
            writer.write("Faculty ID: " + facultyMember.getId() + "\n");
            writer.write("Name: " + facultyMember.getName() + "\n");
            writer.write("Email: " + facultyMember.getEmail() + "\n");
            writer.write("Department: " + facultyMember.getDepartment() + "\n");
            writer.write("\n");
        }
        
        writer.write("----------------------------------------\n");
        writer.write("\n");
        
        // Generate student reports
        writer.write("----------------------------------------\n");
        writer.write("                STUDENTS\n");
        writer.write("----------------------------------------\n");
        for (Student student : sms.getStudents()) {
            writer.write("Student ID: " + student.getId() + "\n");
            writer.write("Name: " + student.getName() + "\n");
            writer.write("Email: " + student.getEmail() + "\n");
            writer.write("Major: " + student.getDepartment() + "\n");
            writer.write("Status: Active\n");
            writer.write("\n");
        }
        writer.write("----------------------------------------\n");
        writer.write("\n");
        
        // Generate department reports
        writer.write("---------------------------------------\n");
        writer.write("              DEPARTMENTS\n");
        writer.write("---------------------------------------\n");
        for (Department department : sms.getDepartments()) {
            writer.write("Department Code: " + department.getCode() + "\n");
            writer.write("Name: " + department.getName() + "\n");
            if (department.getHead() != null) {
                writer.write("Head: " + department.getHead().getName() + "\n");
            } else {
                writer.write("Head: \n");
            }
            writer.write("\n");
        }
        writer.write("----------------------------------------\n");
        writer.write("\n");
        
        // Generate program reports
        writer.write("--------------------------------------\n");
        writer.write("                PROGRAMS\n");
        writer.write("---------------------------------------\n");
        
        // Sort programs alphabetically
        List<Program> sortedPrograms = new ArrayList<>(sms.getPrograms());
        sortedPrograms.sort((p1, p2) -> p1.getCode().compareTo(p2.getCode()));
        
        for (Program program : sortedPrograms) {
            writer.write("Program Code: " + program.getCode() + "\n");
            writer.write("Name: " + program.getName() + "\n");
            writer.write("Department: " + program.getDepartmentName() + "\n");
            writer.write("Degree Level: " + program.getDegreeLevel() + "\n");
            writer.write("Required Credits: " + program.getTotalCredits() + "\n");
            writer.write("Courses: {");
            List<Course> courses = program.getCourses();
            for (int i = 0; i < courses.size(); i++) {
                writer.write(courses.get(i).getCode());
                if (i < courses.size() - 1) {
                    writer.write(",");
                }
            }
            writer.write("}\n");
            writer.write("\n");
        }
        writer.write("----------------------------------------\n");
        writer.write("\n");
        
        // Generate course list
        writer.write("---------------------------------------\n");
        writer.write("                COURSES\n");
        writer.write("---------------------------------------\n");
        
        // Sort courses alphabetically
        List<Course> sortedCourses = new ArrayList<>(sms.getCourses());
        sortedCourses.sort((c1, c2) -> c1.getCode().compareTo(c2.getCode()));
        
        for (Course course : sortedCourses) {
            writer.write("Course Code: " + course.getCode() + "\n");
            writer.write("Name: " + course.getName() + "\n");
            writer.write("Department: " + course.getDepartment() + "\n");
            writer.write("Credits: " + course.getCredits() + "\n");
            writer.write("Semester: " + course.getSemester() + "\n");
            writer.write("\n");
        }
        writer.write("----------------------------------------\n");
        writer.write("\n");
        
        // Generate detailed course reports
        writer.write("----------------------------------------\n");
        writer.write("             COURSE REPORTS\n");
        writer.write("----------------------------------------\n");
        for (Course course : sortedCourses) {
            writer.write("Course Code: " + course.getCode() + "\n");
            writer.write("Name: " + course.getName() + "\n");
            writer.write("Department: " + course.getDepartment() + "\n");
            writer.write("Credits: " + course.getCredits() + "\n");
            writer.write("Semester: " + course.getSemester() + "\n");
            writer.write("\n");
            
            if (course.getInstructor() != null) {
                writer.write("Instructor: " + course.getInstructor().getName() + "\n");
            } else {
                writer.write("Instructor: Not assigned\n");
            }
            writer.write("\n");
            
            writer.write("Enrolled Students:\n");
            for (Student student : course.getEnrolledStudents()) {
                writer.write("- " + student.getName() + " (ID: " + student.getId() + ")\n");
            }
            writer.write("\n");
            
            writer.write("Grade Distribution:\n");
            for (String grade : course.getGradeDistribution().keySet()) {
                int count = course.getGradeDistribution().get(grade);
                if (count > 0) {
                    writer.write(grade + ": " + count + "\n");
                }
            }
            writer.write("\n");
            
            writer.write("Average Grade: " + String.format("%.2f", course.calculateAverageGrade()).replace(',', '.') + "\n");
            
            // Only add a separator line if this isn't the last course
            if (!course.equals(sortedCourses.get(sortedCourses.size() - 1))) {
                writer.write("\n----------------------------------------\n\n");
            } else {
                writer.write("\n----------------------------------------\n");
            }
        }
        
        // Generate detailed student reports
        writer.write("\n----------------------------------------\n");
        writer.write("            STUDENT REPORTS\n");
        writer.write("----------------------------------------\n");
        for (Student student : sms.getStudents()) {
            writer.write("Student ID: " + student.getId() + "\n");
            writer.write("Name: " + student.getName() + "\n");
            writer.write("Email: " + student.getEmail() + "\n");
            writer.write("Major: " + student.getDepartment() + "\n");
            writer.write("Status: Active\n");
            writer.write("\n\n");
            
            writer.write("Enrolled Courses:\n");
            for (Course course : student.getEnrolledCourses()) {
                writer.write("- " + course.getName() + " (" + course.getCode() + ")\n");
            }
            writer.write("\n");
            
            writer.write("Completed Courses:\n");
            for (Course course : student.getCompletedCourses().keySet()) {
                String grade = student.getCompletedCourses().get(course);
                writer.write("- " + course.getName() + " (" + course.getCode() + "): " + grade + "\n");
            }
            writer.write("\n");
            
            writer.write("GPA: " + String.format("%.2f", student.calculateGPA()).replace(',', '.') + "\n");
            
            // Only add a separator if this isn't the last student
            if (sms.getStudents().indexOf(student) < sms.getStudents().size() - 1) {
                writer.write("----------------------------------------\n\n");
            } else {
                writer.write("\n----------------------------------------");
            }
        }
    }

    /**
     * Get the numerical value for a letter grade
     * @param letterGrade The letter grade (A1, A2, etc.)
     * @return The corresponding numerical value in the 4-point grading system
     * @throws InvalidLetterGradeException If the letter grade is invalid
     */
    private static double getGradeValue(String letterGrade) throws InvalidLetterGradeException {
        switch (letterGrade) {
            case "A1": return 4.0;
            case "A2": return 3.5;
            case "B1": return 3.0;
            case "B2": return 2.5;
            case "C1": return 2.0;
            case "C2": return 1.5;
            case "D1": return 1.0;
            case "D2": return 0.5;
            case "F3": return 0.0;
            default: throw new InvalidLetterGradeException("The grade " + letterGrade + " is not valid");
        }
    }
}