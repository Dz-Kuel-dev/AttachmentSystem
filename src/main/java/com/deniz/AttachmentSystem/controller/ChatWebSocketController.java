package com.deniz.AttachmentSystem.controller;

import com.deniz.AttachmentSystem.factory.DBFactory;
import com.deniz.AttachmentSystem.factory.DBIF;
import com.deniz.AttachmentSystem.model.Message;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.annotation.SendToUser;
import org.springframework.stereotype.Controller;

import java.security.Principal;
import java.time.LocalDateTime;
import java.util.UUID;

import com.deniz.AttachmentSystem.service.MessageService;

@RequiredArgsConstructor
@Controller
public class ChatWebSocketController {

    private final MessageService messageService;

    @MessageMapping("/send")       // empfängt Nachrichten → /app/send
    @SendTo("/topic/messages")     // → Broadcast
    public Message handleMessage(Message msg) {
        msg.setId(UUID.randomUUID().toString());
        msg.setTime(LocalDateTime.now());
        // messageService.setRepository(DBFactory.buildDB(msg.getDb()));
        // speichern → zentral im Service

        return messageService.save(msg);
    }

    @MessageMapping("/private")// /app/private/
    @SendToUser("/queue/messages")// /user/queue/messages
    public Message sendPrivateMessage(Message msg, Principal principal) {
        //TODO: debugging
        System.out.println("DM an " + principal.getName());
        msg.setId(UUID.randomUUID().toString());
        msg.setTime(LocalDateTime.now());
        // messageService.setRepository(DBFactory.buildDB(msg.getDb()));
        // speichern → zentral im Service

        return messageService.save(msg);
    }
}

