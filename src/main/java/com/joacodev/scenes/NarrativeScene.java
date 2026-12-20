package com.joacodev.scenes;
import java.util.List;
import java.util.Scanner;

public class NarrativeScene implements IScene{
    private String sceneId;
    private final String sceneText;
    private final List<Choice> choices;
    private boolean dead;
    public NarrativeScene(String sceneText, List<Choice> choices, String sceneId,boolean dead) {
        this.sceneText = sceneText;
        this.choices = choices;
        this.sceneId= sceneId;
        this.dead= dead;
    }

    @Override
    public String play(Scanner scanner) { //mostrar la escena, sus choics y devolver el id de la escena siguiente correspondiente a tu choice.
        System.out.println();
        narrate(sceneText);
        if(dead==true){
            System.exit(0);
        }
        if(choices.isEmpty()){return null;}
        for(int i=0; i<choices.size(); i++){
            System.out.println(i+1 + ")" + choices.get(i).getText());
        }
        int selectedOption= readOption(scanner);
        System.out.println();
        return choices.get(selectedOption-1).getNextSceneId(); //retorno el id de la escena que corresponde al choice.
    }

    public int readOption(Scanner scanner){
        while (true) {
        if (scanner.hasNextInt()) {
            int n = scanner.nextInt();
            if (n >= 1 && n <= choices.size()) {
                return n;
            }
        } else {
            scanner.next(); 
        }
            System.out.println("Formidable que no puedas elegir una opción");
        }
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
    try {
            Thread.sleep(1550);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    }

    public static void cleanConsole() {
    System.out.print("\033[H\033[2J");
    System.out.flush();
    }
}
