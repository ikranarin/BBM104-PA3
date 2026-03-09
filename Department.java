/**
 * Class representing a department in the system
 */
public class Department extends AbstractAcademicEntity {
    private FacultyMember head;
    
    /**
     * Constructor for Department
     * @param code The department's code
     * @param name The department's name
     * @param description The department's description
     */
    public Department(String code, String name, String description) {
        super(code, name, description);
        this.head = null;
    }
    
    /**
     * Set the head of the department
     * @param head The faculty member to set as head
     */
    public void setHead(FacultyMember head) {
        if (this.head != null) {
            this.head.setDepartmentHead(false);
        }
        
        this.head = head;
        
        if (head != null) {
            head.setDepartmentHead(true);
        }
    }
    
    /**
     * Get the head of the department
     * @return The department head
     */
    public FacultyMember getHead() {
        return head;
    }
}
