package org.jyg.gameserver.card.start.data;

import org.jyg.gameserver.core.msg.ByteMsgObj;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class Room {

    private Map<Long, RoomPlayer> roomPlayerMap = new LinkedHashMap<>();

    private long roomId;


    private long createTime = 0;

    private long startBattleTime = 0;

    private long endTime = 0;



    private long winPlayerId;

    private String sceneName;



    public Room(long roomId) {
        this.roomId = roomId;
//        this.state = RoomState.WAIT_BATTLE;
        this.createTime = System.currentTimeMillis();

        this.startBattleTime = createTime+ TimeUnit.SECONDS.toMillis(8);

        this.endTime = startBattleTime + TimeUnit.MINUTES.toMillis(4);
    }


    public long getEndTime() {
        return endTime;
    }

    public void setEndTime(long endTime) {
        this.endTime = endTime;
    }



    public void broadcast(ByteMsgObj byteMsgObj){

        for(RoomPlayer roomPlayer : roomPlayerMap.values()){
            if(roomPlayer.getPlayer().getSession() != null){
                roomPlayer.getPlayer().getSession().writeMessage(byteMsgObj);
            }
        }

    }


    public long getRoomId() {
        return roomId;
    }





    public long getCreateTime() {
        return createTime;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public long getStartBattleTime() {
        return startBattleTime;
    }

    public void setStartBattleTime(long startBattleTime) {
        this.startBattleTime = startBattleTime;
    }

    public long getWinPlayerId() {
        return winPlayerId;
    }

    public void setWinPlayerId(long winPlayerId) {
        this.winPlayerId = winPlayerId;
    }


    public Map<Long,RoomPlayer> getRoomPlayerMap(){
        return roomPlayerMap;
    }


    public String getSceneName() {
        return sceneName;
    }

    public void setSceneName(String sceneName) {
        this.sceneName = sceneName;
    }
}
