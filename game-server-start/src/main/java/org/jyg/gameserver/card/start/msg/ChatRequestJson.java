package org.jyg.gameserver.card.start.msg;

import org.jyg.gameserver.core.msg.ByteMsgObj;

/**
 * create by jiayaoguang at 2021/6/3
 */
public class ChatRequestJson implements ByteMsgObj {

    private long playerId;
    private String content;

    public long getPlayerId() {
        return playerId;
    }

    public void setPlayerId(long playerId) {
        this.playerId = playerId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
