package org.jyg.gameserver.card.start.game;

import org.jyg.gameserver.card.start.manager.RoomManager;

/**
 * create by jiayaoguang on 2026/3/22
 */
public class PVPGameMode extends GameMode{


    public PVPGameMode(RoomManager roomManager) {
        super(roomManager,GAME_MODE_TYPE_PVP);
        setRoomMaxPlayerNum(2);
    }


}
