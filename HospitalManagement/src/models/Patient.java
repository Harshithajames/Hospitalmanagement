package models;

public class Patient {
    private int id;
    private String name;
    private int age;
    private String gender;
    private String symptom;

    public Patient() {}

    public Patient(int id, String name, int age, String gender, String symptom) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.symptom = symptom;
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

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getSymptom() {
        return symptom;
    }

    public void setSymptom(String symptom) {
        this.symptom = symptom;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                ", Name: " + name +
                ", Age: " + age +
                ", Gender: " + gender +
                ", Symptom: " + symptom;
    }
}