package com.joacodev.characters;

public class EnemyTwo extends Enemy {
    
    public EnemyTwo(){
        this.name= "el LLM";
        this.health= 95;
        this.damage= 18;
    }
    public void useHability(Player player){
        System.out.println("Una tercera extremidad emerge del pecho de los hombres. Sube su daño de ataque en 12 puntos.");
        this.damage+=8;
    }
}