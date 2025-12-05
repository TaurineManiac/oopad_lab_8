package org.example.lab_8_oopad.model.dto.response;

import lombok.*;

import java.util.List;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ErrorResponse {
    private String message;
    private boolean success;
    private List<String> errors;
}
