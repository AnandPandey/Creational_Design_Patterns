package FactoryMethod;

public abstract class LevelFactory {

    public final void loadLevel(String type, int difficulty) {
        System.out.println("=== Starting Level Creation ===");

        validateLevel(type,difficulty);
        createTerrain();
        spawnEnemies();

        placePowerUps();
        playMusic();

        startCountdown();

        System.out.println("=== Level Creation Complete ===\n");
    }

    private void validateLevel(String type, int difficulty) {
        System.out.println("[VALIDATE] Validating " + type + "for difficulty: " + difficulty);
    }

    private void playMusic() {
        System.out.println("[MUSIC] Playing ambient background music...");
    }

    private void startCountdown() {
        System.out.println("[COUNTDOWN] Starting 3... 2... 1... BEGIN!\n");
    }

    protected abstract void createTerrain();
    protected abstract void spawnEnemies();
    protected abstract void placePowerUps();
}

