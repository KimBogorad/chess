package com.chess.pieces;

import java.util.List;
import java.util.ArrayList;
import com.chess.enums.*;
import com.chess.board.Position;
import com.chess.board.Ray;

public class Queen extends GamePiece {
    public Queen(PieceColor color, Position position) {
        super(color, position, PieceType.QUEEN);
    }

    // @Override
    // public List<List<Position>> getMoveRays() {
    //     List<List<Position>> allRays = new ArrayList<>();

    //     // Rook-like moves
    //     allRays.add(generateRay(1, 0));   // Down
    //     allRays.add(generateRay(-1, 0));  // Up
    //     allRays.add(generateRay(0, 1));   // Right
    //     allRays.add(generateRay(0, -1));  // Left

    //     // Bishop-like moves
    //     allRays.add(generateRay(1, 1));   // Down-Right
    //     allRays.add(generateRay(1, -1));  // Down-Left
    //     allRays.add(generateRay(-1, 1));  // Up-Right
    //     allRays.add(generateRay(-1, -1)); // Up-Left

    //     return allRays;
    // }

    @Override
    public List<Ray> getRays() {
        List<Ray> rays = new ArrayList<>();

        // Rook-like moves
        rays.add(generateRay(1, 0));   // Down
        rays.add(generateRay(-1, 0));  // Up
        rays.add(generateRay(0, 1));   // Right
        rays.add(generateRay(0, -1));  // Left

        // Bishop-like moves
        rays.add(generateRay(1, 1));   // Down-Right
        rays.add(generateRay(1, -1));  // Down-Left
        rays.add(generateRay(-1, 1));  // Up-Right
        rays.add(generateRay(-1, -1)); // Up-Left

        return rays;
    }
}