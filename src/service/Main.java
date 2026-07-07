package service;
import model.Process;
import scheduler.Scheduler;
public class Main {
    static void main(String[] args) {
        Scheduler scheduler = new Scheduler();
        Process p1 = new Process(1, "Chrome", 0, 5, 2);

        Process p2 = new Process(2, "VS Code", 1, 3, 1);

        Process p3 = new Process(3, "Spotify", 2, 6, 3);
        scheduler.addProcess(p1);
        scheduler.addProcess(p2);
        scheduler.addProcess(p3);

        scheduler.displayProcesses();
    }
}
