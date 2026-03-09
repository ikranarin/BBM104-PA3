import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Class representing a course in the system
 */
public class Course extends AbstractAcademicEntity implements Gradable {
    private String department;
    private int credits;
    private String semester;
    private FacultyMember instructor;
    private List<Student> enrolledStudents;
    private Map<Student, String> studentGrades; // Student to letter grade mapping
    private Map<Student, Double> studentGradeValues; // Student to numerical grade mapping
    private Map<String, Integer> gradeDistribution; // Letter grade to count mapping
    
    /**
     * Constructor for Course
     * @param code The course's code
     * @param name The course's name
     * @param department The department offering the course
     * @param credits The credits for the course
     * @param semester The semester the course is offered
     */
    public Course(String code, String name, String department, int credits, String semester) {
        super(code, name, department);
        this.department = department;
        this.credits = credits;
        this.semester = semester;
        this.instructor = null;
        this.enrolledStudents = new ArrayList<>();
        this.studentGrades = new HashMap<>();
        this.studentGradeValues = new HashMap<>();
        this.gradeDistribution = new HashMap<>();
        
        // Initialize grade distribution map with all possible grades
        gradeDistribution.put("A1", 0);
        gradeDistribution.put("A2", 0);
        gradeDistribution.put("B1", 0);
        gradeDistribution.put("B2", 0);
        gradeDistribution.put("C1", 0);
        gradeDistribution.put("C2", 0);
        gradeDistribution.put("D1", 0);
        gradeDistribution.put("D2", 0);
        gradeDistribution.put("F3", 0);
    }
    
    /**
     * Get the department offering the course
     * @return The department
     */
    public String getDepartment() {
        return department;
    }
    
    /**
     * Get the credits for the course
     * @return The credits
     */
    public int getCredits() {
        return credits;
    }
    
    /**
     * Get the semester the course is offered
     * @return The semester
     */
    public String getSemester() {
        return semester;
    }
    
    /**
     * Set the instructor for the course
     * @param instructor The faculty member to set as instructor
     */
    public void setInstructor(FacultyMember instructor) {
        this.instructor = instructor;
    }
    
    /**
     * Get the instructor for the course
     * @return The instructor
     */
    public FacultyMember getInstructor() {
        return instructor;
    }
    
    /**
     * Enroll a student in the course
     * @param student The student to enroll
     */
    public void enrollStudent(Student student) {
        if (!enrolledStudents.contains(student)) {
            enrolledStudents.add(student);
        }
    }
    
    /**
     * Record a grade for a student
     * @param student The student to grade
     * @param letterGrade The letter grade
     * @param gradeValue The numerical grade value
     */
    public void recordGrade(Student student, String letterGrade, double gradeValue) {
        studentGrades.put(student, letterGrade);
        studentGradeValues.put(student, gradeValue);
        
        // Update grade distribution
        gradeDistribution.put(letterGrade, gradeDistribution.getOrDefault(letterGrade, 0) + 1);
    }
    
    /**
     * Get the list of enrolled students
     * @return The list of enrolled students
     */
    public List<Student> getEnrolledStudents() {
        return enrolledStudents;
    }
    
    /**
     * Get the grade distribution for the course
     * @return The grade distribution map
     */
    public Map<String, Integer> getGradeDistribution() {
        return gradeDistribution;
    }
    
    /**
     * Calculate the average grade for the course
     * @return The average grade as a double
     */
    @Override
    public double calculateAverageGrade() {
        if (studentGradeValues.isEmpty()) {
            return 0.0;
        }
        
        double total = 0.0;
        for (Double grade : studentGradeValues.values()) {
            total += grade;
        }
        
        return total / studentGradeValues.size();
    }
}
