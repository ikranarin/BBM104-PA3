/**
 * Abstract class representing a person in the system
 */
public abstract class Person {
    private String id;
    private String name;
    private String email;
    private String department;
    
    /**
     * Constructor for Person
     * @param id The person's ID
     * @param name The person's name
     * @param email The person's email
     * @param department The person's department
     */
    public Person(String id, String name, String email, String department) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.department = department;
    }
    
    /**
     * Get the person's ID
     * @return The ID
     */
    public String getId() {
        return id;
    }
    
    /**
     * Get the person's name
     * @return The name
     */
    public String getName() {
        return name;
    }
    
    /**
     * Get the person's email
     * @return The email
     */
    public String getEmail() {
        return email;
    }
    
    /**
     * Get the person's department
     * @return The department
     */
    public String getDepartment() {
        return department;
    }
}
