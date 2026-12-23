package org.jyg.gameserver.card.start.data;

import org.jyg.gameserver.card.start.msg.data.Vector2Msg;
import org.jyg.gameserver.card.start.msg.data.Vector3Msg;

/**
 * create by jiayaoguang on 2021/9/5
 */
public class Vector2 {

    public static final Vector2 ZERO = new Vector2(0,0);
    private float x;

    private float y;

    public Vector2() {
    }

    public Vector2(float x, float y) {
        this.x = x;
        this.y = y;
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


    public Vector2Msg toMsg(){
        return new Vector2Msg(x,y);
    }
}
