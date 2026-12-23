package org.jyg.gameserver.card.start.processor;

import org.jyg.gameserver.card.start.data.AttackType;
import org.jyg.gameserver.card.start.data.Player;
import org.jyg.gameserver.card.start.data.RoomPlayer;
import org.jyg.gameserver.card.start.db.PlayerDB;
import org.jyg.gameserver.card.start.manager.RoomManager;
import org.jyg.gameserver.card.start.msg.CSBattleAttackMsg;
import org.jyg.gameserver.card.start.msg.ChatReplyJson;
import org.jyg.gameserver.card.start.msg.ChatRequestJson;
import org.jyg.gameserver.card.start.msg.SCBattleAttackMsg;
import org.jyg.gameserver.card.start.msg.data.RoomPlayerFrameMsg;
import org.jyg.gameserver.card.start.util.AnimStateUtil;
import org.jyg.gameserver.core.event.MsgEvent;
import org.jyg.gameserver.core.processor.ByteMsgObjProcessor;
import org.jyg.gameserver.core.session.Session;
import org.jyg.gameserver.core.util.Logs;

/**
 * create by jiayaoguang at 2026/3/15
 */
public class BattleAttackProcessor extends ByteMsgObjProcessor<CSBattleAttackMsg> {

    public BattleAttackProcessor() {
        super(CSBattleAttackMsg.class);
    }

    @Override
    public void process(Session session, MsgEvent<CSBattleAttackMsg> eventData) {

        Player player = session.getSessionObject();
        if (player == null) {
            Logs.DEFAULT_LOGGER.error("player == null");
            return;
        }

        RoomManager roomManager = this.getGameConsumer().getInstanceManager().getInstance(RoomManager.class);
        RoomPlayer roomPlayer = roomManager.getRoomPlayer(player.getPlayerDB().getId());


        if (roomPlayer == null) {
//            roomManager.setWaitBattlePlayer(player);
            player.sendTip("not in room");
            return;
        }


        CSBattleAttackMsg msg = eventData.getMsgData();

        RoomPlayer targetPlayer = roomManager.getRoomPlayer(msg.getTargetPlayerId());
        if (targetPlayer == null) {
//            roomManager.setWaitBattlePlayer(player);
            player.sendTip("targetPlayer is null");
            return;
        }


        //TODO 防御判断先按最新的一帧算
        RoomPlayerFrameMsg lastFrame = targetPlayer.getFrameMsgs().peek();


        if (lastFrame != null) {
            if (lastFrame.getStateNum() == AnimStateUtil.STATE_NUM_DODGE_SHIFT || lastFrame.getStateNum() == AnimStateUtil.STATE_NUM_DODGE) {
                //被闪避
                return;
            }
            if (eventData.getMsgData().getAttackType() == AttackType.ATTACK_TYPE_HEAVY  && lastFrame.getStateNum() == AnimStateUtil.STATE_NUM_DEFENSE) {

                //重击被防御
                int hp = roomPlayer.getHp();
                hp -= 5;

                if (hp <= 0) {
                    hp = 0;
                }
                roomPlayer.setHp(hp);

                SCBattleAttackMsg sendMsg = new SCBattleAttackMsg();
                sendMsg.setAttackType(AttackType.ATTACK_TYPE_DEFENSE);
                sendMsg.setAttackPlayerId(targetPlayer.getId());
                sendMsg.setBeAttackPlayerId(player.getId());
                sendMsg.setBeAttackPlayerHp(hp);
                sendMsg.setAttackTime(msg.getAttackTime());

                roomPlayer.getRoom().broadcast(sendMsg);
                return;

            }
        }



        int targetHp = targetPlayer.getHp();
        targetHp -= 5;

        if (targetHp <= 0) {
            targetHp = 0;
        }

        targetPlayer.setHp(targetHp);


        SCBattleAttackMsg sendMsg = new SCBattleAttackMsg();
        sendMsg.setAttackType(msg.getAttackType());
        sendMsg.setAttackPlayerId(player.getPlayerDB().getId());
        sendMsg.setBeAttackPlayerId(targetPlayer.getId());
        sendMsg.setBeAttackPlayerHp(targetHp);
        sendMsg.setAttackTime(msg.getAttackTime());

        roomPlayer.getRoom().broadcast(sendMsg);

    }
}
