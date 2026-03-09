/**
 * Abstract class representing an academic entity in the system
 */
public abstract class AbstractAcademicEntity implements AcademicEntity {
    private String code;
    private String name;
    private String description;
    
    /**
     * Constructor for AbstractAcademicEntity
     * @param code The entity's code
     * @param name The entity's name
     * @param description The entity's description
     */
    public AbstractAcademicEntity(String code, String name, String description) {
        this.code = code;
        this.name = name;
        this.description = description;
    }
    
    @Override
    public String getCode() {
        return code;
    }
    
    @Override
    public String getName() {
        return name;
    }
    
    @Override
    public String getDescription() {
        return description;
    }
}
