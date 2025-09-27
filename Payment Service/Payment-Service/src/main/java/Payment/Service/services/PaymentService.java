package Payment.Service.services;

import Payment.Service.dto.PaymentRequest;
import Payment.Service.entity.Payment;
import Payment.Service.feign.OrderClient;
import Payment.Service.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class PaymentService {

    private final PaymentRepository repository;
    private final OrderClient orderClient;

    public PaymentService(PaymentRepository repository, OrderClient orderClient) {
        this.repository = repository;
        this.orderClient = orderClient;
    }

    public Payment makePayment(PaymentRequest request, String username) {
        try {
            // Fetch order details from Order Service
            var order = (Map<?, ?>) orderClient.getOrderById(request.getOrderId());

            if (order == null || !"CONFIRMED".equals(order.get("status"))) {
                throw new RuntimeException("Invalid order or order not confirmed");
            }

            double amount = Double.parseDouble(order.get("totalPrice").toString());

            Payment payment = new Payment();
            payment.setOrderId(request.getOrderId());
            payment.setAmount(amount);
            payment.setPaymentMethod(request.getPaymentMethod());
            payment.setUsername(username);
            payment.setStatus("SUCCESS");

            return repository.save(payment);
        } catch (Exception e) {
            Payment payment = new Payment();
            payment.setOrderId(request.getOrderId());
            payment.setAmount(0);
            payment.setPaymentMethod(request.getPaymentMethod());
            payment.setUsername(username);
            payment.setStatus("FAILED");
            return repository.save(payment);
        }
    }

    public List<Payment> getPayments(String username) {
        return repository.findByUsername(username);
    }
}
