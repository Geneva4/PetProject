package dto.userDto;

import lombok.*;
import lombok.experimental.Accessors;

@Getter
@Setter // <-- Вот она, родимая, сделает тебе сеттеры для всех полей (например, setId(), setUsername())
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
public class User {
    private Long id;
    private String username;
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String phone;
    private Integer userStatus;
}
