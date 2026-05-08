package homework;
//clasa care ruleaza in paralel cu thread-urile iepurelui si robotilor,
// monitorizeaza timpul de joc, afiseaza starea curenta a maze-ului la intervale regulate,
// si verifica daca s-a depasit limita de timp pentru a incheia jocul
//este un thread daemon, deci se va opri automat cand celelalte thread-uri se opresc
//managerul este responsabil pentru a se asigura ca jocul nu ruleaza la nesfarsit,
// si pentru a oferi feedback vizual despre starea jocului la intervale regulate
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