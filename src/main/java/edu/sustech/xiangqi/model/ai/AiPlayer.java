package edu.sustech.xiangqi.model.ai;

import edu.sustech.xiangqi.model.ChessBoardModel;

public interface AiPlayer {
    Move decideMove(ChessBoardModel model);
}
