package org.jyg.gameserver.card.start.msg;

import org.jyg.gameserver.core.msg.ByteMsgObj;

public class SCMatchRoomMsg implements ByteMsgObj {

    private int gameModeType;




    public int getGameModeType() {
        return gameModeType;
    }

    public void setGameModeType(int gameModeType) {
        this.gameModeType = gameModeType;
    }

}
