package edu.sustech.xiangqi.model.ai;

import edu.sustech.xiangqi.model.piece.AbstractPiece;
import edu.sustech.xiangqi.model.ChessBoardModel;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RandomAiPlayer implements AiPlayer {

    private final Random random = new Random();

    @Override
    public Move decideMove(ChessBoardModel model) {
        List<Move> allMoves = new ArrayList<>();

        // 遍历所有棋子，找到黑方的合法走法
        for (AbstractPiece p : model.getPieces()) {
            if (p.isRed()) continue; // 黑方 AI

            int fromRow = p.getRow();
            int fromCol = p.getCol();

            // 简单遍历棋盘所有格子，看看能不能走到
            for (int r = 0; r < 10; r++) {
                for (int c = 0; c < 9; c++) {
                    if (!model.isValidPosition(r, c)) continue;
                    // 不能走到自己原地
                    if (r == fromRow && c == fromCol) continue;

                    if (p.canMoveTo(r, c, model)) {
                        // 再试探一下会不会违反 turn 规则
                        // （也可以直接相信 movePiece 的判断）
                        allMoves.add(new Move(p, fromRow, fromCol, r, c));
                    }
                }
            }
        }

        if (allMoves.isEmpty()) {
            return null; // 没有合法走法（被将死 / 和棋等）
        }

        return allMoves.get(random.nextInt(allMoves.size()));
    }
}