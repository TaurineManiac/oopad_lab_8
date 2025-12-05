package org.example.lab_8_oopad.model.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SquareResponse {
    private String message;
    private boolean success;
    private String colorOfSide;
    private String colorOfSquare;
    private Double lenOfSide;
    private double area;
    private double perimeter;
}
