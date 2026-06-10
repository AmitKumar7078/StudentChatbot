package model;

public class Student {
    private int id;
    private String name;
    private String email;
    private String password;
    private String branch;
    private int year;

    public Student() {}

    public Student(String name, String email, String password, String branch, int year) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.branch = branch;
        this.year = year;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getBranch() { return branch; }
    public void setBranch(String branch) { this.branch = branch; }
    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }
}
