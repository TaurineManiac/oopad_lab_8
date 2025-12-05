package org.example.lab_8_oopad.service.inter;

import org.example.lab_8_oopad.model.dto.Square;
import org.example.lab_8_oopad.model.dto.request.SquareRequest;
import org.example.lab_8_oopad.model.dto.response.SquareResponse;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface SquareService {
    public SquareResponse createSquare(SquareRequest request);
    public List<SquareResponse> getAllSquares();
    public void saveAllSquaresToFile();
    public List<Square> loadSquaresFromFile();
}
