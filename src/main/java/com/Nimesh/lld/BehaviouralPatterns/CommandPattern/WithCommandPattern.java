package com.Nimesh.lld.BehaviouralPatterns.CommandPattern;

import com.Nimesh.lld.BehaviouralPatterns.MementoPattern.Caretaker;

//Command interface
interface Command{
    void execute();
}

//Concrete classes for commands
class BoldCommand implements Command{
    private TextEditor2 editor2;

    public BoldCommand(TextEditor2 editor2){
        this.editor2 = editor2;
    }

    @Override
    public void execute() {
        editor2.boldText();
    }
}

class Button{
    private Command command;

    public void setCommand(Command command){
        this.command = command;
    }
    public void click(){
        command.execute();//Polymorphic behaviour
    }
}

class TextEditor2{

    public void boldText(){
        System.out.println("Text has been bolded....");
    }

    public void italicizeText(){
        System.out.println("Text has been italicized....");
    }

    public void underlineText(){
        System.out.println("Text has been underlined....");
    }
}



public class WithCommandPattern {
    public static void main(String a[]){
        TextEditor2 editor2 = new TextEditor2();

        //Button
        Button button = new Button();
        button.setCommand(new BoldCommand(editor2));
        button.click();
    }
}
