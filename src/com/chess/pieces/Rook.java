package com.chess.pieces;

import java.util.ArrayList;
import java.util.List;
import com.chess.enums.*;
import com.chess.board.Position;
import com.chess.board.Ray;

public class Rook extends GamePiece {

    public Rook(PieceColor color, Position position) {
        super(color, position, PieceType.ROOK);
    }

    // @Override
    // public List<List<Position>> getMoveRays() {
    //     List<List<Position>> allRays = new ArrayList<>();

    //     allRays.add(generateRay(1,0));
    //     allRays.add(generateRay(-1,0));
    //     allRays.add(generateRay(0,1));
    //     allRays.add(generateRay(0,-1));

    //     return allRays;
    // }

    @Override
    public List<Ray> getRays() {
        List<Ray> rays = new ArrayList<>();

        rays.add(generateRay(-1,0));
        rays.add(generateRay(0,1));
        rays.add(generateRay(1,0));
        rays.add(generateRay(0,-1));

        return rays;
    }
}