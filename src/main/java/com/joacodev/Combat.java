package com.joacodev;
import java.util.Random;
import java.util.Scanner;

import com.joacodev.characters.*;

public class Combat {
    public Player player;
    public Enemy enemy;
    public String enemyName;

    public Combat(Player player, String enemyName){
        this.player= player;
        switch(enemyName){
            case "EnemyOne": this.enemy= new EnemyOne();
            break;
            case "EnemyTwo": this.enemy= new EnemyTwo();
            break;
            case "EnemyThree": this.enemy= new EnemyThree();
            break;
        }    
    }
    
    public Player getPlayer() {
        return player;
    }
    public void setPlayer(Player player) {
        this.player = player;
    }
    public Enemy getEnemy() {
        return enemy;
    }
    public void setEnemy(Enemy enemy) {
        this.enemy = enemy;
    }
    public void changeTurn(){
        if(player.isItsTurn()==true){
            player.setItsTurn(false);
        }else{
            player.setItsTurn(true);
        }
    }
    public void playerTurnAttack(){
        player.attack(enemy);
    }
    public boolean playerTurnHeal(){
        return player.heal();
    }
    public boolean enemyTurn(){
        Random random= new Random();
        int pickNum= random.nextInt(9);
        if(pickNum < 7){
            enemy.attack(player);
            return true;
        }else{
            enemy.useHability(player);
            return false;
        }
    }
    
    public boolean finishedCombat(){
    return !player.isAlive() || !enemy.isAlive();
    }
}

