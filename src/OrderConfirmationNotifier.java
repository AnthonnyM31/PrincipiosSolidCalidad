// envia la confirmacion del pedido
public class OrderConfirmationNotifier {
    private final NotificationService notifications;

    public OrderConfirmationNotifier(NotificationService notifications) {
        this.notifications = notifications;
    }
    public void notifyConfirmation(Order order) {
        notifications.sendEmail("Order confirmed: " + order.getId());
    }
}
