package com.deniz.AttachmentSystem.controller;

import com.deniz.AttachmentSystem.model.Message;
import com.deniz.AttachmentSystem.service.MessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/messages")            // Basis-URL für alle Endpoints
@RequiredArgsConstructor                    // erzeugt Constructor Injection
@CrossOrigin()                 // optional: erlaubt Frontend-Zugriff
public class MessageController {

    //Zuerst den controller schreiben oder doch die model/service
    //model hat daten, controller managed die daten, was ist mit service?

    @Autowired
    private MessageService service;

    @GetMapping
    public List<Message> getAllMessages(){
        return service.getAll();
    }

    @GetMapping(value = "/m", params = "id")//http://localhost:8080/api/messages/m?id="1d027a0b-0181-445f-80c1-d1b10cdd5cca"
    public Message getById(@RequestParam String id) { return service.getById(id); }

    @GetMapping(value = "/m", params = "sender")//http://localhost:8080/api/messages/m?sender=Peter
    public Message getBySender(@RequestParam String sender) {return service.getBySender(sender);}

    //TODO: mein browser macht kein delete
    @DeleteMapping("/{id}")// DELETE /api/messages/{id}
    public void deleteById(@PathVariable String id) {
        service.delete(id);
    }

    @GetMapping("/m/last")// /api/messages/m/last
    public Message getLastMessage() {
        return service.getLastMessage();
    }

    @GetMapping("/m/reverse")// /api/messages/m/reverse
    public List<Message> getReverseList() {
        return service.getReverseList();
    }

    @GetMapping(value = "/m", params = "text")// /api/messages/m?text=test
    public List<Message> getByMessageText(@RequestParam String text) {
        return service.getByMessageText(text);
    }

}
