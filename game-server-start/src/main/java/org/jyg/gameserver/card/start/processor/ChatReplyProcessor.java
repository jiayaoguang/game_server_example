package org.jyg.gameserver.card.start.processor;

import org.jyg.gameserver.card.start.db.PlayerDB;
import org.jyg.gameserver.core.event.MsgEvent;
import org.jyg.gameserver.core.processor.ByteMsgObjProcessor;
import org.jyg.gameserver.core.session.Session;
import org.jyg.gameserver.card.start.msg.ChatReplyJson;

/**
 * create by jiayaoguang at 2021/9/4
 */
public class ChatReplyProcessor extends ByteMsgObjProcessor<ChatReplyJson> {

    public ChatReplyProcessor() {
        super(ChatReplyJson.class);
    }

    @Override
    public void process(Session session, MsgEvent<ChatReplyJson> eventData) {

        PlayerDB playerDB = session.getSessionObject();

        ChatReplyJson chatReplyJson = eventData.getMsgData();

        System.out.println(chatReplyJson.getSendPlayerName() + ":" + chatReplyJson.getContent());

    }
}
