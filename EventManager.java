import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EventManager {
    private List<Event> events = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    public boolean addEvent() {
        System.out.print("Nhập tên sự kiện (hoặc 'exit' để thoát): ");
        String name = scanner.nextLine().trim();

        if (name.equalsIgnoreCase("exit")) return false;

        if (name.isEmpty()) {
            System.out.println("Can not enter empty string");
            return true;
        }

        LocalDateTime start = readDateTime("Nhập thời gian bắt đầu (dd-MM-yyyy HH:mm): ");
        LocalDateTime end = readDateTime("Nhập thời gian kết thúc (dd-MM-yyyy HH:mm): ");
        events.add(new Event(name, start, end));
        return true;
    }

    public void printAllEvents() {
        System.out.println("Danh sách sự kiện:");
        events.forEach(System.out::println);
    }

    private LocalDateTime readDateTime(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return LocalDateTime.parse(input, FORMATTER);
            } catch (DateTimeParseException e) {
                System.out.println("Enter not valid date");
            }
        }
    }
}