// Simple Singleton Game Engine managing shared state
public final class GameEngine {
    private static final GameEngine INSTANCE = new GameEngine();

    private int tick;
    private boolean running;

    private GameEngine() {}

    public static GameEngine getInstance() { return INSTANCE; }

    public synchronized void start() { running = true; tick = 0; }
    public synchronized void stop() { running = false; }
    public synchronized void update() { if (running) tick++; }
    public synchronized int getTick() { return tick; }
    public synchronized boolean isRunning() { return running; }
}
