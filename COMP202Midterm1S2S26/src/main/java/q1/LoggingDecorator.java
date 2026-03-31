package q1;

public class LoggingDecorator extends NotifierDecorator {

    public LoggingDecorator(Notifier notifier) {
        super(notifier);
    }

    @Override
    public void send(String message) {
        // TODO:
        notifier.send("Log:" + notifier);
        // 1. Log the message BEFORE sending
        // 2. Call parent behavior
    }
}
