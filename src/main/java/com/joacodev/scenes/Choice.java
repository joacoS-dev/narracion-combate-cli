package com.joacodev.scenes;

public class Choice{
    private String text;
    private String nextSceneId;
    public Choice(){}
    public Choice(String choiceText, String nextSceneId){
        this.text= choiceText;
        this.nextSceneId= nextSceneId;
    }
    public String getText() {
        return text;
    }
    public String getNextSceneId() {
        return nextSceneId;
    }
}
