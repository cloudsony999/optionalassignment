package model;

import java.util.Optional;

public class Employee {
    private int id;
    private String name;
    private Optional<Integer> testScore;


    public Employee(int id, String name, Integer testScore) {
        this.id = id;
        this.name = name;
        this.testScore = Optional.ofNullable(testScore);//Main NPE protection
    }

    public Employee() {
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

    public Optional<Integer> getTestScore() {
        return testScore;
    }

    public void setTestScore(Integer testScore) {
        this.testScore =Optional.ofNullable(testScore);
    }

    //-100 means no testScore found
    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", testScore=" + testScore.orElse(new Integer(-100)) +
                '}';
    }
}
