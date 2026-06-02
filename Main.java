public class Main {
    public static void main(String[] args) {
        EventManager manager = new EventManager();
        boolean running = true;
        while (running) {
            running = manager.addEvent();
        }
        manager.printAllEvents();
    }
}