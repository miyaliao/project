package edu.sustech.xiangqi.model.ai;

import edu.sustech.xiangqi.model.piece.AbstractPiece;

public class Move {
    public final AbstractPiece piece;
    public final int fromRow, fromCol;
    public final int toRow, toCol;

    public Move(AbstractPiece piece, int fromRow, int fromCol, int toRow, int toCol) {
        this.piece = piece;
        this.fromRow = fromRow;
        this.fromCol = fromCol;
        this.toRow = toRow;
        this.toCol = toCol;
    }

    public AbstractPiece getPiece(){
        return piece;
    }

    public int getToRow(){
        return toRow;
    }

    public int getToCol(){
        return toCol;
    }
}