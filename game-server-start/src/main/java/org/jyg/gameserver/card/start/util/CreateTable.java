package org.jyg.gameserver.card.start.util;

import org.jyg.gameserver.card.start.db.PlayerDB;
import org.jyg.gameserver.db.util.CreateTableUtil;

/**
 * create by jiayaoguang at 2021/9/4
 */
public class CreateTable {


    public static void main(String[] args) throws Exception {

        String sql = CreateTableUtil.getCreateTableSql(PlayerDB.class);

        System.out.println(sql);


    }

}
