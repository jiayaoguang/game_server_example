package org.jyg.gameserver.card.start.data;

import org.jyg.gameserver.card.start.db.PlayerDB;
import org.jyg.gameserver.core.session.Session;
import org.jyg.gameserver.card.start.msg.SCTipMsg;

/**
 * create by jiayaoguang at 2021/9/4
 */
public class Player {

    private PlayerDB playerDB;

    private long sessionId;

    private Session session;


//    private boolean isRobot;

    private boolean matching;


    public PlayerDB getPlayerDB() {
        return playerDB;
    }

    public long getId(){
        return playerDB.getId();
    }

    public void setPlayerDB(PlayerDB playerDB) {
        this.playerDB = playerDB;
    }

    public long getSessionId() {
        return sessionId;
    }

    public void setSessionId(long sessionId) {
        this.sessionId = sessionId;
    }

    public Session getSession() {
        return session;
    }

    public void setSession(Session session) {
        this.session = session;
    }


    public void sendTip(String content){
        SCTipMsg tipMsg = new SCTipMsg();
        tipMsg.setContent(content);
        tipMsg.setId(0);
        session.writeMessage(tipMsg);
    }


    public boolean isRobot(){
        return false;
    }


    public boolean isMatching() {
        return matching;
    }

    public void setMatching(boolean matching) {
        this.matching = matching;
    }
}
