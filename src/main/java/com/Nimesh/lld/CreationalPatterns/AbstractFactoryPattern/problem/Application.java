package com.Nimesh.lld.CreationalPatterns.AbstractFactoryPattern.problem;

//Windows UI Components
class WindowsButton{
    public void render(){
        System.out.println("Rendering Windows Button");
    }
}
class WindowsScrollBar{
    public void scroll(){
        System.out.println("Scrolling Windows scrollbar");
    }
}

//Mac UI Components
class MacOSButton{
    public void render(){
        System.out.println("Rendering MacOs Button");
    }
}
class MacOSScrollBar{
    public void scroll(){
        System.out.println("Scrolling MacOS scrollbar");
    }
}

public class Application {
    public static void main(String a[]){
        WindowsButton windowsButton = new WindowsButton();
        WindowsScrollBar windowsScrollBar = new WindowsScrollBar();

        //for mac ui you need to override code which is problem

        windowsButton.render();
        windowsScrollBar.scroll();
    }
}
