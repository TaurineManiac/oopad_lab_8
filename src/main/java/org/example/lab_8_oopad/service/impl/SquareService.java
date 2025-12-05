package org.example.lab_8_oopad.service.impl;

import org.example.lab_8_oopad.model.dto.Square;
import org.example.lab_8_oopad.model.dto.request.SquareRequest;
import org.example.lab_8_oopad.model.dto.response.SquareResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

@Service
public class SquareService implements org.example.lab_8_oopad.service.inter.SquareService {
    List<Square> squares = new ArrayList<>();

    @Value("${square.file-path:square.txt}")
    private String filePath;

    @Override
    public SquareResponse createSquare(SquareRequest request) {
        Square square = new Square();
        square.setColorOfSquare(request.getColorOfSquare());
        square.setColorOfSide(request.getColorOfSide());
        square.setLenOfSide(request.getLenOfSide());

        squares.add(square);

        return SquareResponse.builder()
                .success(true)
                .message("Square created successfully")
                .area(square.calculateArea())
                .perimeter(square.calculatePerimeter())
                .colorOfSquare(square.getColorOfSquare())
                .colorOfSide(square.getColorOfSide())
                .lenOfSide(square.getLenOfSide())
                .build();
    }

    @Override
    public List<SquareResponse> getAllSquares() {
        List<SquareResponse> squaresResponse = new ArrayList<>();

        for(Square square : squares){
            SquareResponse squareResponse = SquareResponse.builder()
                    .success(true)
                    .message("Square")
                    .colorOfSquare(square.getColorOfSquare())
                    .colorOfSide(square.getColorOfSide())
                    .lenOfSide(square.getLenOfSide())
                    .perimeter(square.calculatePerimeter())
                    .area(square.calculateArea())
                    .build();
            squaresResponse.add(squareResponse);
        }
        return squaresResponse;
    }

    @Override
    public void saveAllSquaresToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (Square square : squares) {
                String line = String.format("%s|%s|%s",
                        square.getLenOfSide(),
                        square.getColorOfSquare(),
                        square.getColorOfSide());
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            throw new RuntimeException("Ошибка сохранения в файл: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Square> loadSquaresFromFile() {
        List<Square> loadedSquares = new ArrayList<>();

        File file = new File(filePath);
        if (!file.exists()) {
            return loadedSquares;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|");
                if (parts.length == 3) {
                    Square square = new Square();
                    square.setLenOfSide(Double.parseDouble(parts[0]));
                    square.setColorOfSquare(parts[1]);
                    square.setColorOfSide(parts[2]);
                    loadedSquares.add(square);
                }
            }

            squares.clear();
            squares.addAll(loadedSquares);

        } catch (IOException e) {
            throw new RuntimeException("Ошибка загрузки из файла: " + e.getMessage(), e);
        }

        return loadedSquares;
    }
}
