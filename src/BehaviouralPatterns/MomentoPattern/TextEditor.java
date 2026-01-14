package BehaviouralPatterns.MomentoPattern;

public class TextEditor {
    private String content;

    public void write(String context){
        this.content = context;
    }

    public String getContent() {
        return content;
    }
}

