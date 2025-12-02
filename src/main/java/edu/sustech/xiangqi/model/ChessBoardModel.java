package edu.sustech.xiangqi.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ChessBoardModel {
    // 储存棋盘上所有的棋子，要实现吃子的话，直接通过pieces.remove(被吃掉的棋子)删除就可以
    private final List<AbstractPiece> pieces;
    private static final int ROWS = 10;
    private static final int COLS = 9;
    public MoveRecorder recorder = new MoveRecorder();


    public enum GameState{
        ONGOING,
        RED_WIN,
        BLACK_WIN,
        DRAW
    }
    private GameState gameState = GameState.ONGOING;
    private boolean redTurn = true;
    private boolean opponentInCheck;


    public ChessBoardModel() {
        pieces = new ArrayList<>();
        initializePieces();
    }

    private void initializePieces() {
        // 黑方棋子
        pieces.add(new GeneralPiece("將", 0, 4, false));
        pieces.add(new SoldierPiece("卒", 3, 0, false));
        pieces.add(new SoldierPiece("卒", 3, 2, false));
        pieces.add(new SoldierPiece("卒", 3, 4, false));
        pieces.add(new SoldierPiece("卒", 3, 6, false));
        pieces.add(new SoldierPiece("卒", 3, 8, false));
        pieces.add(new HorsePiece("马", 0, 7, false));
        pieces.add(new HorsePiece("马", 0, 1, false));
        pieces.add(new ElephantPiece("象", 0, 6, false));
        pieces.add(new ElephantPiece("象", 0, 2, false));
        pieces.add(new AdvisorPiece("仕", 0, 3, false));
        pieces.add(new AdvisorPiece("仕", 0, 5, false));
        pieces.add(new ChariotPiece("车", 0, 0, false));
        pieces.add(new ChariotPiece("车", 0, 8, false));
        pieces.add(new CannonPiece("炮", 2, 7, false));
        pieces.add(new CannonPiece("炮", 2, 1, false));


        // 红方棋子
        pieces.add(new GeneralPiece("帅", 9, 4, true));
        pieces.add(new SoldierPiece("兵", 6, 0, true));
        pieces.add(new SoldierPiece("兵", 6, 2, true));
        pieces.add(new SoldierPiece("兵", 6, 4, true));
        pieces.add(new SoldierPiece("兵", 6, 6, true));
        pieces.add(new SoldierPiece("兵", 6, 8, true));
        pieces.add(new HorsePiece("马", 9, 7, true));
        pieces.add(new HorsePiece("马", 9, 1, true));
        pieces.add(new ElephantPiece("象", 9, 6, true));
        pieces.add(new ElephantPiece("象", 9, 2, true));
        pieces.add(new AdvisorPiece("仕", 9, 3, true));
        pieces.add(new AdvisorPiece("仕", 9, 5, true));
        pieces.add(new ChariotPiece("车", 9, 0, true));
        pieces.add(new ChariotPiece("车", 9, 8, true));
        pieces.add(new CannonPiece("炮", 7, 1, true));
        pieces.add(new CannonPiece("炮", 7, 7, true));
    }

    public List<AbstractPiece> getPieces() {
        return pieces;
    }

    public AbstractPiece getPieceAt(int row, int col) {
        for (AbstractPiece piece : pieces) {
            if (piece.getRow() == row && piece.getCol() == col) {
                return piece;
            }
        }
        return null;
    }

    public boolean isValidPosition(int row, int col) {
        return row >= 0 && row < ROWS && col >= 0 && col < COLS;
    }

    public boolean isRedTurn(){
        return redTurn;
    }

    private void switchTurn(){
        redTurn = !redTurn;
    }

    public boolean movePiece(AbstractPiece piece, int newRow, int newCol) {
        //0、检查游戏状态
        if (gameState != GameState.ONGOING){
            return false;
        }
        //1、只能移动当前会合的棋子
        if (redTurn != piece.isRed()){
            return false;
        }
        //2、只能移动到合法的位置
        if (!isValidPosition(newRow, newCol)) {
            return false;
        }
        //3、符合棋子的移动规则
        if (!piece.canMoveTo(newRow, newCol, this)) {
            return false;
        }

        //4、如果目标位置有棋子，先实现吃子
        AbstractPiece target = getPieceAt(newRow, newCol);
        if (target != null){
            if (target.isRed() == piece.isRed()){
                return false;
            }
            //如果吃掉对方的将，则赢
            if (target instanceof GeneralPiece){
                pieces.remove(target);
                if (target.isRed()){gameState = GameState.BLACK_WIN;}
                else {gameState = GameState.RED_WIN;}
            }
            pieces.remove(target);
        }




        //5、记录下移动的位置并真正移动棋子
        recorder.addRecord(piece, piece.getRow(), piece.getCol(), newRow, newCol);
        piece.moveTo(newRow, newCol);



        //6、检查是否将军,检查是否对该移动棋子的将军
        opponentInCheck = isInCheck(!piece.isRed());

        //7、改变回合
        switchTurn();
        return true;
    }

    public MoveRecorder getRecorder(){
        return recorder;
    }

    public static int getRows() {
        return ROWS;
    }

    public static int getCols() {
        return COLS;
    }

    public String recordPosition(){

        return "";
    }

    //加入重启游戏的机制
    public void resetGame(){
        pieces.clear();
        initializePieces();
        redTurn = true;
        gameState = GameState.ONGOING;
    }

    //加入显示游戏状态的函数
    public GameState showGameState(){
        return gameState;
    }
    public boolean showIncheck(){
        return opponentInCheck;
    }

    //找到红方的将军
    private AbstractPiece findGeneral(boolean red){
        for (AbstractPiece p: pieces){
            if (p instanceof GeneralPiece && p.isRed() == red){
                //传入true， 找红方将军；  传入false，找黑方将军。
                return p;
            }
        }
        return null;
    }
    //加入判断将军的机制
    public boolean isInCheck(boolean red){ //红方棋子移动会检查会传入false
        AbstractPiece general = findGeneral(red);
        if (general == null){return false;}
        int gr = general.getRow();
        int gc = general.getCol();

        for (AbstractPiece piece : pieces){
            if (piece.isRed() == red) {continue;}
            if (piece.canMoveTo(gr,gc,this)){
                return true;
            }
        }
        return false;
    }
}
