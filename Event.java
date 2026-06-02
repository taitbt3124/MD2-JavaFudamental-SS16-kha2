import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Event {
    private String name;
    private LocalDateTime startDate;
    private LocalDateTime endDate;

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    public Event(String name, LocalDateTime startDate, LocalDateTime endDate) {
        this.name = name;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public String getStatus() {
        LocalDateTime now = LocalDateTime.now();
        if (now.isBefore(startDate)) return "Sắp tới";
        else if (now.isAfter(endDate)) return "Đã qua";
        else return "Đang diễn ra";
    }

    @Override
    public String toString() {
        return "Event{name='" + name + "'"
                + ", startDate=" + startDate.format(FORMATTER)
                + ", endDate=" + endDate.format(FORMATTER) + "}";
    }
}