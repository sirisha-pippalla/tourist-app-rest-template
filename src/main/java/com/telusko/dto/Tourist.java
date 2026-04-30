package com.telusko.dto;

public class Tourist {

    private Integer id;
    private String name;
    private String city;
    private String packageType;
    private Double budget;

    public Double getBudget() {
        return budget;
    }

    public void setBudget(Double budget) {
        this.budget = budget;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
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

    public String getPackageType() {
        return packageType;
    }

    public void setPackageType(String packageType) {
        this.packageType = packageType;
    }

    public Tourist() {
    }

    public Tourist(Integer id ,Double budget, String city, String name, String packageType) {
        this.id=id;
        this.budget = budget;
        this.city = city;
        this.name = name;
        this.packageType = packageType;
    }

    @Override
    public String toString() {
        return "Tourist{" +
                "budget=" + budget +
                ", id=" + id +
                ", name='" + name + '\'' +
                ", city='" + city + '\'' +
                ", packageType='" + packageType + '\'' +
                '}';
    }
}
