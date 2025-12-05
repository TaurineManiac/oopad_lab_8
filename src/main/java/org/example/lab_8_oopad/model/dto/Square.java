package org.example.lab_8_oopad.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Square {
    private Double lenOfSide;
    private String colorOfSide;
    private String colorOfSquare;

    public double calculateArea(){
        return lenOfSide * lenOfSide;
    }
    public double calculatePerimeter(){
        return lenOfSide *4;
    }
}
