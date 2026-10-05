package com.Nimesh.lld.BehaviouralPatterns.CommandPattern;

import org.w3c.dom.Text;

class TextEditor{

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

//UI Button method
class BoldButton{
    private TextEditor editor;

    public BoldButton(TextEditor editor){
        this.editor = editor;
    }
    public void click(){
        editor.boldText();
    }
}

class italicizeButton{
    private TextEditor editor;

    public italicizeButton(TextEditor editor){
        this.editor = editor;
    }
    public void click(){
        editor.italicizeText();
    }
}

class underlineButton{
    private TextEditor editor;

    public underlineButton(TextEditor editor){
        this.editor = editor;
    }
    public void click(){
        editor.underlineText();
    }
}


public class WithoutCommandPattern {
    public static void main(String a[]){
        TextEditor editor = new TextEditor();
        BoldButton boldButton = new BoldButton(editor);
        italicizeButton italicizeButton = new italicizeButton(editor);

        boldButton.click();
        italicizeButton.click();
    }
}
