package org.jyg.gameserver.card.start.msg.data;

/**
 * create by jiayaoguang on 2021/9/5
 */
public class Vector3Msg {
    private float x;

    private float y;

    private float z;

    public Vector3Msg() {
    }

    public Vector3Msg(float x, float y,float z) {
        this.x = x;
        this.y = y;
        this.z = z;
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
}
