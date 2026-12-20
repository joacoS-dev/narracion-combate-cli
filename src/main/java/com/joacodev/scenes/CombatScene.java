package com.joacodev.scenes;
import java.util.List;
import java.util.Scanner;

import com.joacodev.Combat;
import com.joacodev.characters.EnemyOne;
import com.joacodev.characters.Player;

public class CombatScene implements IScene{
    private String sceneId;
    private List<Choice> choices;
    private String nextSceneId;
    private String sceneText;
    private Combat combat;
    private String winText;
    private String looseText;
    private boolean apple;
    
    public CombatScene(String sceneText,String sceneId,String enemy,String nextSceneId
        , String winText, String looseText, boolean apple, Player player) {
        this.sceneId = sceneId;
        this.sceneText = sceneText;
        this.nextSceneId=nextSceneId;

        this.winText= winText;
        this.looseText= looseText;
        this.apple= apple;
        this.combat=new Combat(player,enemy);
    }

    @Override
    public String play(Scanner scanner) {
      System.out.println();
      narrate(this.sceneText);
      if(apple==true){
        combat.player.setApples(3);
      }
      while(!combat.finishedCombat()){
        if(combat.player.isItsTurn()){
            System.out.println("1) Atacar 2)Curarse");
            int choice= scanner.nextInt();
            switch(choice){
            case 1:
                combat.playerTurnAttack();
                narrate("Realizas un ataque, infligiendo " + combat.player.getDamage() +
            " de daño a " + combat.enemy.getName() + " " + "dejandolo con" + " "+ combat.enemy.getHealth() + " "+ "de vida.");
                break;
            case 2:
                boolean heal=combat.playerTurnHeal();
                if(heal==true){
                    narrate(("Te curas 45 puntos de vida y quedas con" + " " + combat.player.getHealth() + " " + "puntos de vida"));
                }else{
                    narrate(("No tienes nada con que curarte..."));
                }
                break;
            }
            System.out.println();
            combat.changeTurn();
        }else{
            boolean turn=combat.enemyTurn();
            if(turn==true){
                narrate(combat.enemy.getName()+" arremete en tu contra y te quita" + " " +combat.enemy.getdamage() + " " +
            "puntos de vida, dejandote con" + " " + combat.player.getHealth() + " " + "puntos de vida.");
            }
            System.out.println();
            combat.changeTurn();
        }
      }
      if(combat.player.isAlive()){
        narrate(this.winText);
        combat.player.setItsTurn(true);
      }else{
        narrate(this.looseText);
        System.exit(0);
      }
      return this.nextSceneId;
    }

    @Override 
    public void narrate(String text){{
    for (char letra : text.toCharArray()) {
        System.out.print(letra);
        try {
            Thread.sleep(45);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    System.out.println(); 
    }
    }

    public static void cleanConsole() {
    System.out.print("\033[H\033[2J");
    System.out.flush();
    }
}