package com.chess.pieces;

import java.util.List;
import java.util.ArrayList;
import com.chess.enums.*;
import com.chess.board.Position;
import com.chess.board.Ray;

public class Pawn extends GamePiece {

    public Pawn(PieceColor color, Position position) {
        super(color, position, PieceType.PAWN);
    }

    @Override 
    public List<Ray> getRays() {
        List<Ray> allRays = new ArrayList<>();
        allRays.addAll(getWalkRays());
        allRays.addAll(getCaptureRays());
        return allRays;
    }
    
    @Override
    public List<Ray> getWalkRays() {
        int direction = (color == PieceColor.WHITE) ? -1 : 1; 
        List<Ray> walkRays = new ArrayList<>();
        List<Position> forwardRay = new ArrayList<>();

        int nextRow = position.row() + direction;
        int col = position.col();

        if (nextRow >= 0 && nextRow < 8) {
            forwardRay.add(new Position(nextRow, col)); // first step
            int doubleStepRow = nextRow + direction;
            if (!hasMoved && doubleStepRow >= 0 && doubleStepRow < 8) {
                forwardRay.add(new Position(doubleStepRow, col)); // second step
            }
        }
        Ray ray = new Ray(forwardRay, true, false);
        walkRays.add(ray);
        return walkRays;
    }

    @Override
    public List<Ray> getCaptureRays() {
        int direction = (color == PieceColor.WHITE) ? -1 : 1; // White moves up, Black moves down
        List<Ray> captureRays = new ArrayList<>();
        captureRays.add(generateMove(direction, 1, false, true));  // Diagonal right: capture-only
        captureRays.add(generateMove(direction, -1, false, true)); // Diagonal left: capture-only

        return captureRays;
    }
}