package model;

public class Process {


    private int processId;
    private String processName;
    private int arrivalTime;
    private int burstTime;
    private int priority;
    private int waitingTime;
    private int turnaroundTime;
    private int completionTime;

    public int getProcessId() {
        return processId;
    }

    public int getCompletionTime() {
        return completionTime;
    }

    public void setCompletionTime(int completionTime) {
        this.completionTime = completionTime;
    }

    public int getTurnaroundTime() {
        return turnaroundTime;
    }

    public void setTurnaroundTime(int turnaroundTime) {
        this.turnaroundTime = turnaroundTime;
    }

    public int getWaitingTime() {
        return waitingTime;
    }

    public void setWaitingTime(int waitingTime) {
        this.waitingTime = waitingTime;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public int getBurstTime() {
        return burstTime;
    }

    public void setBurstTime(int burstTime) {
        this.burstTime = burstTime;
    }

    public String getProcessName() {
        return processName;
    }

    public void setProcessName(String processName) {
        this.processName = processName;
    }

    public int getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(int arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public void setProcessId(int processId) {
        this.processId = processId;
    }

    public Process(int processId, String processName,
                   int arrivalTime,
                   int burstTime,
                   int priority) {

        this.processId = processId;
        this.processName = processName;
        this.arrivalTime = arrivalTime;
        this.burstTime = burstTime;
        this.priority = priority;

    }
        public void display () {
            System.out.println("Process ID      : " + processId);
            System.out.println("Process Name    : " + processName);
            System.out.println("Arrival Time    : " + arrivalTime);
            System.out.println("Burst Time      : " + burstTime);
            System.out.println("Priority        : " + priority);
            System.out.println("Waiting Time    : " + waitingTime);
            System.out.println("Turnaround Time : " + turnaroundTime);
            System.out.println("Completion Time : " + completionTime);
        }
    }


