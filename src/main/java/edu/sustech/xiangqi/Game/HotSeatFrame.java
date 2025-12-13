package edu.sustech.xiangqi.Game;

import edu.sustech.xiangqi.frame.CompePanel;
import edu.sustech.xiangqi.model.ChessBoardModel;

public class HotSeatFrame extends GameFrame {
    public HotSeatFrame(CompePanel compePanel){
        super(new CompePanel());
    }

    @Override
    protected void solveRegret() {
        model.undo(model.isRedTurn());
        boardPanel.repaint();
        super.updatestatusLabel();
        hidePauseMenu();
        updateActive(model.isRedTurn());
        remainTags();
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
    }

}
