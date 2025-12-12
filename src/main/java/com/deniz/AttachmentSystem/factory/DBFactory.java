package com.deniz.AttachmentSystem.factory;

import com.deniz.AttachmentSystem.repository.MongoDBRepository;
import com.deniz.AttachmentSystem.repository.SQLiteRepository;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;

public class DBFactory {

    public DBFactory(){
    }

    public static DBIF buildDB (String db) {
        return switch (db) {
            case "SQLite" -> new SQLiteRepository();
            case "MongoDB" -> {
                MongoClient client = MongoClients.create(//MongoClient = jdbc --> Connection!
                        "mongodb://localhost:27017"
                );
                yield new MongoDBRepository(client);//yield → weil ein Objekt als Rückgabe
            }
            default -> null;
        };
    }


}
