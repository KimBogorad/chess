package com.chess.pieces;

import java.util.ArrayList;
import java.util.List;
import com.chess.enums.*;
import com.chess.board.Position;
import com.chess.board.Ray;

public abstract class GamePiece {
    protected PieceColor color; // Enum: WHITE, BLACK
    protected Position position;
    protected PieceType pieceType; // Enum: PAWN, KNIGHT, BISHOP, ROOK, QUEEN, KING
    protected boolean hasMoved;

    public GamePiece(PieceColor color, Position position, PieceType pieceType) {
        this.color = color;
        this.position = position;
        this.pieceType = pieceType;
        this.hasMoved = false;
    }

    public PieceColor getColor() {
        return color;
    }

    public PieceType getPieceType() {
        return pieceType;
    }

    public Position getPosition() { return this.position; }

    public void setPosition(Position pos) {
        if (pos.isWithinBounds()) {
            this.position = pos;
        }
        else {
            throw new IllegalArgumentException("new position for this piece is out of bounds: " + pos);
        }
    }

    public boolean hasMoved() { return this.hasMoved; }
    public void setHasMoved(boolean hasMoved) { this.hasMoved = hasMoved; }
    
    // public abstract List<List<Position>> getMoveRays();


    // ### CHANGES FOR RAY CLASS REFACTOR ###

    // For the Pawn
    public List<Ray> getWalkRays() {
        return getRays();
    }

    public List<Ray> getCaptureRays() {
        return getRays();
    }

    public abstract List<Ray> getRays();

    //----- Protected Helper Methods -----

    // CHANGED FOR RAY CLASS REFACTOR
    // helper method for stepping pieces (King, Knight, Pawn)
    // Default: a single step that can both move to an empty square and capture
    protected Ray generateMove(int rowDelta, int colDelta) {
        return generateMove(rowDelta, colDelta, true, true);
    }

    // A single step with explicit permissions (used by the Pawn, whose diagonal is capture-only)
    protected Ray generateMove(int rowDelta, int colDelta, boolean canMove, boolean canCapture) {
        List<Position> move = new ArrayList<>();
        int newRow = position.row() + rowDelta;
        int newCol = position.col() + colDelta;

        if(newRow >= 0 && newRow < 8 && newCol >= 0 && newCol < 8) {
            Position newPosition = new Position(newRow, newCol);
            move.add(newPosition);
        }
        return new Ray(move, canMove, canCapture);
    } 

    // CHANGED FOR RAY CLASS REFACTOR
    // helper method for sliding pieces (Queen, Rook, Bishop)
    protected Ray generateRay(int rowDelta, int colDelta) {
        List<Position> ray = new ArrayList<>();
        int currentRow = position.row() + rowDelta;
        int currentCol = position.col() + colDelta;

        while (currentRow >= 0 && currentRow < 8 && currentCol >= 0 && currentCol < 8) {
            Position newPosition = new Position(currentRow, currentCol);
            ray.add(newPosition);
            currentRow += rowDelta;
            currentCol += colDelta;
        }
        Ray retRay = new Ray(ray, true, true);
        return retRay;
    }
}