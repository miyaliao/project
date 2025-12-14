package edu.sustech.xiangqi.model;

import edu.sustech.xiangqi.model.piece.AbstractPiece;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MoveRecorder {
    // 一条完整的棋步记录
    public static class MoveRecord {
        private final AbstractPiece piece;                 // 哪个棋子动的
        private final int fromRow, fromCol;                // 原位置
        private final int toRow, toCol;                    // 目的位置
        private final AbstractPiece captured;              // 被吃掉的棋子（可能是 null）
        private final ChessBoardModel.GameState prevState; // 走这步之前的游戏状态
        private final boolean prevRedTurn;                 // 走这步之前轮到谁
        private final boolean prevInCheck;                 // 走这步之前是否将军

        public MoveRecord(AbstractPiece piece,
                          int fromRow, int fromCol,
                          int toRow, int toCol,
                          AbstractPiece captured,
                          ChessBoardModel.GameState prevState,
                          boolean prevRedTurn,
                          boolean prevInCheck) {
            this.piece = piece;
            this.fromRow = fromRow;
            this.fromCol = fromCol;
            this.toRow = toRow;
            this.toCol = toCol;
            this.captured = captured;
            this.prevState = prevState;
            this.prevRedTurn = prevRedTurn;
            this.prevInCheck = prevInCheck;
        }

        public AbstractPiece getPiece() { return piece; }
        public int getFromRow() { return fromRow; }
        public int getFromCol() { return fromCol; }
        public int getToRow() { return toRow; }
        public int getToCol() { return toCol; }
        public AbstractPiece getCaptured() { return captured; }
        public ChessBoardModel.GameState getPrevState() { return prevState; }
        public boolean wasPrevRedTurn() { return prevRedTurn; }
        public boolean wasPrevInCheck() { return prevInCheck; }
    }

    // 现在记录的是 MoveRecord，而不是单纯的 String
    private static final List<MoveRecord> records = new ArrayList<>();
    // 供 ChessBoardModel 调用：记录完整的一步
    public void addRecord(AbstractPiece piece,
                          int fromRow, int fromCol,
                          int toRow, int toCol,
                          AbstractPiece captured,
                          ChessBoardModel.GameState prevState,
                          boolean prevRedTurn,
                          boolean prevInCheck) {
        records.add(new MoveRecord(
                piece, fromRow, fromCol, toRow, toCol,
                captured, prevState, prevRedTurn, prevInCheck
        ));
    }
    public static boolean isEmpty() {
        return records.isEmpty();
    }

    public static MoveRecord removeLast() {
        if (records.isEmpty()) return null;
        return records.remove(records.size() - 1);
    }


    public List<String> getRecords(){
        List<String> list = new ArrayList<>();
        for (MoveRecord r : records) {
            list.add(formatMove(r.getPiece(),
                    r.getFromRow(), r.getFromCol(),
                    r.getToRow(), r.getToCol()));
        }
        return Collections.unmodifiableList(list);
    }

    private static final String[] Chinese_num = {
            "一","二","三","四","五","六","七","八","九","十"
    };

    private String fileToChinese(boolean red, int col){
        int file; //1-9
        if (red){
            file = 9 - col; //1-9
        }else {
            file = col + 1; //1-9
        }
        return Chinese_num[file-1];
    }

    private String rankToChinese(boolean red, int row){
        int rank; // 1-10
        if (red){
            rank = 10 - row;
        }else {
            rank = row + 1;
        }
        return Chinese_num[rank-1];
    }

    public String formatMove(AbstractPiece piece,
                             int fromRow, int fromCol,
                             int toRow, int toCol){
        boolean red = piece.isRed();
        String pieceName = piece.getName();
        String fromFile = fileToChinese(red, fromCol);

        String action; //进、退、平
        String targetPart;

        if (fromRow == toRow){ //左右移动，平
            action = "平";
            targetPart = fileToChinese(red,toCol);
        }else {
            targetPart = rankToChinese(red, toRow);
            if (red){//红方向下是退
                if (fromRow > toRow){action = "进";}
                else {action = "退";}
            }else {
                if (fromRow > toRow){action = "退";}
                else {action = "进";}
            }
        }
        return pieceName + fromFile + action + targetPart;
    }
}
