package com.deniz.AttachmentSystem.service;

import com.deniz.AttachmentSystem.factory.DBFactory;
import com.deniz.AttachmentSystem.factory.DBIF;
import com.deniz.AttachmentSystem.model.Message;
import com.deniz.AttachmentSystem.repository.MongoDBRepository;
import com.deniz.AttachmentSystem.repository.SQLiteRepository;
import lombok.Data;
import org.springframework.stereotype.Service;

import java.util.*;

//diese Klasse ist von beiden controllern über methoden ereichbar
//msgctrlr --> REST: Daten nachträglich abrufen; administrativ
//wsctrlr  --> Real-time-chat: über echtzeit methoden steuern; keine admin funktionen
@Data
@Service
public class MessageService implements MessageServiceIFace {

    public List<Message> messages = new ArrayList<>();
    //public DBIF repository;

    public MessageService() {
//        repository.saveMsg(messages.getLast());
//        System.out.println(repository.toString());
    }

    @Override
    public List<Message> getAll() {//für ctrler
        return messages;
    }

    @Override
    public Message save(Message msg) {
        System.out.println("Saving message: " + msg.getContent());
        messages.add(msg);

        // DB auswählen anhand msg.getDb()
        DBIF repo = DBFactory.buildDB(msg.getDb());
        if (repo != null) {
            repo.saveMsg(msg);
        }

        return msg;
    }

    @Override
    public Message getById(String id) {//für ctrler
        for (Message m : messages) {
            if (Objects.equals(m.getId(), id)) {
                return m;
            }
        }
        return null;
    }

    @Override
    public List<Message> getByMessageText(String text) {
        List<Message> list = new ArrayList<>();
        for (Message m : messages) {
            if (m.getContent().contains(text)) {
                list.add(m);
            }
        }
        return list;
    }

    @Override
    public Message getLastMessage() {
        if (messages.isEmpty()) {
            return null;
        }
        return messages.getLast();
    }

    @Override
    public List<Message> getReverseList() {
        List<Message> reversed = new ArrayList<>(messages);
        Collections.reverse(reversed);//List hat keine reverse?!
        return reversed;
    }

//      ich nutze string ids mit hexvalues statt int
//    public Message getRandomMessage() {
//        if (messages.isEmpty()) {
//            return null;
//        }
//        Random random = new Random();
//        return messages.get(random.nextInt(messages.size()));
//    }

    @Override
    public Message getBySender(String sender) {
        for (Message m : messages) {
            if (Objects.equals(m.getSender(), sender)) {
                return m;
            }
        }
        return null;
    }

    @Override
    public void delete(String id) {//so, weil remove während iteration -> exception!
        messages.removeIf(m -> Objects.equals(m.getId(), id));
    }
}


