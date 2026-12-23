package org.jyg.gameserver.card.start.msg;

import org.jyg.gameserver.card.start.msg.data.RoomPlayerMsg;
import org.jyg.gameserver.core.msg.ByteMsgObj;

/**
 * create by jiayaoguang on 2021/8/29
 */
public class SCPlayerJoinMsg implements ByteMsgObj {

    private RoomPlayerMsg roomPlayerMsg;


    public RoomPlayerMsg getPlayerInfoMsg() {
        return roomPlayerMsg;
    }

    public void setPlayerInfoMsg(RoomPlayerMsg roomPlayerMsg) {
        this.roomPlayerMsg = roomPlayerMsg;
    }

}
