package com.joacodev.characters;
import java.util.ArrayList;
import java.util.List;

public class Player { //representar estado del pj
    private final static String NAME= "Mateo";
    private int health= 100;
    private int damage= 30;
    private int apples= 0;
    
    public void setApples(int apples) {
        this.apples = apples;
    }
    private boolean itsTurn= true;

    public boolean isItsTurn() {
        return itsTurn;
    }
    public void setItsTurn(boolean itsTurn) {
        this.itsTurn = itsTurn;
    }
    public Player(){}
    public static String getName() {
        return NAME;
    }
    public int getHealth() {
        return health;
    }
    public void setHealth(int health) {
        this.health = health;
    }
    public int getDamage() {
        return damage;
    }
    public void setDamage(int damage) {
        this.damage = damage;
    }
    public boolean isAlive(){
        return this.health > 0;
    }
    public void takeDamage(int damage){
        this.health -= damage;
        if(this.health < 1){
            this.health= 0;
        }
    }
    public boolean heal(){
        if(this.apples > 0){
            this.health += 45;
            this.apples-=1;
            return true;
        }else{
            return false;
        }
    }
    public void attack(Enemy target){
        target.takeDamage(damage);
    }
    public void killYourself(){
        this.health=0;
    }
}