package com.adityacode.authDemo.dto;


public class LoginResponseDto {

    private String jwt;
    private String username;

    public LoginResponseDto(String jwt, String username) {
        this.jwt = jwt;
        this.username = username;
    }

    public String getJwt() {
        return jwt;
    }

    public void setJwt(String jwt) {
        this.jwt = jwt;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    @Override
    public String toString() {
        return "LoginResponseDto{" +
                "jwt='" + jwt + '\'' +
                ", username='" + username + '\'' +
                '}';
    }
}
