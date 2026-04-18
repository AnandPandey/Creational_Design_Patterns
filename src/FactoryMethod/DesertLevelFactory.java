package FactoryMethod;

import java.util.ArrayList;
import java.util.List;

public class DesertLevelFactory extends LevelFactory {

    @Override
    protected void createTerrain() {
        System.out.println("[TERRAIN] Creating desert terrain with sand dunes, cacti, and mirages...");
    }

    @Override
    protected void spawnEnemies() {
        List<String> enemies = new ArrayList<>();
        enemies.add("Scorpion");
        enemies.add("Bandit");
        System.out.println("[ENEMIES] Spawning desert enemies: " + enemies);
    }

    @Override
    protected void placePowerUps() {
        List<String> powerUps = List.of("Water Canteen", "Heat Resistance", "Sandal Boots");
        System.out.println("[POWER-UPS] Placing desert power-ups: " + powerUps);
    }
}

