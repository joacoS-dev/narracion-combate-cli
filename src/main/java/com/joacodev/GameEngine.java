package com.joacodev;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.joacodev.characters.Player;
import com.joacodev.scenes.*;

public class GameEngine {
   private ObjectMapper mapper= new ObjectMapper();
   private List<SceneDTO> scenes;
   private HashMap<String,IScene> scenesMap= new HashMap<>();

   public GameEngine(){
    cleanConsole();
    loadScenes();
    Player player = new Player();
    for (SceneDTO scene : scenes) {
        if("narrative".equals(scene.getType())){
            scenesMap.put(scene.getSceneId(), new NarrativeScene(scene.getText(), scene.getChoices(),scene.getSceneId(),scene.isDead()));
        }else{
            scenesMap.put(scene.getSceneId(), new CombatScene(scene.getText(), scene.getSceneId(),scene.getEnemy(),scene.getNextSceneIdAftC(), scene.getWinText(), scene.getLooseText(),scene.isApple(),player));
        }
    }
   }
   public void loadScenes(){ //cargar las escenas del json
    try(InputStream is = GameEngine.class.getResourceAsStream("/scenes.json")){
        if(is == null){
            throw new IllegalStateException("No se encontraron escenas");
        }
        scenes = mapper.readValue(is, new TypeReference<List<SceneDTO>>() {});
    }catch(IOException e){
        throw new IllegalStateException("No se pueden cargar las escenas", e);
    }
   }

   public void startGame(Scanner scanner){
    String currentId= "inicio";
    while(currentId != null){
        currentId= scenesMap.get(currentId).play(scanner);
        if(currentId=="final"){
            scenesMap.get(currentId).play(scanner);
            System.exit(0);
        }
    }
   };

   public static void cleanConsole() {
    System.out.print("\033[H\033[2J");
    System.out.flush();
    }
}
