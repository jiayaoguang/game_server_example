package org.jyg.gameserver.card.start.msg.data;

import org.jyg.gameserver.card.start.data.Quaternion;

/**
 * create by jiayaoguang on 2021/9/11
 */
public class RoomPlayerFrameMsg {

    private long playerId;



    private Vector3Msg posi;

    private QuaternionMsg rotation;


    private int stateNum;

    private float inputH;
    private float inputV;


    public long getPlayerId() {
        return playerId;
    }

    public void setPlayerId(long playerId) {
        this.playerId = playerId;
    }


    public Vector3Msg getPosi() {
        return posi;
    }

    public void setPosi(Vector3Msg posi) {
        this.posi = posi;
    }


    public QuaternionMsg getRotation() {
        return rotation;
    }

    public void setRotation(QuaternionMsg rotation) {
        this.rotation = rotation;
    }


    public int getStateNum() {
        return stateNum;
    }

    public void setStateNum(int stateNum) {
        this.stateNum = stateNum;
    }

    public float getInputH() {
        return inputH;
    }

    public void setInputH(float inputH) {
        this.inputH = inputH;
    }

    public float getInputV() {
        return inputV;
    }

    public void setInputV(float inputV) {
        this.inputV = inputV;
    }
}
