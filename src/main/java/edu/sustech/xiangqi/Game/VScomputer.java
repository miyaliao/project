package edu.sustech.xiangqi.Game;

import edu.sustech.xiangqi.frame.CompePanel;
import edu.sustech.xiangqi.model.ChessBoardModel;
import edu.sustech.xiangqi.model.ai.AiPlayer;
import edu.sustech.xiangqi.model.ai.GreedyAiPlayer;
import edu.sustech.xiangqi.model.ai.Move;

import javax.swing.*;

public class VScomputer extends GameFrame{
    private AiPlayer blackAi;  // 只给黑方用
    private boolean blackIsAi;   // 人机对战：黑方 AI

    public VScomputer(){
        super(new CompePanel());
        blackIsAi = true;
        this.blackAi = new GreedyAiPlayer(); // 先用随机 AI
    }

    @Override
    protected void solveRegret() {
        super.model.setGameState(ChessBoardModel.GameState.BLACK_WIN);
        hidePauseMenu();
        updatestatusLabel();
        restartButton.setVisible(true);
    }

    @Override
    public void onMoveSuccess() {
        updatestatusLabel();
        updateLastThreeTags();
        ChessBoardModel.GameState state = model.showGameState();
        if (state != ChessBoardModel.GameState.ONGOING){
            endGame();
            restartButton.setVisible(true);
        }
        if (!model.isRedTurn()) {
            triggerAiMove();
        }
    }


    private void triggerAiMove() {
        if (blackAi == null) return;

        new Thread(() -> {
            try {
                // 稍微等一会儿，看起来更自然
                Thread.sleep(2000);
                Move aiMove = blackAi.decideMove(model);
                if (aiMove == null) return; // 没步可走
                // 真正执行走棋必须在 EDT 上做（线程安全 + UI 刷新）
                SwingUtilities.invokeLater(() -> {
                    boolean moved = model.movePiece(
                            aiMove.piece,
                            aiMove.toRow,
                            aiMove.toCol
                    );
                    if (moved) {
                        super.boardPanel.repaint();
                        onMoveSuccess(); // 再调用一次，可能轮到红方 & 检查胜负
                    }
                });
            } catch (InterruptedException ignored) {}
        }).start();
    }

    public static void main(String[] args) {
        VScomputer vs = new VScomputer();
    }
}
