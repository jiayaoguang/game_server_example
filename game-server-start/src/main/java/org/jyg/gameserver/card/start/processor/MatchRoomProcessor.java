package org.jyg.gameserver.card.start.processor;

import org.jyg.gameserver.card.start.data.Player;
import org.jyg.gameserver.card.start.data.Room;
import org.jyg.gameserver.card.start.manager.RoomManager;
import org.jyg.gameserver.card.start.data.RoomPlayer;
import org.jyg.gameserver.card.start.msg.CSMatchRoomMsg;
import org.jyg.gameserver.card.start.msg.SCMatchRoomMsg;
import org.jyg.gameserver.core.event.MsgEvent;
import org.jyg.gameserver.core.processor.ByteMsgObjProcessor;
import org.jyg.gameserver.core.session.Session;
import org.jyg.gameserver.db.ConsumerDBManager;

public class MatchRoomProcessor extends ByteMsgObjProcessor<CSMatchRoomMsg> {

    public MatchRoomProcessor() {
        super(CSMatchRoomMsg.class);
    }

    @Override
    public void process(Session session, MsgEvent<CSMatchRoomMsg> event) {


        RoomManager roomManager = this.getGameConsumer().getInstanceManager().getInstance(RoomManager.class);

        Player player = session.getSessionObject();

        if(!roomManager.containsGameMode(event.getMsgData().getGameModeType())){
            player.sendTip("游戏模式不存在");
            return;
        }


        if (player.isMatching()) {
//            roomManager.setWaitBattlePlayer(player);
            player.sendTip("正在匹配,请勿重复点击");
            return;
        }
        if (roomManager.isPlayerMatching(player, event.getMsgData().getGameModeType())) {
//            roomManager.setWaitBattlePlayer(player);
            player.sendTip("正在匹配,请勿重复点击");
            return;
        }


        Room room = roomManager.getRoom(player.getPlayerDB().getId());

        if (room != null) {
            RoomPlayer roomPlayer = roomManager.getRoomPlayer( room, player.getPlayerDB().getId());
            roomPlayer.setPlayer(player);
            roomManager.sendRoomInfoMsg( roomPlayer);
            return;
        }

        player.getPlayerDB().setLastMatchTime(System.currentTimeMillis());

        ConsumerDBManager consumerDBManager = getGameConsumer().getInstanceManager().getInstance(ConsumerDBManager.class);
        consumerDBManager.update(player.getPlayerDB());

        //加入匹配队列
        roomManager.addWaitPlayer(player , event.getMsgData().getGameModeType());
        player.sendTip("正在匹配");

        SCMatchRoomMsg sendMsg = new SCMatchRoomMsg();
        sendMsg.setGameModeType(event.getMsgData().getGameModeType());
        player.getSession().writeMessage(sendMsg);



    }


}
