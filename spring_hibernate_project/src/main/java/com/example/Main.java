package com.example;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.*;
import org.springframework.context.*;
@SpringBootApplication
public class Main {
 public static void main(String[] args){
   ConfigurableApplicationContext ctx=SpringApplication.run(Main.class,args);
   System.out.println("Spring + Hibernate Project Ready");
 }
}