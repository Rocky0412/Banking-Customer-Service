package org.example.customerservice.ResponseDTO;

import lombok.*;
import org.example.customerservice.Enums.KycStatus;
import org.springframework.stereotype.Component;

@Component
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode
@Getter
@Setter
public class CustomerResponseDTO {
    private String firstName;
    private String lastName;
    private String email;
    private KycStatus kycStatus;
    private String phoneNumber;
    private String address;
    private String externalId;

}
