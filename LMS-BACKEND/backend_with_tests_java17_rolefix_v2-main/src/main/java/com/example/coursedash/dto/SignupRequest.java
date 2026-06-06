package com.example.coursedash.dto;

public class SignupRequest {
    private String email;
    private String password;
    private String fullName;
    private String role;

    public String getEmail(){return email;}
    public void setEmail(String e){this.email=e;}
    public String getPassword(){return password;}
    public void setPassword(String p){this.password=p;}
    public String getFullName(){return fullName;}
    public void setFullName(String f){this.fullName=f;}
    public String getRole(){return role;}
    public void setRole(String r){this.role=r;}
}
