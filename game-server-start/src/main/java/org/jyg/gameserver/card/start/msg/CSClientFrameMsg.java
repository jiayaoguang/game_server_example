package org.jyg.gameserver.card.start.msg;

import org.jyg.gameserver.card.start.msg.data.RoomPlayerFrameMsg;
import org.jyg.gameserver.core.msg.ByteMsgObj;

/**
 * create by jiayaoguang on 2021/9/11
 */
public class CSClientFrameMsg implements ByteMsgObj {

    private RoomPlayerFrameMsg frameMsg;


    public RoomPlayerFrameMsg getFrameMsg() {
        return frameMsg;
    }

    public void setFrameMsg(RoomPlayerFrameMsg frameMsg) {
        this.frameMsg = frameMsg;
    }
}
