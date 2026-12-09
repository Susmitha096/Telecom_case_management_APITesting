
package pojo;

public class Case {

    private Integer caseId;
    private Integer customerId;
    private String title;
    private String description;
    private String status;
    private String priority;

    // Default constructor
    public Case() {
    }

    // Parameterized constructor
    public Case(Integer caseId, Integer customerId,
                String title, String description,
                String status, String priority) {

        this.caseId = caseId;
        this.customerId = customerId;
        this.title = title;
        this.description = description;
        this.status = status;
        this.priority = priority;
    }

    // Getters and Setters
    public Integer getCaseId() {
        return caseId;
    }

    public void setCaseId(Integer caseId) {
        this.caseId = caseId;
    }

    public Integer getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Integer customerId) {
        this.customerId = customerId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }
}
