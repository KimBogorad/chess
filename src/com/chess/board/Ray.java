package com.chess.board;

import java.util.List;

public class Ray {
    private final List<Position> moves;
    private final boolean canMove;
    private final boolean canCapture;

    // Constructor: expects a full list of moves, ordered from nearest to farthest from given piece,
    // and two flags indicating if the ray is a MoveRay, CaptureRay or both.
    public Ray(List<Position> moves, boolean canMove, boolean canCapture) {
        this.moves = List.copyOf(moves);
        this.canMove = canMove;
        this.canCapture = canCapture;
    }

    // Returns a read-only copy of the moves in this ray
    public List<Position> getRayMoves() {
        return this.moves;
    }

    public boolean getCanMove() {return this.canMove; }
    public boolean getCanCapture() {return this.canCapture; }
    
}
