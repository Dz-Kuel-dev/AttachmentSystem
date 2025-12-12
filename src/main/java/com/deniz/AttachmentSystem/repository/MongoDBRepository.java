package com.deniz.AttachmentSystem.repository;

import com.deniz.AttachmentSystem.factory.DBIF;

import com.deniz.AttachmentSystem.model.Message;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;


public class MongoDBRepository implements DBIF {

    private final MongoCollection<Document> collection;

    public MongoDBRepository(MongoClient client) {
        MongoDatabase db = client.getDatabase("chatDB");
        collection = db.getCollection("messages");
        //todo:
        System.out.println("Collections: " + db.listCollectionNames().into(new ArrayList<>()));
    }

    @Override
    public void saveMsg(Message msg) {
        Document doc = new Document()
                .append("id", msg.getId())
                .append("sender", msg.getSender())
                .append("recipient", msg.getRecipient())
                .append("content", msg.getContent())
                .append("time", msg.getTime().toString());

        collection.insertOne(doc);
    }
}


