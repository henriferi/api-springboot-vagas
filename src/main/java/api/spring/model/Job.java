package api.spring.model;

public class Job {

    private Long id;
    private String title;
    private String description;
    private Boolean active;

    public Job() {
    }

    public Job(Long id, String title, String description, Boolean active) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.active = active;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }
}