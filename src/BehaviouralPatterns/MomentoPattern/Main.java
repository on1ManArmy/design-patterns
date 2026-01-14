package BehaviouralPatterns.MomentoPattern;

public class Main {
    public static void main(String[] args){
        TextEditor textEditor = new TextEditor();
        textEditor.write("Hello world ");
        textEditor.write("Hey Everyone ");


        System.out.println(textEditor.getContent());
    }
}
