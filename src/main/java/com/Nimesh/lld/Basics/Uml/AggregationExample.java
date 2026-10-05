package com.Nimesh.lld.Basics.Uml;


import java.util.Arrays;
import java.util.List;

//professor class
class Professor{
    private String name;

    public Professor(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }
}

//Department class(Aggregation relationship)
class Department{
    private String name;
    private List<Professor> professors;

    public Department(String name, List<Professor> professors){
        this.name = name;
        this.professors = professors;
    }

    public void showProfessors(){
        System.out.println("Department :" + name);
        for(Professor prof : professors){
            System.out.println(prof.getName());
        }
    }
}

public class AggregationExample {
    public static void main(String a[]){
        Professor prof1 = new Professor("Dr . Jones");
        Professor prof2 = new Professor("Dr . Smith");

        List<Professor> professors = Arrays.asList(prof1,prof2);
        Department department = new Department("Computer science",professors);

        //Aggregation relationship : department has professors , but professors can exists
        //independently

        department.showProfessors();

    }
}
