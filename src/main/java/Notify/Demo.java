package Notify;

import java.sql.SQLOutput;
import java.util.List;
import java.util.Optional;


public class Demo {
    public static void main(String[] args) {
        NotificationManager<Notification> notificationManager = new NotificationManager<>();
        notificationManager.add(new EmailNotification("Ivan.mail@mail.com", "Notification1"));
        notificationManager.add(new EmailNotification("Ivan.mail@mail.com", "Notification2"));
        notificationManager.add(new SmsNotification("9187805794", "Notification3" ));
        notificationManager.add(new SmsNotification("9187805794", "Notification4" ));
        EmailNotification emailNotification = new EmailNotification("mail", "notify");
        notificationManager.add(emailNotification);

        try{
            notificationManager.add(emailNotification);
        }
        catch (DuplicateExeption d){
            System.out.println(d.getMessage());
        }
        List<Notification> highPriority = notificationManager.get(Priority.HIGH);
        System.out.println(notificationManager.get(Priority.HIGH));
        for (Notification notification : highPriority) {
            System.out.println(notification);
        }

        Optional<Notification> notificationFound = notificationManager.find(3);

        notificationManager.find(2).get().sendWithLogging();

        notificationManager.SendALl();

    }
}

