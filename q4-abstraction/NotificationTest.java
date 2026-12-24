// Name: KUPUALOR RAPHAEL DELALI | Student ID: 22491242 | Question: Q4 (Abstraction)

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longSms = "A".repeat(175); // Triggers 2 SMS segments (GHS 0.10)
        service.add(new SmsNotification("0241112233", "Exam timetable is out."));
        service.add(new SmsNotification("0551112233", longSms));
        service.add(new EmailNotification("student@ug.edu.gh", "Welcome to DCIT 201!"));
        service.add(new PushNotification("tok_device_98765", "New lecture slides uploaded."));
        service.add(new EmailNotification("invalid-email", "Should fail validation."));

        double total = service.sendAll();
        System.out.printf("Total Cost: GHS %.2f%n", total);
        service.scheduleAll("2026-12-24 09:00");
    }
}