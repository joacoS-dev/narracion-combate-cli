package com.joacodev;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.joacodev.characters.*;
import com.joacodev.scenes.Choice;
import com.joacodev.scenes.NarrativeScene;

public class Main {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
        GameEngine gameEngine= new GameEngine();
        gameEngine.startGame(scanner);
    }
}