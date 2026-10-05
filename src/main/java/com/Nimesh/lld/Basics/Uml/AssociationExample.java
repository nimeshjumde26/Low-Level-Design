package com.Nimesh.lld.Basics.Uml;

//Teacher class
class Teacher{
    private String name;

    public Teacher(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public void teach(Student student){
        System.out.println(name + " is teaching " + student.getName());
    }
}

//Student class
class Student{
    private String name;

    public Student(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }
}

public class AssociationExample {
    public static void main(String a[]){
        Teacher teacher = new Teacher("Nimesh");
        Student student = new Student("Shreyash");

        //Association between teacher and student
        teacher.teach(student);
    }
}
