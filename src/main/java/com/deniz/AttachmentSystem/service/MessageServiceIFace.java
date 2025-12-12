package com.deniz.AttachmentSystem.service;

import java.util.List;
import com.deniz.AttachmentSystem.model.Message;

public interface MessageServiceIFace {

        List<Message> getAll();
        Message save(Message msg);
        Message getById(String id);
        List<Message> getByMessageText(String text);
        Message getLastMessage();
        List<Message> getReverseList();
        //Message getRandomMessage();
        Message getBySender(String sender);
        void delete(String id);
}

