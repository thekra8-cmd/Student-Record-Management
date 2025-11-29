package studentrecordsystem;

public class AutoSaveTask implements Runnable {

    private StudentManager manager;
    private FileHandler fileHandler;
    private boolean running = true;

    public AutoSaveTask(StudentManager manager, FileHandler fileHandler) {
        this.manager = manager;
        this.fileHandler = fileHandler;
    }

    @Override
    public void run() {
        while (running) {
            try {
                Thread.sleep(60000); 
                fileHandler.saveToFile(manager, "students.csv");
                System.out.println("\n[AutoSave] Data auto-saved!");
            } catch (Exception e) {
                System.out.println("[AutoSave Error] " + e.getMessage());
            }
        }
    }

    public void stop() {
        running = false;
    }
}

