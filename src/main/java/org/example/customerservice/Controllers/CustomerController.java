package org.example.customerservice.Controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/customers")
public class CustomerController {
    @GetMapping
    public ResponseEntity<?> getCustomers() {
        return ResponseEntity.ok()
                .header("X-Version", "1.0")
                .body("all customers");
    }
}
