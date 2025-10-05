// Implementor: defines how the notification is delivered
interface DeliveryMethod {
    void deliver();
}

// Concrete Implementor 1: Email delivery method
class Email implements DeliveryMethod {
    @Override
    public void deliver() {
        System.out.println("Delivered by email");
    }
}

// Concrete Implementor 2: SMS delivery method
class Sms implements DeliveryMethod {
    @Override
    public void deliver() {
        System.out.println("Delivered by sms");
    }
}

// Abstraction: defines what a notification is and holds a reference to a delivery method
abstract class NotificationType {
    protected DeliveryMethod deliveryMethod;

    // Bridge: connect abstraction with implementor
    protected NotificationType(DeliveryMethod deliveryMethod) {
        this.deliveryMethod = deliveryMethod;
    }

    abstract void notify(String message);
}

// Refined Abstraction 1: Error notification
class ErrorNotification extends NotificationType {
    public ErrorNotification(DeliveryMethod deliveryMethod) {
        super(deliveryMethod);
    }

    @Override
    public void notify(String message) {
        System.out.println("[ERROR]\n" + message);
        deliveryMethod.deliver();
    }
}

// Refined Abstraction 2: Warning notification
class WarningNotification extends NotificationType {
    public WarningNotification(DeliveryMethod deliveryMethod) {
        super(deliveryMethod);
    }

    @Override
    public void notify(String message) {
        System.out.println("[WARNING]\n" + message);
        deliveryMethod.deliver();
    }
}

// Refined Abstraction 3: Information notification
class InformationNotification extends NotificationType {
    public InformationNotification(DeliveryMethod deliveryMethod) {
        super(deliveryMethod);
    }

    @Override
    public void notify(String message) {
        System.out.println("[INFORMATION]\n" + message);
        deliveryMethod.deliver();
    }
}