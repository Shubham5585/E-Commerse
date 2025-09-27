package user_service.user_service.dto;


import lombok.*;
import user_service.user_service.Entity.Role;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDto {
    private Long id;
    private String name;
    private String email;
    private Role role;
    private Instant createdAt;
}
