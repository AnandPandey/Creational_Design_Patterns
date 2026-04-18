package FactoryMethod;

public class Main {

    public static void main(String[] args) {
        System.out.println("========== TEMPLATE METHOD PATTERN - LEVEL FACTORY ==========\n");

        System.out.println("--- Forest Level (Difficulty: HARD) ---");
        LevelFactory forestLevel = new ForestLevelFactory();
        forestLevel.loadLevel("forestLevel",8);

        System.out.println("--- Cave Level (Difficulty: MEDIUM) ---");
        LevelFactory caveLevel = new CaveLevelFactory();
        caveLevel.loadLevel("caveLevel",6);

        System.out.println("--- Desert Level (Difficulty: EASY) ---");
        LevelFactory desertLevel = new DesertLevelFactory();
        desertLevel.loadLevel("desertLevel",3);

        System.out.println("--- Ocean Level (Difficulty: HARD) ---");
        LevelFactory oceanLevel = new OceanLevelFactory();
        oceanLevel.loadLevel("oceanLevel",9);

        System.out.println("--- Space Level (Difficulty: EXTREME) ---");
        System.out.println(">>> Note: SpaceLevelFactory was added WITHOUT modifying LevelFactory or any existing factory <<<");
        LevelFactory spaceLevel = new SpaceLevelFactory();
        spaceLevel.loadLevel("spaceLevel",10);
        System.out.println("\n========== PATTERN BENEFITS ==========");
        System.out.println("✓ Template Method Pattern ensures ALL levels follow the same lifecycle:");
        System.out.println("  1. Validate (shared)");
        System.out.println("  2. Create Terrain (type-specific)");
        System.out.println("  3. Spawn Enemies (type-specific)");
        System.out.println("  4. Place Power-ups (type-specific)");
        System.out.println("  5. Play Music (shared)");
        System.out.println("  6. Start Countdown (shared)");
        System.out.println("\n✓ SpaceLevelFactory inherits validate(), playMusic(), and startCountdown() for FREE");
        System.out.println("✓ New level types can be added WITHOUT modifying existing code (Open/Closed Principle)");
        System.out.println("✓ No if-else chains - polymorphism handles type differences");
        System.out.println("✓ Full SOLID compliance!\n");
    }
}

