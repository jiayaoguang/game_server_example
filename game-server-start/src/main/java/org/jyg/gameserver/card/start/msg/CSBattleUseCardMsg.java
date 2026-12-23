package org.jyg.gameserver.card.start.msg;

import org.jyg.gameserver.core.msg.ByteMsgObj;

/**
 * 出牌
 */
public class CSBattleUseCardMsg implements ByteMsgObj {

    private int cardId;

    public int getCardId() {
        return cardId;
    }

    public void setCardId(int cardId) {
        this.cardId = cardId;
    }
}
