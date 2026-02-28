package dto.userDto;

import lombok.*;

@Data
@NoArgsConstructor // Обязательно нужен пустой конструктор для десериализации (Jackson/Gson)
@AllArgsConstructor
@Getter
public class UserResponse {
    private Integer code;
    private String type;
    private String message;
}
