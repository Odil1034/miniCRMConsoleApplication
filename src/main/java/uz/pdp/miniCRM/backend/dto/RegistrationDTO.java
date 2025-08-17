package uz.pdp.miniCRM.backend.dto;

import lombok.Builder;
import uz.pdp.miniCRM.backend.service.BaseService;

@Builder
public record RegistrationDTO(
        String firstName,
        String lastName,
        String username,
        String password,
        String email,
        String gender,
        String phoneNumber,
        String birthDay) // yyyy-MM-dd
        implements BaseDTO {
}
