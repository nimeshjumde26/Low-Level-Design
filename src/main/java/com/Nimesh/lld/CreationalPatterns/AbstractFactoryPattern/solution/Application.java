package com.Nimesh.lld.CreationalPatterns.AbstractFactoryPattern.solution;

//Abstract product interfaces
interface Button{
    void render();
}
interface ScrollBar{
    void scroll();
}

//Windows UI Components
class WindowsButton implements Button{
    public void render(){
        System.out.println("Rendering Windows Button");
    }
}
class WindowsScrollBar implements ScrollBar{
    public void scroll(){
        System.out.println("Scrolling Windows scrollbar");
    }
}

//Mac UI Components
class MacOSButton implements Button{
    public void render(){
        System.out.println("Rendering MacOs Button");
    }
}
class MacOSScrollBar implements ScrollBar{
    public void scroll(){
        System.out.println("Scrolling MacOS scrollbar");
    }
}

//Abstract factory interface
interface UIFactory{
    Button createButton();
    ScrollBar createscrollBar();
}

//Concrete implementations
class WindowsFactory implements UIFactory{

    @Override
    public Button createButton() {
        return new WindowsButton();
    }

    @Override
    public ScrollBar createscrollBar() {
        return new WindowsScrollBar();
    }
}

class MacOSFactory implements UIFactory{

    @Override
    public Button createButton() {
        return new MacOSButton();
    }

    @Override
    public ScrollBar createscrollBar() {
        return new MacOSScrollBar();
    }
}


public class Application {
    private Button button;
    private ScrollBar scrollBar;

    public Application(UIFactory factory){
        this.button = factory.createButton();
        this.scrollBar = factory.createscrollBar();
    }

    public void renderUI(){
        button.render();
        scrollBar.scroll();
    }
    public static void main(String a[]){
        //Use Windows UI
        UIFactory windowsFactory = new WindowsFactory();
        Application app = new Application(windowsFactory);
        app.renderUI();
    }
}
