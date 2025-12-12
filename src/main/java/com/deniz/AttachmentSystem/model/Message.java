package com.deniz.AttachmentSystem.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

//@Component
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Message {
    //hat nur die daten, keine ahnung von wem er genutzt wird
    //jede message: eigenes obj
    //strings oder bilder
    //braucht die class funktionen: write, send, listen? --> nein das macht der service

    private String id;           // eindeutige ID, z.B. UUID
    private String sender;       // Username, der die Nachricht schickt
    private String recipient;    // optional: Empfänger für private Messages
    private String content;      // der eigentliche Text / Nachricht
    private LocalDateTime time;  // Timestamp der Nachricht

    private String db;
}
