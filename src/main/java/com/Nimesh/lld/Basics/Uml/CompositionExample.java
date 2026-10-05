package com.Nimesh.lld.Basics.Uml;

import java.util.ArrayList;
import java.util.List;

//Room class
class Room{
    public String name;

    public Room(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }
}

//House class
class House{
    private List<Room> rooms;

    public House(){
        rooms = new ArrayList<>();
        rooms.add(new Room("Living Room"));
        rooms.add(new Room("Bedroom"));
    }

    public void showRoom(){
        for(Room room : rooms){
            System.out.println(room.getName());
        }
    }
}

public class CompositionExample {
    public static void main(String a[]) {
        House house = new House();
        house.showRoom();
    }
}
