package org.example.lab_8_oopad.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SquareRequest {
    @NotNull(message = "Длина стороны обязательна")
    @Positive(message = "Длина стороны должна быть положительной")
    private Double lenOfSide;

    @NotBlank(message = "Поле цвета обязательно")
    @Pattern(regexp = "^#([A-Fa-f0-9]{6}|[A-Fa-f0-9]{3})$",
            message = "Цвет должен быть в HEX формате (#FFF или #FFFFFF)")
    private String colorOfSquare;

    @NotBlank(message = "Поле цвета обязательно")
    @Pattern(regexp = "^#([A-Fa-f0-9]{6}|[A-Fa-f0-9]{3})$",
            message = "Цвет должен быть в HEX формате (#FFF или #FFFFFF)")
    private String colorOfSide;
}
