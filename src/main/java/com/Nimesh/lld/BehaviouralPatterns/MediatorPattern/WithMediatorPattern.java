package com.Nimesh.lld.BehaviouralPatterns.MediatorPattern;

import java.util.ArrayList;
import java.util.List;

interface ChatMediator{
    void sendMessage(String msg , ChatUser user);
    void addUser(ChatUser user);
}

class ChatRoom implements ChatMediator{
    private List<ChatUser> users;

    public ChatRoom(){
        this.users = new ArrayList<>();
    }

    @Override
    public void sendMessage(String msg, ChatUser sender) {
        for(ChatUser user : users){
            if(user !=sender) {
                user.receiveMessage(msg, sender);
            }
        }
    }

    @Override
    public void addUser(ChatUser user) {
        users.add(user);
    }
}

class ChatUser{
    private String name;
    private ChatMediator mediator;

    public ChatUser(String name , ChatMediator mediator){
        this.name = name;
        this.mediator = mediator;
    }

    public void sendMessage(String msg){
        System.out.println(this.name + " Sending a message " + msg);
        mediator.sendMessage(msg,this);
    }

    public String getName(){
        return name;
    }

    public void receiveMessage(String msg , ChatUser sender){
        System.out.println(this.name + " received message: "+msg+" from the " + sender.getName() );
    }
}
public class WithMediatorPattern {
    public static void main(String a[]){
        ChatMediator chatRoom = new ChatRoom();

        ChatUser rahul = new ChatUser("Rahul",chatRoom);
        ChatUser amit = new ChatUser("Amit",chatRoom);
        ChatUser neha = new ChatUser("neha",chatRoom);

        amit.sendMessage("Hi everyone");
    }
}
