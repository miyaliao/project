package xiangqi.model.ai;

import xiangqi.model.ChessBoardModel;

public interface AiPlayer {
    Move decideMove(ChessBoardModel model);
}
