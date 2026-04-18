package FactoryMethod;

import java.util.ArrayList;
import java.util.List;

public class ForestLevelFactory extends LevelFactory {

    @Override
    protected void createTerrain() {
        System.out.println("[TERRAIN] Creating forest terrain with grass, trees, and water features...");
    }

    @Override
    protected void spawnEnemies() {
        List<String> enemies = new ArrayList<>();
        enemies.add("Wolf");
        enemies.add("Bear");
        enemies.add("Wild Boar");
        System.out.println("[ENEMIES] Spawning forest enemies: " + enemies);
    }

    @Override
    protected void placePowerUps() {
        List<String> powerUps = List.of("Health Potion", "Speed Boots", "Shield");
        System.out.println("[POWER-UPS] Placing forest power-ups: " + powerUps);
    }
}

