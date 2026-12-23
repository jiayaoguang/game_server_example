package org.jyg.gameserver.card.start.processor;

import org.jyg.gameserver.card.start.data.*;
import org.jyg.gameserver.card.start.manager.RoomManager;
import org.jyg.gameserver.card.start.msg.CSClientFrameMsg;
import org.jyg.gameserver.card.start.msg.data.QuaternionMsg;
import org.jyg.gameserver.card.start.msg.data.Vector2Msg;
import org.jyg.gameserver.card.start.msg.data.Vector3Msg;
import org.jyg.gameserver.core.event.MsgEvent;
import org.jyg.gameserver.core.processor.ByteMsgObjProcessor;
import org.jyg.gameserver.core.session.Session;
import org.jyg.gameserver.core.util.Logs;

public class ClientFrameProcessor extends ByteMsgObjProcessor<CSClientFrameMsg> {

    public ClientFrameProcessor() {
        super(CSClientFrameMsg.class);
    }

    @Override
    public void process(Session session, MsgEvent<CSClientFrameMsg> event) {


        RoomManager roomManager = this.getGameConsumer().getInstanceManager().getInstance(RoomManager.class);

        Player player = session.getSessionObject();
        if(player == null){
            Logs.DEFAULT_LOGGER.error("player == null");
            return;
        }

        RoomPlayer roomPlayer = roomManager.getRoomPlayer(player.getPlayerDB().getId());


        if (roomPlayer == null) {
//            roomManager.setWaitBattlePlayer(player);
            player.sendTip("not in room");
            return;
        }

        Vector3Msg posiMsg = event.getMsgData().getFrameMsg().getPosi();
        roomPlayer.setPosi(new Vector3(posiMsg.getX(), posiMsg.getY(),posiMsg.getZ()));

        QuaternionMsg quaternionMsg = event.getMsgData().getFrameMsg().getRotation();
        roomPlayer.setRotation(new Quaternion(quaternionMsg.getX(), quaternionMsg.getY(), quaternionMsg.getZ(), quaternionMsg.getW()));

        event.getMsgData().getFrameMsg().setPlayerId(player.getPlayerDB().getId());
        roomPlayer.getFrameMsgs().push(event.getMsgData().getFrameMsg());


        if( roomPlayer.getFrameMsgs().size() > 100){
            roomPlayer.getFrameMsgs().pollLast();
        }

    }


}
