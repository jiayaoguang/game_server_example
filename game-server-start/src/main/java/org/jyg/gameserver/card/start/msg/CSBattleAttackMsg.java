package org.jyg.gameserver.card.start.msg;

import org.jyg.gameserver.core.msg.ByteMsgObj;

/**
 * 攻击
 */
public class CSBattleAttackMsg implements ByteMsgObj {

    private long targetPlayerId;

    private float attackTime;


    private int attackType;


    public long getTargetPlayerId() {
        return targetPlayerId;
    }

    public void setTargetPlayerId(long targetPlayerId) {
        this.targetPlayerId = targetPlayerId;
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
}
