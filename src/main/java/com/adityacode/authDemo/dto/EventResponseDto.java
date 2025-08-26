package com.adityacode.authDemo.dto;



public class EventResponseDto {
    private Long Id;
    private String title;
    private String description;
    private String date;
    private String location;

    public EventResponseDto(){

    }

    public EventResponseDto(Long id, String title, String description, String date, String location) {
        Id = id;
        this.title = title;
        this.description = description;
        this.date = date;
        this.location = location;
    }

}
