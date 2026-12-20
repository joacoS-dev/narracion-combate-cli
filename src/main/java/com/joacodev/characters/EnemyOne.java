package com.joacodev.characters;

public class EnemyOne extends Enemy {

    public EnemyOne() {
        this.name= "Bicho metálico";
        this.health= 85;
        this.damage= 12;
    }
    public void useHability(Player player){
        this.attack(player);
        this.attack(player);
        System.out.println("La araña salta,da una vuelta en el aire y queda en el techo, se pone encima tuyo y deja caer un liquido bizcoso que te inflige 24 de daño" + this.getdamage() * 2 +"dejandote con" + " "+ player.getHealth() + " " + "puntos de vida.");
        System.out.println(" ");
    }
}
