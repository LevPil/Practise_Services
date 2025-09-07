package com.example.springdatabasicdemo.dtos;

public class DirectorDto {
    private int id;
    private String fullName;


    public DirectorDto(int id, String fullName) {
        this.id = id;
        this.fullName = fullName;
    }

    public DirectorDto() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }


    @Override
    public String toString() {
        return "DirectorDto{" +
                "id=" + id +
                ", fullName='" + fullName + '\'' +
                '}';
    }
}