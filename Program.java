import java.util.ArrayList;
import java.util.List;

/**
 * Class representing an academic program in the system
 */
public class Program extends AbstractAcademicEntity {
    private String departmentName;
    private String degreeLevel;
    private int totalCredits;
    private List<Course> courses;
    
    /**
     * Constructor for Program
     * @param code The program's code
     * @param name The program's name
     * @param description The program's description
     * @param departmentName The department the program belongs to
     * @param degreeLevel The degree level of the program (e.g., Bachelor, Master)
     * @param totalCredits The total credits required for the program
     */
    public Program(String code, String name, String description, String departmentName, String degreeLevel, int totalCredits) {
        super(code, name, description);
        this.departmentName = departmentName;
        this.degreeLevel = degreeLevel;
        this.totalCredits = totalCredits;
        this.courses = new ArrayList<>();
    }
    
    /**
     * Get the name of the department this program belongs to
     * @return The department name
     */
    public String getDepartmentName() {
        return departmentName;
    }
    
    /**
     * Get the degree level of the program
     * @return The degree level
     */
    public String getDegreeLevel() {
        return degreeLevel;
    }
    
    /**
     * Get the total credits required for the program
     * @return The total credits
     */
    public int getTotalCredits() {
        return totalCredits;
    }
    
    /**
     * Add a course to the program
     * @param course The course to add
     */
    public void addCourse(Course course) {
        if (!courses.contains(course)) {
            courses.add(course);
        }
    }
    
    /**
     * Get the list of courses in the program
     * @return The list of courses
     */
    public List<Course> getCourses() {
        return courses;
    }
}
