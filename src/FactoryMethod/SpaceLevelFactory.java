package FactoryMethod;

import java.util.ArrayList;
import java.util.List;

public class SpaceLevelFactory extends LevelFactory {

    @Override
    protected void createTerrain() {
        System.out.println("[TERRAIN] Creating space terrain with asteroids, space station, and zero gravity...");
    }

    @Override
    protected void spawnEnemies() {
        List<String> enemies = new ArrayList<>();
        enemies.add("Aliens");
        enemies.add("Drones");
        System.out.println("[ENEMIES] Spawning space enemies: " + enemies);
    }

    @Override
    protected void placePowerUps() {
        List<String> powerUps = List.of("Jetpack", "Laser Blaster", "Energy Shield");
        System.out.println("[POWER-UPS] Placing space power-ups: " + powerUps);
    }
}

