package uz.pdp.miniCRM.backend.dto;

import lombok.Builder;

@Builder
public record LoginDTO(String username, String email, String password)  implements BaseDTO {
}
