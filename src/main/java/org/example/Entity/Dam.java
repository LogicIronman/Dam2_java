package org.example.Entity;

public class Dam {
    private Integer id;
    private String name;
    private String river;
    private Double capacity;
    private String completeDate;

    public Dam() {
    }

    public Dam(Integer id, String name, String river, Double capacity, String completeDate) {
        this.id = id;
        this.name = name;
        this.river = river;
        this.capacity = capacity;
        this.completeDate = completeDate;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRiver() {
        return river;
    }

    public void setRiver(String river) {
        this.river = river;
    }

    public Double getCapacity() {
        return capacity;
    }

    public void setCapacity(Double capacity) {
        this.capacity = capacity;
    }

    public String getCompleteDate() {
        return completeDate;
    }

    public void setCompleteDate(String completeDate) {
        this.completeDate = completeDate;
    }
}
