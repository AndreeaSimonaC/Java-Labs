package advanced;
//clasa care ruleaza intr-un thread separat pentru a monitoriza starea jocului, 
// afiseaza starea maze-ului la intervale regulate, si opreste jocul daca se depaseste un anumit timp
public class ManagerThread implements Runnable {

    private final GameController controller;

    private final long startTime;

    private final int timeLimitSeconds;

    public ManagerThread(GameController controller, int timeLimitSeconds) {
        this.controller = controller;
        this.timeLimitSeconds = timeLimitSeconds;
        startTime = System.currentTimeMillis();
    }

    @Override
    public void run() {
        while (!controller.isGameOver()) {
            long elapsedSeconds = (System.currentTimeMillis() - startTime) / 1000;

            System.out.println("Running time: " + elapsedSeconds + " seconds");
            controller.printState();
            if (elapsedSeconds >= timeLimitSeconds) {
                controller.endGame("Time limit exceeded!");
                return;
            }
            try { Thread.sleep(2000); } catch (InterruptedException ignored) { }
        }
    }
}