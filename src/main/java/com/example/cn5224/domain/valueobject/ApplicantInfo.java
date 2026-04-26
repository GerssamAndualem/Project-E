
package com.example.cn5224.domain.valueobject;

public class ApplicantInfo {
    private String name;
    private String email;

    public ApplicantInfo(String name, String email){
        this.name=name;
        this.email=email;
    }

    public String getName(){return name;}
    public String getEmail(){return email;}
}
