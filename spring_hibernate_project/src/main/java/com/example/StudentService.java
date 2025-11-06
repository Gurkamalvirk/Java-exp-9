package com.example;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.*;
@Service
public class StudentService{
 @Autowired
 private StudentRepository repo;
 public StudentEntity addStudent(StudentEntity s){ return repo.save(s); }
 public List<StudentEntity> getAll(){ return repo.findAll(); }
 public StudentEntity update(int id,String name){
     StudentEntity s=repo.findById(id).get();
     s.setName(name);
     return repo.save(s);
 }
 public void delete(int id){ repo.deleteById(id); }
}