package advanced;

import java.util.List;
import java.util.Scanner;
//diferenta fata de homework: 
// am eliminat serializable pt ca nu avem save/load maze state in aceasta versiune, doar generare si reset
public class CommandListener implements Runnable {

    private final Bunny bunny;

    private final List<Robot> robots;

    private final GameController controller;

    public CommandListener(Bunny bunny,  List<Robot> robots, GameController controller) {
        this.bunny = bunny;
        this.robots = robots;
        this.controller = controller;
    }
    @Override
    public void run() {
        Scanner scanner = new Scanner(System.in);
        while (!controller.isGameOver()) {
            String command = scanner.nextLine();
            switch (command) {
                case "bunny slow":
                    bunny.setSpeed(800);
                    System.out.println("Bunny slowed down");
                    break;
                case "bunny fast":
                    bunny.setSpeed(100);
                    System.out.println("Bunny sped up");
                    break;
                case "bunny stop":
                    bunny.pauseEntity();
                    System.out.println("Bunny paused");
                    break;
                case "bunny resume":
                    bunny.resumeEntity();
                    System.out.println("Bunny resumed");
                    break;
                case "robots slow":
                    for (Robot r : robots) r.setSpeed(900);
                    System.out.println("Robots slowed down");
                    break;
                case "robots fast":
                    for (Robot r : robots) r.setSpeed(100);
                    System.out.println("Robots sped up");
                    break;
                case "robots stop":
                    for (Robot r : robots) r.pauseEntity();
                    System.out.println("Robots paused");
                    break;
                case "robots resume":
                    for (Robot r : robots) r.resumeEntity();
                    System.out.println("Robots resumed");
                    break;
                case "status":
                    controller.printState();
                    break;
                default:
                    System.out.println("Unknown command");
            }
        }
    }
}