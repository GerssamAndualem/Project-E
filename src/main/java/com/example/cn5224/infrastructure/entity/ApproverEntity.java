
package com.example.cn5224.infrastructure.entity;

import jakarta.persistence.*;

@Entity
public class ApproverEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

    public Long getId(){return id;}
    public String getName(){return name;}
    public void setName(String name){this.name=name;}
}
