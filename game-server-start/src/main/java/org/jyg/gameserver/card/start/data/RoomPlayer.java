package org.jyg.gameserver.card.start.data;

import org.jyg.gameserver.card.start.msg.data.RoomPlayerFrameMsg;

import java.util.*;

public class RoomPlayer{

//    private int id;

    private Player player = null;





    private int maxHp;

    private int hp;



    private int energy;


    private Room room;

    /**
     * 0 : 正常
     * 1 : 死亡
     */
    private int state = 0;

    private Vector3 posi;


    private Quaternion rotation;


    private Deque<RoomPlayerFrameMsg> frameMsgs = new ArrayDeque<>(100);


    private int gameModeType;

    public RoomPlayer() {

        this.setHp(100);

    }

    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }


    public long getId() {
        return getPlayer().getPlayerDB().getId();
    }

    public int getMaxHp() {
        return maxHp;
    }

    public void setMaxHp(int maxHp) {
        this.maxHp = maxHp;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }


    public int getState() {
        return state;
    }

    public void setState(int state) {
        this.state = state;
    }


    public int getEnergy() {
        return energy;
    }

    public void setEnergy(int energy) {
        this.energy = energy;
    }


    public Vector3 getPosi() {
        return posi;
    }

    public void setPosi(Vector3 posi) {
        this.posi = posi;
    }

    public Quaternion getRotation() {
        return rotation;
    }

    public void setRotation(Quaternion rotation) {
        this.rotation = rotation;
    }

    public Deque<RoomPlayerFrameMsg> getFrameMsgs() {
        return frameMsgs;
    }

    public void setFrameMsgs(Deque<RoomPlayerFrameMsg> frameMsgs) {
        this.frameMsgs = frameMsgs;
    }

    public int getGameModeType() {
        return gameModeType;
    }

    public void setGameModeType(int gameModeType) {
        this.gameModeType = gameModeType;
    }
}
