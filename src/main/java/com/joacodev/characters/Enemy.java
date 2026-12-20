package com.joacodev.characters;

public abstract class Enemy {
    public  String name;
    public int health;
    public int damage;
    public boolean itsTurn= false;
    
    public boolean isItsTurn() {
        return itsTurn;
    }
    public void setItsTurn(boolean itsTurn) {
        this.itsTurn = itsTurn;
    }
    public Enemy(){}
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getHealth() {
        return health;
    }
    public void setHealth(int health) {
        this.health = health;
    }
    public int getdamage() {
        return damage;
    }
    public void setdamage(int damage) {
        this.damage= damage;
    }
    public boolean isAlive(){
        return this.health > 0;
    }
    public void takeDamage(int damage){
        this.health = this.health - damage;
        if(this.health < 1){
            this.health= 0;
        }
    }
    public void attack(Player player){
        player.takeDamage(damage);
    }
    public abstract void useHability(Player player);
}
