package org.example.customerservice.Models;

import jakarta.persistence.*;
import lombok.*;
import org.example.customerservice.Enums.KycStatus;

import java.io.Serializable;
import java.time.Instant;

@EqualsAndHashCode(callSuper = true)
@Entity
@Table(
        name = "customers"
)
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Customers extends BaseModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(nullable = false)
    private String firstName;
    @Column(nullable = false)
    private String lastName;
    @Column(nullable = false, unique = true)
    private String email;
    @Enumerated(EnumType.STRING)
    private KycStatus kycStatus;
    @Column(nullable = false)
    private String phoneNumber;
    private String address;
    private boolean active;
    @Column(nullable = false, unique = true)
    private String external_id;
    @Column(nullable = false)
    private Integer version; // Optimistic concurrent
    @Column(nullable = false)
    private String Fingerprint;

}
