package com.Nimesh.lld.BehaviouralPatterns.MementoPattern;

public class TextEditorMain {
    public static void main(String a[]){
        TextEditor textEditor = new TextEditor();
        Caretaker caretaker = new Caretaker();

        textEditor.write("A");
        caretaker.saveState(textEditor);

        textEditor.write("B");
        caretaker.saveState(textEditor);

        textEditor.write("C");
        caretaker.saveState(textEditor);

        //Problem - > Undo the last write

        caretaker.undo(textEditor);
        caretaker.undo(textEditor);

        System.out.println(textEditor.getContent());
    }
}
