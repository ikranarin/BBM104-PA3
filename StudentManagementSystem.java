import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Class managing the entire student management system
 */
public class StudentManagementSystem {
    private List<Student> students;
    private List<FacultyMember> facultyMembers;
    private List<Department> departments;
    private List<Program> programs;
    private List<Course> courses;
    private Map<String, Student> studentMap;
    private Map<String, FacultyMember> facultyMap;
    private Map<String, Department> departmentMap;
    private Map<String, Program> programMap;
    private Map<String, Course> courseMap;
    
    /**
     * Constructor for StudentManagementSystem
     */
    public StudentManagementSystem() {
        this.students = new ArrayList<>();
        this.facultyMembers = new ArrayList<>();
        this.departments = new ArrayList<>();
        this.programs = new ArrayList<>();
        this.courses = new ArrayList<>();
        this.studentMap = new HashMap<>();
        this.facultyMap = new HashMap<>();
        this.departmentMap = new HashMap<>();
        this.programMap = new HashMap<>();
        this.courseMap = new HashMap<>();
    }
    
    /**
     * Add a student to the system
     * @param student The student to add
     */
    public void addStudent(Student student) {
        students.add(student);
        studentMap.put(student.getId(), student);
    }
    
    /**
     * Add a faculty member to the system
     * @param facultyMember The faculty member to add
     */
    public void addFacultyMember(FacultyMember facultyMember) {
        facultyMembers.add(facultyMember);
        facultyMap.put(facultyMember.getId(), facultyMember);
    }
    
    /**
     * Add a department to the system
     * @param department The department to add
     */
    public void addDepartment(Department department) {
        departments.add(department);
        departmentMap.put(department.getCode(), department);
    }
    
    /**
     * Add a program to the system
     * @param program The program to add
     */
    public void addProgram(Program program) {
        programs.add(program);
        programMap.put(program.getCode(), program);
    }
    
    /**
     * Add a course to the system
     * @param course The course to add
     */
    public void addCourse(Course course) {
        courses.add(course);
        courseMap.put(course.getCode(), course);
    }
    
    /**
     * Get a student by ID
     * @param id The student ID
     * @return The student
     * @throws NonExistentStudentException If the student does not exist
     */
    public Student getStudent(String id) throws NonExistentStudentException {
        Student student = studentMap.get(id);
        if (student == null) {
            throw new NonExistentStudentException("Student Not Found with ID " + id);
        }
        return student;
    }
    
    /**
     * Get a faculty member by ID
     * @param id The faculty member ID
     * @return The faculty member
     * @throws NonExistentAcademicMemberException If the faculty member does not exist
     */
    public FacultyMember getFacultyMember(String id) throws NonExistentAcademicMemberException {
        FacultyMember facultyMember = facultyMap.get(id);
        if (facultyMember == null) {
            throw new NonExistentAcademicMemberException("Academic Member Not Found with ID " + id);
        }
        return facultyMember;
    }
    
    /**
     * Get a department by code
     * @param code The department code
     * @return The department
     * @throws NonExistentDepartmentException If the department does not exist
     */
    public Department getDepartment(String code) throws NonExistentDepartmentException {
        Department department = departmentMap.get(code);
        if (department == null) {
            throw new NonExistentDepartmentException("Department Not Found with Code " + code);
        }
        return department;
    }
    
    /**
     * Get a program by code
     * @param code The program code
     * @return The program
     * @throws NonExistentProgramException If the program does not exist
     */
    public Program getProgram(String code) throws NonExistentProgramException {
        Program program = programMap.get(code);
        if (program == null) {
            throw new NonExistentProgramException("Program " + code + " Not Found");
        }
        return program;
    }
    
    /**
     * Get a course by code
     * @param code The course code
     * @return The course
     * @throws NonExistentCourseException If the course does not exist
     */
    public Course getCourse(String code) throws NonExistentCourseException {
        Course course = courseMap.get(code);
        if (course == null) {
            throw new NonExistentCourseException("Course " + code + " Not Found");
        }
        return course;
    }
    
    /**
     * Get all students in the system
     * @return The list of students
     */
    public List<Student> getStudents() {
        return students;
    }
    
    /**
     * Get all faculty members in the system
     * @return The list of faculty members
     */
    public List<FacultyMember> getFacultyMembers() {
        return facultyMembers;
    }
    
    /**
     * Get all departments in the system
     * @return The list of departments
     */
    public List<Department> getDepartments() {
        return departments;
    }
    
    /**
     * Get all programs in the system
     * @return The list of programs
     */
    public List<Program> getPrograms() {
        return programs;
    }
    
    /**
     * Get all courses in the system
     * @return The list of courses
     */
    public List<Course> getCourses() {
        return courses;
    }
}
