package org.jyg.gameserver.card.start.msg;

import org.jyg.gameserver.core.msg.ByteMsgObj;

public class SCRoomEndMsg implements ByteMsgObj {
    private long winPlayerId;

    public SCRoomEndMsg() {
    }


    public long getWinPlayerId() {
        return winPlayerId;
    }

    public void setWinPlayerId(long winPlayerId) {
        this.winPlayerId = winPlayerId;
    }
}
