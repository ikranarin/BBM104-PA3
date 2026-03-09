import java.util.ArrayList;
import java.util.List;

/**
 * Class representing a faculty member in the system
 */
public class FacultyMember extends Person {
    private List<Course> coursesToTeach;
    private boolean isDepartmentHead;
    
    /**
     * Constructor for FacultyMember
     * @param id The faculty member's ID
     * @param name The faculty member's name
     * @param email The faculty member's email
     * @param department The faculty member's department
     */
    public FacultyMember(String id, String name, String email, String department) {
        super(id, name, email, department);
        this.coursesToTeach = new ArrayList<>();
        this.isDepartmentHead = false;
    }
    
    /**
     * Add a course for the faculty member to teach
     * @param course The course to teach
     */
    public void addCourseToTeach(Course course) {
        if (!coursesToTeach.contains(course)) {
            coursesToTeach.add(course);
        }
    }
    
    /**
     * Set the faculty member as the head of a department
     * @param isDepartmentHead Whether the faculty member is a department head
     */
    public void setDepartmentHead(boolean isDepartmentHead) {
        this.isDepartmentHead = isDepartmentHead;
    }
    
    /**
     * Check if the faculty member is a department head
     * @return True if the faculty member is a department head, false otherwise
     */
    public boolean isDepartmentHead() {
        return isDepartmentHead;
    }
    
    /**
     * Get the list of courses the faculty member teaches
     * @return The list of courses to teach
     */
    public List<Course> getCoursesToTeach() {
        return coursesToTeach;
    }
}
