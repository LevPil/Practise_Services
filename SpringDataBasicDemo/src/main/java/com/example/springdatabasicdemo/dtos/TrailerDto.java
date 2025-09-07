package com.example.springdatabasicdemo.dtos;

public class TrailerDto {
    private int id;
    private String url;

    public TrailerDto(int id, String url) {
        this.id = id;
        this.url = url;
    }

    public TrailerDto() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override
    public String toString() {
        return "TrailerDto{" +
                "id=" + id +
                ", url='" + url + '\'' +
                '}';
    }

}
