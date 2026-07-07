package scheduler;
import java.util.*;
import model.Process;
    public class Scheduler {

        private ArrayList<Process> processList;

        public Scheduler() {
            processList = new ArrayList<>();
        }
        public void addProcess(Process process) {

            processList.add(process);

            System.out.println("Process added successfully.");

        }
        public void displayProcesses() {

            if (processList.isEmpty()) {
                System.out.println("No processes available.");
                return;
            }

            for (Process p : processList) {
                p.display();
                System.out.println("--------------------------");
            }
        }
    }

