package org.jyg.gameserver.card.start.msg;

import org.jyg.gameserver.card.start.msg.data.RoomPlayerMsg;
import org.jyg.gameserver.core.msg.ByteMsgObj;

public class SCEnterRoomMsg implements ByteMsgObj {


    private RoomPlayerMsg playerAMsg;

    private RoomPlayerMsg playerBMsg;

    private int state;

    /**
     *毫秒
     */
    private long startTimes;

    /**
     *毫秒
     */
    private long endTimes;


    private String sceneName;


    public RoomPlayerMsg getPlayerAMsg() {
        return playerAMsg;
    }

    public void setPlayerAMsg(RoomPlayerMsg playerAMsg) {
        this.playerAMsg = playerAMsg;
    }

    public RoomPlayerMsg getPlayerBMsg() {
        return playerBMsg;
    }

    public void setPlayerBMsg(RoomPlayerMsg playerBMsg) {
        this.playerBMsg = playerBMsg;
    }

    public int getState() {
        return state;
    }

    public void setState(int state) {
        this.state = state;
    }


    public long getStartTimes() {
        return startTimes;
    }

    public void setStartTimes(long startTimes) {
        this.startTimes = startTimes;
    }

    public long getEndTimes() {
        return endTimes;
    }

    public void setEndTimes(long endTimes) {
        this.endTimes = endTimes;
    }


    public String getSceneName() {
        return sceneName;
    }

    public void setSceneName(String sceneName) {
        this.sceneName = sceneName;
    }
}
