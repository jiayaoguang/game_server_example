package org.jyg.gameserver.card.start.msg.data;

import java.util.List;

/**
 * create by jiayaoguang on 2021/9/11
 */
public class RoomPlayerMsg {

    private long playerId;
    private String name;


    private int maxHp;

    private int hp;

    private int maxEnergy = 10;
    private int energy;

    private int state = 0;


    private List<Integer> handCards;

    private List<Integer> battleCards;

    public long getPlayerId() {
        return playerId;
    }

    public void setPlayerId(long playerId) {
        this.playerId = playerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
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


    public int getMaxHp() {
        return maxHp;
    }

    public void setMaxHp(int maxHp) {
        this.maxHp = maxHp;
    }

    public int getMaxEnergy() {
        return maxEnergy;
    }

    public void setMaxEnergy(int maxEnergy) {
        this.maxEnergy = maxEnergy;
    }

    public List<Integer> getHandCards() {
        return handCards;
    }

    public void setHandCards(List<Integer> handCards) {
        this.handCards = handCards;
    }

    public List<Integer> getBattleCards() {
        return battleCards;
    }

    public void setBattleCards(List<Integer> battleCards) {
        this.battleCards = battleCards;
    }
}
