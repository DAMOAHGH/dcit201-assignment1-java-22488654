// Name: Damoah Ebenezer | Student ID: 22488654 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        String longNotice = "Notice to all level 100 students: the Programming I lab examination will "
                + "take place in the computer laboratory next week. Bring your student ID card, "
                + "arrive early, and note that phones are not allowed in the laboratory.";
        System.out.println("The long SMS has " + longNotice.length() + " characters.");

        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0200123456", "Reminder: DCIT 201 lab is today."));
        service.add(new SmsNotification("0244567890", longNotice));
        service.add(new SmsNotification("024456789", "Nine digits only."));
        service.add(new EmailNotification("registry@ug.edu.gh", "Your course registration is confirmed."));
        service.add(new EmailNotification("registry@ugedugh", "No dot after the at sign."));
        service.add(new PushNotification("tok_aB3dE6gH9jK2", "Your timetable has changed."));
        service.add(new PushNotification("abc_aB3dE6gH9jK2", "Wrong prefix."));

        System.out.println();
        double total = service.sendAll();
        System.out.println("Total cost: GHS " + String.format("%.2f", total));

        System.out.println();
        service.scheduleAll("2026-12-28 09:30");
    }
}
