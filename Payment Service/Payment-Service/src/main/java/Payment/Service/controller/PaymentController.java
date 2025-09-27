package Payment.Service.controller;

import Payment.Service.dto.PaymentRequest;
import Payment.Service.entity.Payment;
import Payment.Service.services.PaymentService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.ws.rs.PathParam;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    @PostMapping("/makePayment")
    public Payment makePayment(@RequestBody PaymentRequest request, HttpServletRequest httpRequest) {
        String username = (String) httpRequest.getAttribute("username");
        return service.makePayment(request, username);
    }

    @GetMapping("/Username")
    public List<Payment> getUserPayments(@PathParam("Username") String Username) {
      //  String username = (String) httpRequest.getAttribute("username");
       // return service.getPayments(username);
        return null;
    }
}