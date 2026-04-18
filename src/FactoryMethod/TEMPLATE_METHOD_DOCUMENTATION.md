# Template Method Pattern - Level Factory Documentation

## Overview

This documentation covers the implementation of the **Template Method Pattern** applied to a game level creation system. The pattern defines the skeleton of an algorithm in a base class but lets subclasses override specific steps without changing the algorithm's structure.

---

## Task 1: Shared Workflow Analysis

### Current Implementation Structure

The `LevelFactory` abstract class implements the Template Method pattern with a predefined lifecycle:

```
loadLevel(difficulty)
  ├── validateLevel(difficulty)    [SHARED - Concrete]
  ├── createTerrain()              [TYPE-SPECIFIC - Abstract]
  ├── spawnEnemies()               [TYPE-SPECIFIC - Abstract]
  ├── placePowerUps()              [TYPE-SPECIFIC - Abstract]
  ├── playMusic()                  [SHARED - Concrete]
  └── startCountdown()             [SHARED - Concrete]
```

### Shared vs. Type-Specific Steps

| Step | Type | Implementation |
|------|------|-----------------|
| Validate | Shared | Concrete (private in base class) |
| Create Terrain | Type-Specific | Abstract (overridden by subclasses) |
| Spawn Enemies | Type-Specific | Abstract (overridden by subclasses) |
| Place Power-ups | Type-Specific | Abstract (overridden by subclasses) |
| Play Music | Shared | Concrete (private in base class) |
| Start Countdown | Shared | Concrete (private in base class) |

### If-Else Chains

**Count: 0 if-else chains**

The implementation uses **polymorphism** instead of conditional logic. The abstract methods eliminate the need for type checking and if-else statements.

### SOLID Principles Compliance

#### ✅ Single Responsibility Principle (SRP)
- Each concrete factory is responsible for only one level type
- Base class is responsible only for orchestrating the workflow
- Each method has a single, well-defined purpose

#### ✅ Open/Closed Principle (OCP)
- System is **open for extension**: New level types can be added by creating new subclasses
- System is **closed for modification**: Existing classes don't need to change
- Example: `SpaceLevelFactory` was added without modifying `LevelFactory` or any existing factory

#### ✅ Liskov Substitution Principle (LSP)
- All `LevelFactory` subclasses can be used interchangeably
- Subclasses maintain the expected behavior of the parent class
- Client code doesn't need to know the concrete type

#### ✅ Interface Segregation Principle (ISP)
- Only three abstract methods to implement: `createTerrain()`, `spawnEnemies()`, `placePowerUps()`
- Subclasses are not forced to implement unnecessary methods

#### ✅ Dependency Inversion Principle (DIP)
- Client depends on the abstract `LevelFactory` type, not concrete implementations
- High-level modules don't depend on low-level modules; both depend on abstractions

---

## Task 2: Template Method Interface Design

### Abstract Base Class: LevelFactory

```java
public abstract class LevelFactory {
    
    // Template Method - Defines the algorithm structure
    public final void loadLevel(String difficulty) {
        // Steps are executed in a fixed order
        // Shared and type-specific steps are orchestrated here
    }
    
    // Shared Workflow Methods (Concrete - Hidden Implementation)
    private void validateLevel(String difficulty)
    private void playMusic()
    private void startCountdown()
    
    // Type-Specific Abstract Methods (Must be overridden)
    protected abstract void createTerrain();
    protected abstract void spawnEnemies();
    protected abstract void placePowerUps();
}
```

### Design Rationale

1. **`final` keyword on `loadLevel()`**
   - Prevents subclasses from breaking the algorithm structure
   - Ensures the template method is never overridden

2. **Private shared methods**
   - `validateLevel()`, `playMusic()`, `startCountdown()` are private
   - Subclasses don't need to worry about these steps
   - Implementation details are hidden

3. **Protected abstract methods**
   - `createTerrain()`, `spawnEnemies()`, `placePowerUps()` are abstract
   - Subclasses MUST provide type-specific implementations
   - Visibility is `protected` (not public) to keep implementation details internal to the package

### Why These Three Methods?

The three abstract methods capture the **unique aspects** of each level type:

- **`createTerrain()`**: How the physical environment is built
- **`spawnEnemies()`**: What enemies inhabit this level
- **`placePowerUps()`**: What power-ups are available

Everything else in the lifecycle is generic and handled by the template method.

---

## Task 3: Concrete Level Factories

### ForestLevelFactory

```java
public class ForestLevelFactory extends LevelFactory {
    
    @Override
    protected void createTerrain() {
        System.out.println("[TERRAIN] Creating forest terrain...");
    }
    
    @Override
    protected void spawnEnemies() {
        System.out.println("[ENEMIES] Spawning forest enemies: Wolves, Bears, and Wild Boars...");
    }
    
    @Override
    protected void placePowerUps() {
        System.out.println("[POWERUPS] Placing forest power-ups...");
    }
}
```

**Lifecycle Inherited From Parent:**
- ✓ Validates for HARD difficulty
- ✓ Builds terrain with grass, trees, and water
- ✓ Spawns forest enemies
- ✓ Places forest power-ups
- ✓ Plays ambient music
- ✓ Starts countdown

---

### CaveLevelFactory

```java
public class CaveLevelFactory extends LevelFactory {
    
    @Override
    protected void createTerrain() {
        System.out.println("[TERRAIN] Creating cave terrain with rocks, stalactites, and lava pools...");
    }
    
    @Override
    protected void spawnEnemies() {
        System.out.println("[ENEMIES] Spawning cave enemies: Giant Spiders, Bats, and Stone Golems...");
    }
    
    @Override
    protected void placePowerUps() {
        System.out.println("[POWERUPS] Placing cave power-ups: Fire Resistance, Night Vision, and Strength Boost...");
    }
}
```

**Lifecycle Inherited From Parent:**
- ✓ Validates level
- ✓ Creates cave terrain
- ✓ Spawns cave enemies
- ✓ Places cave power-ups
- ✓ Plays ambient music
- ✓ Starts countdown

---

### DesertLevelFactory

```java
public class DesertLevelFactory extends LevelFactory {
    
    @Override
    protected void createTerrain() {
        System.out.println("[TERRAIN] Creating desert terrain with sand dunes, cacti, and mirages...");
    }
    
    @Override
    protected void spawnEnemies() {
        System.out.println("[ENEMIES] Spawning desert enemies: Scorpions, Sand Worms, and Mirage Creatures...");
    }
    
    @Override
    protected void placePowerUps() {
        System.out.println("[POWERUPS] Placing desert power-ups: Water Canteen, Heat Resistance, and Sandal Boots...");
    }
}
```

---

### OceanLevelFactory

```java
public class OceanLevelFactory extends LevelFactory {
    
    @Override
    protected void createTerrain() {
        System.out.println("[TERRAIN] Creating ocean terrain with coral reefs, kelp forests...");
    }
    
    @Override
    protected void spawnEnemies() {
        System.out.println("[ENEMIES] Spawning ocean enemies: Sharks, Giant Octopuses, and Electric Eels...");
    }
    
    @Override
    protected void placePowerUps() {
        System.out.println("[POWERUPS] Placing ocean power-ups: Oxygen Bubbles, Trident, and Aqua Shield...");
    }
}
```

---

## Task 4: Client Refactoring

### Before: Type-Aware Client
```java
// OLD APPROACH (Anti-pattern) - Not in this codebase
if (levelType.equals("forest")) {
    new ForestLevelFactory().createLevel();
} else if (levelType.equals("cave")) {
    new CaveLevelFactory().createLevel();
}
// ... more if-else chains
```

### After: Type-Agnostic Client
```java
// NEW APPROACH (Using Template Method) - Current Implementation
LevelFactory forestLevel = new ForestLevelFactory();
forestLevel.loadLevel("HARD");

LevelFactory caveLevel = new CaveLevelFactory();
caveLevel.loadLevel("MEDIUM");

LevelFactory desertLevel = new DesertLevelFactory();
desertLevel.loadLevel("EASY");

LevelFactory oceanLevel = new OceanLevelFactory();
oceanLevel.loadLevel("HARD");
```

### Key Improvements

1. **No Type Checking**: Client doesn't use `instanceof` or type names
2. **Polymorphic Dispatch**: The correct `createTerrain()`, `spawnEnemies()`, etc. are called based on the actual object type
3. **Easier to Extend**: Adding a new level type requires only:
   - Create a new factory class
   - No changes to client code
4. **Testability**: Client code can accept `LevelFactory` interface for dependency injection

---

## Task 5 & 6: SpaceLevelFactory - Extensibility Demonstration

### Implementation

```java
public class SpaceLevelFactory extends LevelFactory {
    
    @Override
    protected void createTerrain() {
        System.out.println("[TERRAIN] Creating space terrain with asteroids, space station, zero gravity...");
    }
    
    @Override
    protected void spawnEnemies() {
        System.out.println("[ENEMIES] Spawning space enemies: Alien and Drone...");
    }
    
    @Override
    protected void placePowerUps() {
        System.out.println("[POWERUPS] Placing space power-ups: Jetpack and Laser Blaster...");
    }
}
```

### Extensibility Achievement

**Key Point**: `SpaceLevelFactory` was added **WITHOUT modifying**:
- ❌ `LevelFactory` abstract base class
- ❌ `ForestLevelFactory`
- ❌ `CaveLevelFactory`
- ❌ `DesertLevelFactory`
- ❌ `OceanLevelFactory`
- ❌ `LevelCreationDemo` (client code)

Only a new file was created: `SpaceLevelFactory.java`

### Inherited Methods (Free of Charge)

`SpaceLevelFactory` automatically inherits and reuses:

```java
// Shared workflow - inherited from LevelFactory
private void validateLevel(String difficulty)     // ✓ Free
private void playMusic()                         // ✓ Free
private void startCountdown()                    // ✓ Free

// Template method - inherited from LevelFactory
public final void loadLevel(String difficulty)   // ✓ Free
```

### Sample Execution

```
--- Space Level (Difficulty: EXTREME) ---
=== Starting Level Creation ===
[VALIDATE] Validating level for difficulty: EXTREME
[TERRAIN] Creating space terrain with asteroids, space station, zero gravity...
[ENEMIES] Spawning space enemies: Alien and Drone...
[POWERUPS] Placing space power-ups: Jetpack and Laser Blaster...
[MUSIC] Playing ambient background music...
[COUNTDOWN] Starting 3... 2... 1... BEGIN!
=== Level Creation Complete ===
```

**Full Lifecycle Runs Without Code Duplication**: All 6 steps execute, but only 3 of them are implemented in `SpaceLevelFactory`. The other 3 are inherited and shared.

---

## Usage Examples

### Example 1: Creating a Forest Level

```java
LevelFactory forest = new ForestLevelFactory();
forest.loadLevel("HARD");
```

**Output:**
```
=== Starting Level Creation ===
[VALIDATE] Validating level for difficulty: HARD
[TERRAIN] Creating forest terrain with grass, trees, and water features...
[ENEMIES] Spawning forest enemies: Wolves, Bears, and Wild Boars...
[POWERUPS] Placing forest power-ups: Health Potions, Speed Boots, and Shields...
[MUSIC] Playing ambient background music...
[COUNTDOWN] Starting 3... 2... 1... BEGIN!
=== Level Creation Complete ===
```

### Example 2: Polymorphic Usage

```java
LevelFactory[] levels = {
    new ForestLevelFactory(),
    new CaveLevelFactory(),
    new DesertLevelFactory(),
    new OceanLevelFactory(),
    new SpaceLevelFactory()
};

for (LevelFactory level : levels) {
    level.loadLevel("MEDIUM");
}
```

The correct subclass implementation is selected at **runtime** without any `instanceof` checks or type casting.

### Example 3: Factory Pattern Integration

```java
// Could be combined with Factory Pattern for factory selection
public class LevelFactoryProvider {
    public static LevelFactory getFactory(String levelType) {
        return switch(levelType) {
            case "FOREST" -> new ForestLevelFactory();
            case "CAVE" -> new CaveLevelFactory();
            case "DESERT" -> new DesertLevelFactory();
            case "OCEAN" -> new OceanLevelFactory();
            case "SPACE" -> new SpaceLevelFactory();
            default -> throw new IllegalArgumentException("Unknown level type");
        };
    }
}

// Usage
LevelFactory level = LevelFactoryProvider.getFactory("SPACE");
level.loadLevel("EXTREME");
```

---

## Design Pattern: Template Method Summary

### Pattern Components

| Component | Role | Example |
|-----------|------|---------|
| **Abstract Template Class** | Defines the algorithm skeleton | `LevelFactory` |
| **Template Method** | Orchestrates the workflow | `loadLevel()` (final) |
| **Concrete Methods** | Shared steps in the workflow | `validateLevel()`, `playMusic()`, `startCountdown()` |
| **Abstract Methods** | Steps overridden by subclasses | `createTerrain()`, `spawnEnemies()`, `placePowerUps()` |
| **Concrete Subclasses** | Implement type-specific behavior | `ForestLevelFactory`, `SpaceLevelFactory`, etc. |

### Benefits

1. **Code Reuse**: Shared logic (validate, music, countdown) is written once in the parent class
2. **Consistency**: All level types follow the exact same lifecycle
3. **Extensibility**: New level types can be added without touching existing code
4. **Flexibility**: Each level type customizes only what's unique to it
5. **Maintainability**: Changes to the shared workflow only need to be made in one place
6. **Testability**: Easy to test each factory in isolation

### When to Use Template Method Pattern

✓ When you have a process with multiple steps that should always execute in the same order
✓ When the steps are partially common and partially type-specific
✓ When you want to prevent subclasses from altering the overall algorithm structure
✓ When you want to enforce a consistent workflow across multiple implementations

### Common Pitfalls to Avoid

❌ Making the template method non-final (allows subclasses to break the workflow)
❌ Making too many steps abstract (reduces code reuse)
❌ Making too few steps abstract (reduces extensibility)
❌ Mixing template method pattern with if-else chains (defeats the purpose)

---

## Comparison: Before vs. After

### Before (If-Else Anti-pattern)
```java
String levelType = "forest";
if (levelType.equals("forest")) {
    System.out.println("[VALIDATE] Validating...");
    System.out.println("[TERRAIN] Forest terrain...");
    System.out.println("[ENEMIES] Forest enemies...");
    System.out.println("[POWERUPS] Forest power-ups...");
    System.out.println("[MUSIC] Playing music...");
    System.out.println("[COUNTDOWN] Starting countdown...");
} else if (levelType.equals("cave")) {
    System.out.println("[VALIDATE] Validating...");
    System.out.println("[TERRAIN] Cave terrain...");
    System.out.println("[ENEMIES] Cave enemies...");
    System.out.println("[POWERUPS] Cave power-ups...");
    System.out.println("[MUSIC] Playing music...");
    System.out.println("[COUNTDOWN] Starting countdown...");
}
// ... more if-else chains for each level type
// Problems: Code duplication, hard to extend, violates OCP
```

### After (Template Method Pattern)
```java
LevelFactory forest = new ForestLevelFactory();
forest.loadLevel("HARD");

LevelFactory space = new SpaceLevelFactory();
space.loadLevel("EXTREME");

// Advantages: No duplication, easy to extend, SOLID compliant
```

---

## Files in This Implementation

```
src/FactoryMethod/
├── LevelFactory.java              [Abstract base class with template method]
├── ForestLevelFactory.java        [Concrete: Forest level type]
├── CaveLevelFactory.java          [Concrete: Cave level type]
├── DesertLevelFactory.java        [Concrete: Desert level type]
├── OceanLevelFactory.java         [Concrete: Ocean level type]
├── SpaceLevelFactory.java         [Concrete: Space level type - NEW!]
└── LevelCreationDemo.java         [Client code demonstrating all factories]
```

---

## Execution Flow Diagram

```
Client Code
    │
    ├─→ LevelFactory reference = new ForestLevelFactory()
    │
    └─→ reference.loadLevel("HARD")
           │
           ├─→ validateLevel("HARD")           [LevelFactory - shared]
           │
           ├─→ createTerrain()                 [ForestLevelFactory - overridden]
           │   └─→ "Creating forest terrain..."
           │
           ├─→ spawnEnemies()                  [ForestLevelFactory - overridden]
           │   └─→ "Spawning forest enemies..."
           │
           ├─→ placePowerUps()                 [ForestLevelFactory - overridden]
           │   └─→ "Placing forest power-ups..."
           │
           ├─→ playMusic()                     [LevelFactory - shared]
           │
           └─→ startCountdown()                [LevelFactory - shared]
```

---

## Conclusion

This implementation demonstrates the **Template Method Pattern** in action:

1. ✅ **Task 1**: Analyzed the shared workflow (validate, music, countdown) vs. type-specific steps (terrain, enemies, powerups) with **zero if-else chains** and full **SOLID compliance**

2. ✅ **Task 2**: Designed an abstract `LevelFactory` base class with a concrete `loadLevel()` template method and three abstract type-specific methods

3. ✅ **Task 3**: Created concrete factories (`ForestLevelFactory`, `CaveLevelFactory`, `DesertLevelFactory`, `OceanLevelFactory`) that only implement type-specific behavior

4. ✅ **Task 4**: Refactored the client to work with the abstract `LevelFactory` type without knowing concrete implementations

5. ✅ **Task 5**: Added `SpaceLevelFactory` demonstrating extensibility without modifying existing code

6. ✅ **Task 6**: Proved that `SpaceLevelFactory` inherits `validate()`, `playMusic()`, and `startCountdown()` for free, running the full lifecycle without code duplication

The pattern is clean, maintainable, extensible, and fully adheres to SOLID principles.

