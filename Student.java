import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Class representing a student in the system
 */
public class Student extends Person {
    private List<Course> enrolledCourses;
    private Map<Course, String> completedCourses; // Course to letter grade mapping
    private Map<Course, Double> courseGradeValues; // Course to numerical grade mapping
    
    /**
     * Constructor for Student
     * @param id The student's ID
     * @param name The student's name
     * @param email The student's email
     * @param department The student's department
     */
    public Student(String id, String name, String email, String department) {
        super(id, name, email, department);
        this.enrolledCourses = new ArrayList<>();
        this.completedCourses = new HashMap<>();
        this.courseGradeValues = new HashMap<>();
    }
    
    /**
     * Enroll the student in a course
     * @param course The course to enroll in
     */
    public void enrollCourse(Course course) {
        if (!enrolledCourses.contains(course) && !completedCourses.containsKey(course)) {
            enrolledCourses.add(course);
        }
    }
    
    /**
     * Mark a course as completed with a grade
     * @param course The course that was completed
     * @param letterGrade The letter grade received
     * @param gradeValue The numerical grade value
     */
    public void completeCoursewithGrade(Course course, String letterGrade, double gradeValue) {
        enrolledCourses.remove(course);
        completedCourses.put(course, letterGrade);
        courseGradeValues.put(course, gradeValue);
    }
    
    /**
     * Get the list of courses the student is enrolled in
     * @return The list of enrolled courses
     */
    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }
    
    /**
     * Get the map of completed courses and their letter grades
     * @return The map of completed courses to letter grades
     */
    public Map<Course, String> getCompletedCourses() {
        return completedCourses;
    }
    
    /**
     * Calculate the student's GPA
     * @return The GPA as a double
     */
    public double calculateGPA() {
        double totalCredits = 0;
        double totalGradePoints = 0;
        
        for (Course course : courseGradeValues.keySet()) {
            double gradeValue = courseGradeValues.get(course);
            double credits = course.getCredits();
            
            totalCredits += credits;
            totalGradePoints += (gradeValue * credits);
        }
        
        if (totalCredits == 0) {
            return 0.0;
        }
        
        return totalGradePoints / totalCredits;
    }
}
