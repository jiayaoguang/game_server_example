package org.jyg.gameserver.card.start.main;

import org.jyg.gameserver.card.start.conf.ConfCard;
import org.jyg.gameserver.card.start.data.Player;
import org.jyg.gameserver.card.start.manager.PlayerManager;
import org.jyg.gameserver.card.start.manager.RoomManager;
import org.jyg.gameserver.card.start.processor.*;
import org.jyg.gameserver.core.event.ChannelDisconnectEvent;
import org.jyg.gameserver.core.event.listener.GameEventListener;
import org.jyg.gameserver.core.manager.ConfigManager;
import org.jyg.gameserver.core.msg.EmptyMsgCodec;
import org.jyg.gameserver.core.processor.ByteMsgObjProcessor;
import org.jyg.gameserver.core.session.Session;
import org.jyg.gameserver.core.startup.GameServerBootstrap;
import org.jyg.gameserver.core.util.Logs;
import org.jyg.gameserver.db.ConsumerDBManager;
import org.jyg.gameserver.db.DBGameConsumerGroup;
import org.jyg.gameserver.card.start.msg.*;



/**
 * Hello world!
 */
public class CardGameServer {

    public static void main(String[] args)  {

//        CreateTableUtil.createTable(PlayerDB.class);
        GameServerBootstrap bootstarp = new GameServerBootstrap();


        DBGameConsumerGroup dbConsumerGroup = new DBGameConsumerGroup();


        bootstarp.getGameContext().getConsumerManager().addConsumer(dbConsumerGroup);
        bootstarp.getGameContext().getMainGameConsumer().getInstanceManager().putInstance(new ConsumerDBManager(bootstarp.getDefaultConsumer(), dbConsumerGroup.getId()));

        bootstarp.getGameContext().getMainGameConsumer().getInstanceManager().putInstance(new PlayerManager());
//        bootstarp.getGameContext().getDefaultGameConsumer().getInstanceManager().putInstance(FrameManager.class);
        bootstarp.getGameContext().getMainGameConsumer().getInstanceManager().putInstance(RoomManager.class);
//
//        dbConsumerGroup.addTableInfo(PlayerDB.class);



//        bootstarp.getContext().addMsgId2MsgClassMapping(8, ChatMsgObj.class);
        bootstarp.getGameContext().addMsgId2MsgClassMapping(108, LoginRequestMsg.class);
        bootstarp.getGameContext().addMsgId2MsgClassMapping(109, LoginReplyMsg.class);

        bootstarp.getGameContext().addMsgId2MsgClassMapping(110, ChatRequestJson.class);
        bootstarp.getGameContext().addMsgId2MsgClassMapping(111, ChatReplyJson.class);

        bootstarp.getGameContext().addMsgId2MsgClassMapping(120, SCPlayerJoinMsg.class);



        bootstarp.getGameContext().addMsgId2MsgClassMapping(123, CSEnterRoomMsg.class);
        bootstarp.getGameContext().addMsgId2MsgClassMapping(124, SCEnterRoomMsg.class);




        bootstarp.getGameContext().addMsgId2MsgClassMapping(127, SCRoomEndMsg.class );
//        bootstarp.getGameContext().addByteMsgCodec(new EmptyMsgCodec(new SCRoomEndMsg()));


        bootstarp.getGameContext().addMsgId2MsgClassMapping(130, SCTipMsg.class );


        bootstarp.getGameContext().addMsgId2MsgClassMapping(1000, CSMatchRoomMsg.class);
        bootstarp.getGameContext().addMsgId2MsgClassMapping(1001, SCMatchRoomMsg.class);



        bootstarp.getGameContext().addMsgId2MsgClassMapping(1010, CSClientFrameMsg.class);
        bootstarp.getGameContext().addMsgId2MsgClassMapping(1012, SCServerFrameMsg.class);


        bootstarp.getGameContext().addMsgId2MsgClassMapping(1013, CSBattleAttackMsg.class);
        bootstarp.getGameContext().addMsgId2MsgClassMapping(1014, SCBattleAttackMsg.class);




        ByteMsgObjProcessor<LoginRequestMsg> loginProcessor = new LoginProcessor();
        bootstarp.getDefaultConsumer().addProcessor(loginProcessor);
        bootstarp.getDefaultConsumer().addProcessor( new ChatRequestProcessor());
        bootstarp.getDefaultConsumer().addProcessor( new CreateTableProcessor());
        bootstarp.getDefaultConsumer().addProcessor( new EnterRoomProcessor());

        bootstarp.getDefaultConsumer().addProcessor( new MatchRoomProcessor());
        bootstarp.getDefaultConsumer().addProcessor( new ClientFrameProcessor());
        bootstarp.getDefaultConsumer().addProcessor( new BattleAttackProcessor());


        bootstarp.getGameContext().putInstance(ConfigManager.class);
        bootstarp.getGameContext().getInstance(ConfigManager.class).loadConfig(ConfCard.class);

//        bootstarp.getDefaultConsumer().getEventManager().addEventListener(new GameEventListener<ConsumerThreadStartEvent>() {
//            @Override
//            public void onEvent(ConsumerThreadStartEvent event) {
//                bootstarp.getDefaultConsumer().getInstance(ConfigManager.class).loadConfig(ConfCard.class);
//            }
//        });


        bootstarp.getDefaultConsumer().getEventManager().addEventListener(new GameEventListener<ChannelDisconnectEvent>(){

            @Override
            public void onEvent(ChannelDisconnectEvent channelDisconnectEvent) {
                Session session = bootstarp.getDefaultConsumer().getChannelManager().getSession(channelDisconnectEvent.getChannel());
                if(session == null){
                    return;
                }
                Player player = session.getSessionObject();
                if(player == null){
                    return;
                }
                //掉线后取消匹配
                bootstarp.getDefaultConsumer().getInstance(RoomManager.class).cancelMatch(player.getPlayerDB().getId());
            }
        });


        bootstarp.addTcpConnector(8088);

        bootstarp.addHttpConnector(8888);
        bootstarp.addWebSocketConnector(18888);

//        bootstarp.getDefaultConsumer().getEventManager().addEvent(new ConsumerThreadStartEvent((consumer, b)->{
//
//            consumer.getTimerManager().addTimer(-1,20 , ()->{
////                consumer.getChannelManager().broadcast(new CreateEnemyMsg());
////                Logs.DEFAULT_LOGGER.info(" send CreateEnemyMsg ...................... ");
//
////                PlayerManager playerManager = consumer.getInstance(PlayerManager.class);
//                FrameManager frameManager = consumer.getInstance(FrameManager.class);
//
//                ServerFrameMsg serverFrameMsg = new ServerFrameMsg();
//
//                serverFrameMsg.getPlayerFrameMsgs().addAll(frameManager.getPlayerFrameMsgMap().values());
//
////                PlayerFrameMsg robotFrameMsg = new PlayerFrameMsg();
////                robotFrameMsg.setPlayerId(100);
////                Vector2Msg vector2Msg = new Vector2Msg();
////                vector2Msg.setX(0);
////                vector2Msg.setY(0);
////                robotFrameMsg.setPosi(vector2Msg);
////
////                serverFrameMsg.getPlayerFrameMsgs().add(robotFrameMsg);
//
//                for(RoomPlayer player:  consumer.getInstanceManager().getInstance(RoomManager.class).getRoom().getRoomPlayerMap().values() ){
//
//
//                    Session session = player.getPlayer().getSession();
//
//                    if(session == null || !session.isOpen()){
//                        continue;
//                    }
//                    session.writeMessage(serverFrameMsg);
//                }
//
////                for(Map.Entry<Long, PlayerFrameMsg> entry : frameManager.getPlayerFrameMsgMap().entrySet() ){
////                    long sessionId = entry.getKey() ;
////
////
////                }
//
//
//            });
//
//        }));

        try {
            bootstarp.start();
        }catch (Exception e){
            Logs.DEFAULT_LOGGER.error("make exception : " ,e);
            bootstarp.stop();
        }



    }
}
