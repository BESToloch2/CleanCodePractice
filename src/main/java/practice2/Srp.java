package practice2;

public class Srp {
}

class OrderProcesser {
    public void processOrder() {
        System.out.println("Обрабатываем заказ...");
    }
}

class EmailConfirmationSender {
    public void sendEmailConfirmation() {
        System.out.println("Отправляем письмо клиенту...");
    }
}

class InvoiceGenerator {
    public void generateInvoice() {
        System.out.println("Генерируем счет...");
    }
}

class Order {
    public void processOrder() {
        System.out.println("Обрабатываем заказ...");
    }

    public void sendEmailConfirmation() {
        System.out.println("Отправляем письмо клиенту...");
    }

    public void generateInvoice() {
        System.out.println("Генерируем счет...");
    }
}
