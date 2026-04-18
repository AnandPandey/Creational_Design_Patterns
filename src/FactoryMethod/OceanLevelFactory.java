package FactoryMethod;

import java.util.ArrayList;
import java.util.List;

public class OceanLevelFactory extends LevelFactory {

    @Override
    protected void createTerrain() {
        System.out.println("[TERRAIN] Creating ocean terrain with coral reefs, kelp forests, and underwater caves...");
    }

    @Override
    protected void spawnEnemies() {
        List<String> enemies = new ArrayList<>();
        enemies.add("Sharks");
        enemies.add("Giant Octopuses");
        enemies.add("Electric Eels");
        System.out.println("[ENEMIES] Spawning ocean enemies: " + enemies);
    }

    @Override
    protected void placePowerUps() {
        List<String> powerUps = List.of("Oxygen Tank", "Trident", "Aqua Shield");
        System.out.println("[POWER-UPS] Placing ocean power-ups: " + powerUps);
    }
}

