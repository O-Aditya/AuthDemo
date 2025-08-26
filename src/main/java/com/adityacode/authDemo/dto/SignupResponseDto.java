package com.adityacode.authDemo.dto;

public class SignupResponseDto {

    private Long id;
    private String username;

    // Default constructor
    public SignupResponseDto() {
    }

    // Parameterized constructor
    public SignupResponseDto(Long id, String username) {
        this.id = id;
        this.username = username;
    }

    // Getter for id
    public Long getId() {
        return id;
    }

    // Setter for id
    public void setId(Long id) {
        this.id = id;
    }

    // Getter for username
    public String getUsername() {
        return username;
    }

    // Setter for username
    public void setUsername(String username) {
        this.username = username;
    }

    // toString method
    @Override
    public String toString() {
        return "SignupResponseDto{" +
                "id=" + id +
                ", username='" + username + '\'' +
                '}';
    }
}