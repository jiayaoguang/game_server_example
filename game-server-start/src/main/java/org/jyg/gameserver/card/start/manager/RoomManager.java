package org.jyg.gameserver.card.start.manager;

import org.jyg.gameserver.card.start.data.GameType;
import org.jyg.gameserver.card.start.data.Player;
import org.jyg.gameserver.card.start.data.Room;
import org.jyg.gameserver.card.start.data.RoomPlayer;
import org.jyg.gameserver.card.start.game.GameMode;
import org.jyg.gameserver.card.start.game.PVPGameMode;
import org.jyg.gameserver.card.start.msg.CSClientFrameMsg;
import org.jyg.gameserver.card.start.msg.SCServerFrameMsg;
import org.jyg.gameserver.card.start.msg.data.RoomPlayerFrameMsg;
import org.jyg.gameserver.card.start.msg.data.RoomPlayerMsg;
import org.jyg.gameserver.card.start.msg.SCEnterRoomMsg;
import org.jyg.gameserver.card.start.msg.SCRoomEndMsg;
import org.jyg.gameserver.core.consumer.GameConsumer;
import org.jyg.gameserver.core.manager.Lifecycle;
import org.jyg.gameserver.core.session.Session;
import org.jyg.gameserver.core.util.IdGenerator;
import org.jyg.gameserver.core.util.IncIdGenerator;

import java.util.*;
import java.util.concurrent.TimeUnit;

public class RoomManager implements Lifecycle {

    private final GameConsumer gameConsumer;



    private final Map<Long, RoomPlayer> battleRoomPlayerMap = new LinkedHashMap<>(1024, 0.5f);

    private final IdGenerator roomIdInc;
    /** key palyerDB id */


//    private final Map<Long, Room> battleRoomMap = new LinkedHashMap<>(1024, 0.5f);

//    private Map<Long, Room> waitBattleRoomMap = new LinkedHashMap<>(1024, 0.5f);
//    private Map<Long, Room> inBattleRoomMap = new LinkedHashMap<>(1024, 0.5f);


    //TODO
    private final Map<Integer, GameMode> gameModeMap = new LinkedHashMap<>(64, 0.5f);




    public RoomManager(GameConsumer gameConsumer) {
        this.gameConsumer = gameConsumer;
        this.roomIdInc = new IncIdGenerator(System.currentTimeMillis());

        {
            GameMode pvpGameMode = new PVPGameMode(this);
            pvpGameMode.addSceneName("PVPScene");
            gameModeMap.put(pvpGameMode.getGameModeType() ,pvpGameMode);
        }


        {
            GameMode pveGameMode = new GameMode(this,GameMode.GAME_MODE_TYPE_PVE);
            pveGameMode.setRoomMaxPlayerNum(1);
//            pveGameMode.addSceneName("Stage1");
            pveGameMode.addSceneName("Stage2");
            pveGameMode.addSceneName("Stage3");
            gameModeMap.put(pveGameMode.getGameModeType() ,pveGameMode);
        }


    }





    public Room getRoom(long humanId) {
        RoomPlayer roomPlayer = battleRoomPlayerMap.get(humanId);
        if(roomPlayer == null){
            return null;
        }
        return roomPlayer.getRoom();
    }



    @Override
    public void start() {
//        resetRoom(room);

        gameConsumer.getTimerManager().addUnlimitedTimer(TimeUnit.SECONDS.toMillis(1), this::update);
        gameConsumer.getTimerManager().addUnlimitedTimer(TimeUnit.SECONDS.toMillis(3), this::updateWaitPlayers);


        gameConsumer.getTimerManager().addUnlimitedTimer(50L, this::updateRoomFrame);


//        gameConsumer.getEventManager().addEvent(new DisconnectEvent((session , data)->{
//            if(waitBattlePlayer != null && session.getSessionId() == waitBattlePlayer.getSession().getSessionId()){
//                waitBattlePlayer = null;
//            }
//        }));


    }


    public void update(){


        for(GameMode gameMode : gameModeMap.values()){
            gameMode.update();
        }


//        Iterator<Map.Entry<Long,Room>> battleRoomMapIter = this.battleRoomMap.entrySet().iterator();
//
//        for(Room room ;battleRoomMapIter.hasNext();){
//            room = battleRoomMapIter.next().getValue();
//            long now = System.currentTimeMillis();
//
//
//            if(room.getEndTime() < now){
//
//                //超时结算 TODO
//
//
//
//                SCRoomEndMsg roomEndMsg = new SCRoomEndMsg();
//                roomEndMsg.setWinPlayerId(room.getWinPlayerId());
//
//                room.broadcast(roomEndMsg);
//                for(RoomPlayer roomPlayer : room.getRoomPlayerMap().values()){
//                    battleRoomPlayerMap.remove(roomPlayer.getId());
//                }
//
//
//                battleRoomMapIter.remove();
//            }
//        }

    }

    public void updateRoomFrame(){


//        for(Room room : battleRoomMap.values() ){
//            sendRoomFrameMsgToPlayer(room);
//        }

        for(GameMode gameMode : gameModeMap.values()){
            gameMode.updateRoomFrame();
        }

    }



    public void sendRoomFrameMsgToPlayer(Room room){

        SCServerFrameMsg serverFrameMsg = new SCServerFrameMsg();
        serverFrameMsg.setFrameMsgs(new ArrayList<>());

        for(RoomPlayer roomPlayer : room.getRoomPlayerMap().values() ){
            RoomPlayerFrameMsg playerFrameMsg = roomPlayer.getFrameMsgs().peek();
            if(playerFrameMsg != null){
                serverFrameMsg.getFrameMsgs().add(playerFrameMsg);
            }
        }

        room.broadcast(serverFrameMsg);

    }



    public RoomPlayer createRoomPlayer(Room room , Player player){
        RoomPlayer roomPlayer = getRoomPlayer(room , player.getPlayerDB().getId());
        if(roomPlayer == null){
            roomPlayer = new RoomPlayer();
            roomPlayer.setPlayer(player);


            roomPlayer.setEnergy(5);
            roomPlayer.setHp(20);

            roomPlayer.setRoom(room);


        }
        roomPlayer.setPlayer(player);


        this.battleRoomPlayerMap.put(roomPlayer.getId(),roomPlayer);

        return roomPlayer;
    }


    @Override
    public void stop() {

    }




    public long allocateRoomId(){
        return roomIdInc.nextId();
    }



    public void addWaitPlayer(Player player,int gameModeType){

        GameMode gameMode = gameModeMap.get(gameModeType);

        gameMode.addWaitBattlePlayer(player);

    }


    //TODO 可能需要去掉这个方法，以及相关调用的判断
    public boolean isPlayerMatching(Player player,int gameModeType){

        GameMode gameMode = gameModeMap.get(gameModeType);
        if(gameMode == null){
            return false;
        }

        return gameMode.isPlayerMatching(player.getId());
    }



    public void sendRoomInfoMsg(  RoomPlayer roomPlayer) {
        Session session = roomPlayer.getPlayer().getSession();


        if(session == null || !session.isOpen()){
            return;
        }

        Room room = roomPlayer.getRoom();


        session.writeMessage(createEnterRoomMsg(room));
    }


    public SCEnterRoomMsg createEnterRoomMsg(Room room){
        SCEnterRoomMsg enterRoomMsg = new SCEnterRoomMsg();

        enterRoomMsg.setStartTimes( room.getStartBattleTime());
        enterRoomMsg.setEndTimes( room.getEndTime());

        enterRoomMsg.setSceneName(room.getSceneName());

        //TODO

        return enterRoomMsg;
    }


    public RoomPlayerMsg createPlayerInfoMsg(RoomPlayer roomPlayer){
        RoomPlayerMsg myRoomPlayerMsg = new RoomPlayerMsg();
        myRoomPlayerMsg.setPlayerId(roomPlayer.getPlayer().getPlayerDB().getId());
        myRoomPlayerMsg.setName(roomPlayer.getPlayer().getPlayerDB().getName());
        myRoomPlayerMsg.setHp(roomPlayer.getHp());
        myRoomPlayerMsg.setEnergy(roomPlayer.getEnergy());

        myRoomPlayerMsg.setState(roomPlayer.getState());

        return myRoomPlayerMsg;
    }


    public void updateWaitPlayers(){

        for(GameMode gameMode : gameModeMap.values()){
            gameMode.updateWaitPlayers();
        }
    }





    public RoomPlayer getRoomPlayer(Room room , long playerId){
        if(room == null){
            return null;
        }

        return room.getRoomPlayerMap().get(playerId);

    }

    public RoomPlayer getRoomPlayer( long playerId){
        Room room = getRoom(playerId);
        if(room == null){
            return null;
        }

        return room.getRoomPlayerMap().get(playerId);

    }



    public void cancelMatch(long playerId){

        for(GameMode gameMode : gameModeMap.values()){
            Player player = gameMode.removeWaitBattlePlayer(playerId);
        }

//        GameMode gameMode = gameModeMap.get(roomPlayer.getGameModeType());

//        Player player = gameMode.removeWaitBattlePlayer(playerId);



    }






    public boolean containsGameMode(int type){
        if(gameModeMap.containsKey(type)){
            return true;
        }
        return false;
    }







    public void roomEnd(Room room){


        SCRoomEndMsg roomEndMsg = new SCRoomEndMsg();
        roomEndMsg.setWinPlayerId(room.getWinPlayerId());

        room.broadcast(roomEndMsg);


        for(RoomPlayer roomPlayer : room.getRoomPlayerMap().values() ){
            battleRoomPlayerMap.remove(roomPlayer.getId());
        }





    }


    public Map<Long, RoomPlayer> getBattleRoomPlayerMap() {
        return battleRoomPlayerMap;
    }
}
