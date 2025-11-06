package com.example;
import jakarta.persistence.*;
@Entity
@Table(name="students")
public class StudentEntity{
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 private int id;
 @Column(nullable=false)
 private String name;
 @Column(nullable=false)
 private String department;
 public StudentEntity(){}
 public StudentEntity(String n,String d){name=n;department=d;}
 public int getId(){return id;}
 public String getName(){return name;}
 public void setName(String n){name=n;}
 public String getDepartment(){return department;}
 public void setDepartment(String d){department=d;}
}