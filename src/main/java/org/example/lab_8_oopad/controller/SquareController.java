package org.example.lab_8_oopad.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.lab_8_oopad.model.dto.Square;
import org.example.lab_8_oopad.model.dto.request.SquareRequest;
import org.example.lab_8_oopad.model.dto.response.SquareResponse;
import org.example.lab_8_oopad.service.inter.SquareService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/api/squares")
@RequiredArgsConstructor
public class SquareController {

    private final SquareService squareService;

    @PostMapping("/add")
    public ResponseEntity<SquareResponse> createSquare(
            @Valid @RequestBody SquareRequest request) {
        SquareResponse response = squareService.createSquare(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/get")
    public ResponseEntity<List<SquareResponse>> getAllSquares() {
        List<SquareResponse> squares = squareService.getAllSquares();
        return ResponseEntity.ok(squares);
    }

    @PostMapping("/save")
    public ResponseEntity<String> saveToFile() {
        squareService.saveAllSquaresToFile();
        return ResponseEntity.ok("Квадраты сохранены в файл squares.txt");
    }

    @PostMapping("/load")
    public ResponseEntity<List<Square>> loadFromFile() {
        List<Square> squares = squareService.loadSquaresFromFile();
        return ResponseEntity.ok(squares);
    }
}