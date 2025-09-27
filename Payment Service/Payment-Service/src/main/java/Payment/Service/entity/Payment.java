package Payment.Service.entity;

import jakarta.persistence.*;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "payments")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long orderId;

    private double amount;

    private String paymentMethod; // e.g., CARD, UPI, NETBANKING

    private String status; // SUCCESS, FAILED

    private String username; // From JWT
}