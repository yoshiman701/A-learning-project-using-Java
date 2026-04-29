package com.example.demo;
import java.util.Scanner;
import java.util.stream.Stream;

import org.springframework.boot.SpringApplication;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.io.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Main {
    
    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
        // int[] a = {1,2,3};
        // ArrayList<Integer> b = new ArrayList<>(List.of(1,2));
        // System.out.println(a);
        // System.out.println(b);
        // try {
        //     BufferedReader br = new BufferedReader(new FileReader("sample.txt"));
        //     String line;
        //     while ((line = br.readLine()) != null) {
        //         System.out.println(line);
        //     }

        //     br.close();
        // } catch(IOException e) {
        //     e.printStackTrace();
        // }
    }
    public record InnerMain(String name) {
        public InnerMain(String name) {
            this.name = name;
        }
    }
    
  
}
class Emplayee {
    private int id;
    private String name;
    private int salary;

    public Emplayee(int id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    public int getId(){
        return this.id;
    }
    public String getName(){
        return this.name;
    }
    public int getSalary() {
        return this.salary;
    }

    @Override
    public boolean equals(Object o) {
        if(!(o instanceof Emplayee)) return false;
        Emplayee emplayee = (Emplayee) o;
        return id == emplayee.id;
    }
    @Override
    public int hashCode(){
        return Objects.hash(id);
    }
}

// class EmployeeManager {
//     private static ArrayList<Emplayee> EmplayeeList;

//     private final Map<Integer, Emplayee> employees = new HashMap<>();

//     public void add(Emplayee enEmplayee) {
//        employees.putIfAbsent(enEmplayee.getId(), enEmplayee);
//     }

//     // id で社員を検索
//     public Optional<Emplayee> findById(int id) {
//         return Optional.ofNullable(employees.get(id));
//     }

//     // 給与が threshold より高い社員を、給与の降順で返す
//     public List<Emplayee> findHighSalary(int threshold) {
//         return employees.values().stream()
//                 .filter(e -> e.getSalary() > threshold)
//                 .sorted(Comparator.comparingInt(Emplayee::getSalary).reversed())
//                 .collect(Collectors.toList());
//     }

//     // 給与レンジでグループ化
//     public Map<Integer, List<Emplayee>> groupBySalaryRange() {
//         return employees.values().stream()
//                 .collect(Collectors.groupingBy(e -> {
//                     int salary = e.getSalary();
//                     if (salary < 3000) {
//                         return 0;
//                     } else if (salary < 6000) {
//                         return 3000;
//                     } else {
//                         return 6000;
//                     }
//                 }));
//     }

// }
class User {
    private String name;
    private int age;

    public User(String name, int age) {
        this.name = name;
        this.age = age;
    }

     public String getName() {
        return name;
     }

     public int getAge() {
        return age;
     }
}
