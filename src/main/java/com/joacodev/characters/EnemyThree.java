package com.joacodev.characters;

public class EnemyThree extends Enemy{

    public EnemyThree(){
        this.name= "Dragón";
        this.health= 120;
        this.damage= 22;
    }
    public void useHability(Player player){
        this.attack(player);
        this.attack(player);
        System.out.println("El Dragón te alcanza con un aletazo desgarrando la piel de tu pierna, infligiéndote" + " " + this.getdamage()+" "+"dejandote con"+" "+player.getHealth()+" "+"puntos de vida." );
    }
}
