package org.jyg.gameserver.card.start.data;

import org.jyg.gameserver.card.start.msg.data.QuaternionMsg;

/**
 * create by jiayaoguang on 2026/2/12
 * 四元数
 */
public class Quaternion {

    private float x;

    private float y;

    private float z;

    private float w;

    public Quaternion(float x, float y, float z, float w) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.w = w;
    }

    public float getX() {
        return x;
    }

    public void setX(float x) {
        this.x = x;
    }

    public float getY() {
        return y;
    }

    public void setY(float y) {
        this.y = y;
    }

    public float getZ() {
        return z;
    }

    public void setZ(float z) {
        this.z = z;
    }

    public float getW() {
        return w;
    }

    public void setW(float w) {
        this.w = w;
    }


    public QuaternionMsg toQuaternionMsg(){



        return new QuaternionMsg(x,y,z,w);
    }
}
