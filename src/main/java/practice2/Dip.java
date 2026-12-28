package practice2;

public class Dip {

}

interface Sendable {
    void send(String message);
}

class NotificationService {
    private Sendable sender;

    public NotificationService(Sendable sender) {
        this.sender = sender;
    }

    public void sendNotification(String message) {
        sender.send(message);
    }
}

class EmailSender implements Sendable {

    @Override
    public void send(String message) {
        System.out.println("Отправка email: " + message);
    }
}
