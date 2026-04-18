package FactoryMethod;

import java.util.ArrayList;
import java.util.List;

public class CaveLevelFactory extends LevelFactory {

    @Override
    protected void createTerrain() {
        System.out.println("[TERRAIN] Creating cave terrain with rocks, stalactites, and lava pools...");
    }

    @Override
    protected void spawnEnemies() {
        List<String> enemies = new ArrayList<>();
        enemies.add("Giant Spiders");
        enemies.add("Bats");
        System.out.println("[ENEMIES] Spawning cave enemies: " + enemies);
    }

    @Override
    protected void placePowerUps() {
        List<String> powerUps = List.of("Fire Resistance", "Night Vision", "Strength Boost");
        System.out.println("[POWER-UPS] Placing cave power-ups: " + powerUps);
    }
}

