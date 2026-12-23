package org.jyg.gameserver.card.start.processor;

import org.jyg.gameserver.card.start.data.Player;
import org.jyg.gameserver.card.start.data.Room;
import org.jyg.gameserver.card.start.manager.RoomManager;
import org.jyg.gameserver.card.start.data.RoomPlayer;
import org.jyg.gameserver.core.event.MsgEvent;
import org.jyg.gameserver.core.processor.ByteMsgObjProcessor;
import org.jyg.gameserver.core.session.Session;
import org.jyg.gameserver.card.start.msg.*;

public class EnterRoomProcessor extends ByteMsgObjProcessor<CSEnterRoomMsg> {

    public EnterRoomProcessor() {
        super(CSEnterRoomMsg.class);
    }

    @Override
    public void process(Session session, MsgEvent<CSEnterRoomMsg> event) {


        RoomManager roomManager = this.getGameConsumer().getInstanceManager().getInstance(RoomManager.class);

        Player player = session.getSessionObject();





        Room room = roomManager.getRoom(player.getPlayerDB().getId());
        if(room == null){
            player.sendTip("房间不存在");
            return;
        }

        RoomPlayer roomPlayer = roomManager.getRoomPlayer( room, player.getPlayerDB().getId());

        if(roomPlayer == null){
            player.sendTip("您不在房间");
            return;
        }

        roomPlayer.setPlayer(player);
        roomManager.sendRoomInfoMsg( roomPlayer);

    }


}
