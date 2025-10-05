public class Main {
    public static void main(String[] args) {
        NotificationType error = new ErrorNotification(new Email());
        error.notify("System crashed!");

        NotificationType warning = new WarningNotification(new Sms());
        warning.notify("Battery is low!");

        NotificationType information = new InformationNotification(new Sms());
        information.notify("Update your system!");
    }
}