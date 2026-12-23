package org.jyg.gameserver.card.start.manager;

import org.jyg.gameserver.card.start.data.Player;
import org.jyg.gameserver.core.util.LruMap;

import java.util.Map;

/**
 * create by jiayaoguang at 2021/9/4
 */
public class PlayerManager {



    private Map<Long, Player> loginPlayerMap = new LruMap<>(100);


    public PlayerManager() {
    }


    public Map<Long, Player> getLoginPlayerMap() {
        return loginPlayerMap;
    }

    public void setLoginPlayerMap(Map<Long, Player> loginPlayerMap) {
        this.loginPlayerMap = loginPlayerMap;
    }


}
