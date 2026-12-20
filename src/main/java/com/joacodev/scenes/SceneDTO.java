package com.joacodev.scenes;

import java.util.List;

public class SceneDTO {
    private String sceneId;
    private String text;
    private String winText;
    public String getWinText() {
        return winText;
    }

    public void setWinText(String winText) {
        this.winText = winText;
    }
    private String looseText;
    public String getLooseText() {
        return looseText;
    }

    public void setLooseText(String looseText) {
        this.looseText = looseText;
    }
    private List<Choice> choices;
    private String type;
    private String enemy;
    private boolean apple;
    private boolean dead;
    public boolean isDead() {
        return dead;
    }

    public void setDead(boolean dead) {
        this.dead = dead;
    }

    public boolean isApple() {
        return apple;
    }

    public void setApple(boolean apple) {
        this.apple = apple;
    }
    private String nextSceneIdAftC;
    
    public String getNextSceneIdAftC() {
        return nextSceneIdAftC;
    }

    public void setNextSceneIdAftC(String nextSceneIdAftC) {
        this.nextSceneIdAftC = nextSceneIdAftC;
    }

    public String getEnemy() {
        return enemy;
    }

    public void setEnemy(String enemy) {
        this.enemy = enemy;
    }

    public SceneDTO(){}
    
    public String getSceneId() {
        return sceneId;
    }
    public void setSceneId(String sceneId) {
        this.sceneId = sceneId;
    }
    public String getText() {
        return text;
    }
    public void setText(String text) {
        this.text = text;
    }
    public List<Choice> getChoices() {
        return choices;
    }
    public void setChoices(List<Choice> choices) {
        this.choices = choices;
    }
    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }    
}
