package model;

public class Student {

    private int id;
    private String name;
    private String section;
    private double grade;

    public Student() {
    }

    public Student(int id, String name, String section, double grade) {
        this.id = id;
        this.name = name;
        this.section = section;
        this.grade = grade;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSection() {
        return section;
    }

    public void setSection(String section) {
        this.section = section;
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }
}