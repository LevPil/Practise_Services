package edu.rutmiit.demo.springai.dtos;

public class PredictionRequestDto {
    private double age;
    private String gender;
    private String jobRole;
    private double workHoursPerWeek;
    private double satisfactionLevel;
    public double getAge() { return age; }
    public void setAge(double age) { this.age = age; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getJobRole() { return jobRole; }
    public void setJobRole(String jobRole) { this.jobRole = jobRole; }

    public double getWorkHoursPerWeek() { return workHoursPerWeek; }
    public void setWorkHoursPerWeek(double workHoursPerWeek) { this.workHoursPerWeek = workHoursPerWeek; }

    public double getSatisfactionLevel() { return satisfactionLevel; }
    public void setSatisfactionLevel(double satisfactionLevel) { this.satisfactionLevel = satisfactionLevel; }
}

