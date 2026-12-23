package org.jyg.gameserver.card.start.msg;

import org.jyg.gameserver.card.start.msg.data.RoomPlayerMsg;
import org.jyg.gameserver.core.msg.ByteMsgObj;

/**
 * create by jiayaoguang on 2021/8/29
 */
public class SCBattleAttackMsg implements ByteMsgObj {

    private long attackPlayerId;

    private long beAttackPlayerId;

    private float attackTime;


    private int attackType;

    private int beAttackPlayerHp;


    public long getAttackPlayerId() {
        return attackPlayerId;
    }

    public void setAttackPlayerId(long attackPlayerId) {
        this.attackPlayerId = attackPlayerId;
    }

    public long getBeAttackPlayerId() {
        return beAttackPlayerId;
    }

    public void setBeAttackPlayerId(long beAttackPlayerId) {
        this.beAttackPlayerId = beAttackPlayerId;
    }

    public float getAttackTime() {
        return attackTime;
    }

    public void setAttackTime(float attackTime) {
        this.attackTime = attackTime;
    }

    public int getAttackType() {
        return attackType;
    }

    public void setAttackType(int attackType) {
        this.attackType = attackType;
    }


    public int getBeAttackPlayerHp() {
        return beAttackPlayerHp;
    }

    public void setBeAttackPlayerHp(int beAttackPlayerHp) {
        this.beAttackPlayerHp = beAttackPlayerHp;
    }
}
