package org.jyg.gameserver.card.start.game;

import org.apache.commons.lang3.RandomUtils;
import org.jyg.gameserver.card.start.data.Player;
import org.jyg.gameserver.card.start.data.Room;
import org.jyg.gameserver.card.start.data.RoomPlayer;
import org.jyg.gameserver.card.start.manager.RoomManager;
import org.jyg.gameserver.card.start.msg.SCEnterRoomMsg;
import org.jyg.gameserver.card.start.msg.SCRoomEndMsg;

import java.util.*;

/**
 * create by jiayaoguang on 2026/3/22
 */
public class GameMode {


    //pvp模式
    public static final int GAME_MODE_TYPE_PVP = 1;
    //单人模式
    public static final int GAME_MODE_TYPE_PVE = 2;

    protected final RoomManager roomManager;

    protected int gameModeType;

    protected int roomMaxPlayerNum = 2;// 房间最大人数，可动态设置

    protected final Map<Long, Room> battleRoomMap = new LinkedHashMap<>(1024, 0.5f);

//    private final Map<Long, RoomPlayer> battleRoomPlayerMap = new LinkedHashMap<>(1024, 0.5f);


    private Map<Long, Player> waitBattlePlayerMap = new LinkedHashMap<>(1024, 0.5f);


    private List<String> sceneNames = new ArrayList<>();




    public GameMode(RoomManager roomManager,int gameModeType) {
        this.roomManager = roomManager;
        this.gameModeType = gameModeType;
    }


    public int getRoomMaxPlayerNum() {
        return roomMaxPlayerNum;
    }

    public void setRoomMaxPlayerNum(int roomMaxPlayerNum) {
        this.roomMaxPlayerNum = roomMaxPlayerNum;
    }

    public int getGameModeType() {
        return gameModeType;
    }

    public void setGameModeType(int gameModeType) {
        this.gameModeType = gameModeType;
    }

    public Player getWaitBattlePlayer(long id){
        return waitBattlePlayerMap.get(id);
    }


    public void addSceneName(String name){
        sceneNames.add(name);
    }

    public boolean isPlayerMatching(long id){
        if(waitBattlePlayerMap.containsKey(id)){
            return true;
        }
        return false;
    }

    public Player removeWaitBattlePlayer(long id){
        return waitBattlePlayerMap.remove(id);
    }

    public void addWaitBattlePlayer(Player player) {
        waitBattlePlayerMap.put(player.getPlayerDB().getId(), player);
        player.setMatching(true);
    }



    public void update() {
        Iterator<Map.Entry<Long, Room>> battleRoomMapIter = this.battleRoomMap.entrySet().iterator();

        for (Room room; battleRoomMapIter.hasNext(); ) {
            room = battleRoomMapIter.next().getValue();
            long now = System.currentTimeMillis();


            if (room.getEndTime() < now) {

                //超时结算 TODO


                SCRoomEndMsg roomEndMsg = new SCRoomEndMsg();
                roomEndMsg.setWinPlayerId(room.getWinPlayerId());

                room.broadcast(roomEndMsg);
                for (RoomPlayer roomPlayer : room.getRoomPlayerMap().values()) {
                    roomManager.getBattleRoomPlayerMap().remove(roomPlayer.getId());
                }


                battleRoomMapIter.remove();
            }
        }
    }

//    protected void roomEnd(Room room){
//        SCRoomEndMsg roomEndMsg = new SCRoomEndMsg();
//        roomEndMsg.setWinPlayerId(room.getWinPlayerId());
//
//        room.broadcast(roomEndMsg);
//
//        for(RoomPlayer roomPlayer : room.getRoomPlayerMap().values()){
//            roomManager.getBattleRoomPlayerMap().remove(roomPlayer.getId());
//        }
//
//    }


    public void updateRoomFrame() {


        for (Room room : battleRoomMap.values()) {
            roomManager.sendRoomFrameMsgToPlayer(room);
        }


    }



    /**
     * 核心修改：适配roomMaxPlayerNum动态人数匹配
     */
    public void updateWaitPlayers() {
        if (waitBattlePlayerMap.isEmpty()) {
            return;
        }

        // 1. 校验房间最大人数合法性（避免0或负数导致异常）
        int maxPlayer = Math.max(1, this.roomMaxPlayerNum);
        if (maxPlayer <= 0) {
            return;
        }

        // 2. 等待玩家排序（按最后匹配时间）
        List<Player> waitPlayers = new ArrayList<>(waitBattlePlayerMap.values());
        waitPlayers.sort((o1, o2) -> Long.compare(o1.getPlayerDB().getLastMatchTime(), o2.getPlayerDB().getLastMatchTime()));

        // 3. 按roomMaxPlayerNum分组匹配（核心修改点）
        int totalWaitPlayers = waitPlayers.size();
        int currentIndex = 0;

        // 循环分组：每次取maxPlayer个玩家组成一个房间，直到剩余人数不足maxPlayer
        while (currentIndex + maxPlayer <= totalWaitPlayers) {
            // 创建新房间
            Room waitRoom = new Room(roomManager.allocateRoomId());

            waitRoom.setSceneName(randomRoomSceneName());

            this.battleRoomMap.put(waitRoom.getRoomId(), waitRoom);

            // 批量添加maxPlayer个玩家到房间
            for (int i = 0; i < maxPlayer; i++) {
                Player player = waitPlayers.get(currentIndex + i);

                player.setMatching(false);

                RoomPlayer roomPlayer = roomManager.createRoomPlayer(waitRoom, player);
                waitRoom.getRoomPlayerMap().put(roomPlayer.getId(), roomPlayer);
                // 加入战斗房间玩家映射
//                this.roomManager.getBattleRoomPlayerMap().put(player.getPlayerDB().getId(), roomPlayer);
                // 从等待列表移除
                waitBattlePlayerMap.remove(player.getPlayerDB().getId());
            }

            // 广播进入房间消息
            SCEnterRoomMsg enterRoomMsg = roomManager.createEnterRoomMsg(waitRoom);
            waitRoom.broadcast(enterRoomMsg);

            // 移动到下一组
            currentIndex += maxPlayer;
        }

        // 4. 处理剩余不足maxPlayer的玩家（保留原逻辑：发送匹配提示）
        if (currentIndex < totalWaitPlayers) {
            // 遍历剩余未匹配的玩家，发送"正在匹配"提示
            for (int i = currentIndex; i < totalWaitPlayers; i++) {
                Player remainPlayer = waitPlayers.get(i);
                remainPlayer.sendTip("正在匹配");
            }
        }
    }


//    public RoomPlayer createRoomPlayer(Room room, Player player) {
//        RoomPlayer roomPlayer = room.getRoomPlayerMap().get(player.getPlayerDB().getId());
//        if (roomPlayer == null) {
//            roomPlayer = new RoomPlayer();
//            roomPlayer.setPlayer(player);
//
//
//            roomPlayer.setEnergy(5);
//            roomPlayer.setHp(20);
//
//            roomPlayer.setRoom(room);
//
//
//        }
//        roomPlayer.setPlayer(player);
//
//        return roomPlayer;
//    }


    public String randomRoomSceneName(){
        return sceneNames.get(RandomUtils.nextInt(0,sceneNames.size()));
    }

}
