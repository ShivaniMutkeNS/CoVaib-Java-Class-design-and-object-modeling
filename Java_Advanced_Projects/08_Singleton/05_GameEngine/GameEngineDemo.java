public class GameEngineDemo {
    public static void main(String[] args) {
        GameEngine engine = GameEngine.getInstance();
        engine.start();
        for (int i = 0; i < 3; i++) engine.update();
        System.out.println("Running? " + engine.isRunning() + ", tick=" + engine.getTick());
        engine.stop();
        System.out.println("Stopped. Running? " + engine.isRunning());
    }
}
