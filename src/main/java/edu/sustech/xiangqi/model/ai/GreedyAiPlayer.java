package edu.sustech.xiangqi.model.ai;

import edu.sustech.xiangqi.model.piece.AbstractPiece;
import edu.sustech.xiangqi.model.ChessBoardModel;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GreedyAiPlayer implements AiPlayer {

    private final Random random = new Random();

    @Override
    public Move decideMove(ChessBoardModel model) {
        // 黑方 AI：只考虑 isRed() == false 的棋子
        List<Move> moves = generateAllMoves(model, /* redSide = */ false);
        if (moves.isEmpty()) {
            return null; // 没有合法走法
        }

        Move bestMove = null;
        // 分数从红方视角：越大红方越好；黑方要让这个分数尽量小
        int bestScore = Integer.MAX_VALUE;

        for (Move m : moves) {
            AbstractPiece piece = m.getPiece();
            int toRow = m.getToRow();
            int toCol = m.getToCol();

            // 模拟走一步
            boolean ok = model.movePiece(piece, toRow, toCol);
            if (!ok) {
                continue; // 保险：如果因为某些原因这步不能走，就跳过
            }

            // 评估当前局面（红方视角）
            int score = evaluate(model);

            // 立刻撤销刚刚那一步模拟的棋
            model.undo(false); // 参数在你的实现里其实没用，true/false 都行

            // 黑方选择让红方分数最小的那一步；分数相同随机一下
            if (score < bestScore || (score == bestScore && random.nextBoolean())) {
                bestScore = score;
                bestMove = m;
            }
        }

        return bestMove;
    }

    /**
     * 生成某一方（红/黑）的所有合法走法
     */
    private List<Move> generateAllMoves(ChessBoardModel model, boolean redSide) {
        List<Move> allMoves = new ArrayList<>();

        for (AbstractPiece p : model.getPieces()) {
            if (p.isRed() != redSide) continue; // 只要这一方的子

            int fromRow = p.getRow();
            int fromCol = p.getCol();

            for (int r = 0; r < ChessBoardModel.getRows(); r++) {
                for (int c = 0; c < ChessBoardModel.getCols(); c++) {
                    if (!model.isValidPosition(r, c)) continue;
                    if (r == fromRow && c == fromCol) continue;

                    if (p.canMoveTo(r, c, model)) {
                        allMoves.add(new Move(p, fromRow, fromCol, r, c));
                    }
                }
            }
        }

        return allMoves;
    }

    /**
     * 局面评估：正数→红方好，负数→黑方好。
     * 这里只简单按子力估值。
     */
    private int evaluate(ChessBoardModel model) {
        int score = 0;

        for (AbstractPiece p : model.getPieces()) {
            int val = getPieceValue(p);
            if (p.isRed()) {
                score += val;
            } else {
                score -= val;
            }
        }

        return score;
    }

    /**
     * 根据棋子类型给一个大致价值。
     * 适配你的这些类名：
     * GeneralPiece / SoldierPiece / HorsePiece / ElephantPiece / AdvisorPiece / ChariotPiece / CannonPiece
     */
    private int getPieceValue(AbstractPiece p) {
        String name = p.getClass().getSimpleName().toLowerCase();

        if (name.contains("general")) {           // GeneralPiece
            return 10000;
        } else if (name.contains("chariot") || name.contains("che") || name.contains("rook")) {
            return 500;      // 车
        } else if (name.contains("cannon") || name.contains("pao")) {
            return 450;      // 炮
        } else if (name.contains("horse") || name.contains("ma") || name.contains("knight")) {
            return 300;      // 马
        } else if (name.contains("elephant") || name.contains("xiang") || name.contains("bishop")) {
            return 250;      // 象
        } else if (name.contains("advisor") || name.contains("shi") || name.contains("guard")) {
            return 250;      // 士
        } else if (name.contains("soldier") || name.contains("bing") || name.contains("pawn")) {
            return 100;      // 兵/卒
        }

        return 100; // 不认识的子，给个默认值
    }
}
