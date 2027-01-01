package com.chess.pieces;

import java.util.List;
import java.util.ArrayList;
import com.chess.enums.*;
import com.chess.board.Position;
import com.chess.board.Ray;

public class Bishop extends GamePiece {
    public Bishop(PieceColor color, Position position) {
        super(color, position, PieceType.BISHOP);
    }

    // @Override
    // public List<List<Position>> getMoveRays() {
    //     List<List<Position>> allRays = new ArrayList<>();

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

        // Bishop-like moves
        rays.add(generateRay(1, 1));   // Down-Right
        rays.add(generateRay(1, -1));           // Down-Left
        rays.add(generateRay(-1, 1));           // Up-Right
        rays.add(generateRay(-1, -1));                   // Up-Left

        return rays;
    }
}