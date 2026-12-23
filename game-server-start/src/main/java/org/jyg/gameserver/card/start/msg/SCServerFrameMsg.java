package org.jyg.gameserver.card.start.msg;

import org.jyg.gameserver.card.start.msg.data.RoomPlayerFrameMsg;
import org.jyg.gameserver.core.msg.ByteMsgObj;

import java.util.List;

/**
 * create by jiayaoguang on 2021/9/11
 */
public class SCServerFrameMsg implements ByteMsgObj {

    private List<RoomPlayerFrameMsg> frameMsgs;


    public List<RoomPlayerFrameMsg> getFrameMsgs() {
        return frameMsgs;
    }

    public void setFrameMsgs(List<RoomPlayerFrameMsg> frameMsgs) {
        this.frameMsgs = frameMsgs;
    }
}
