#  Attachment Service
* momentan noch ein real-time group-chat mit lokaler Datenbank-Anbindung

## Erklärung

### Back-end (Java Klassen)
*   Main:
    * start des Programms und SpringBoot IoC-Containers -> AttachmentSystemApplication
*   Daten:
    * messages -> Message 
*   Controller: 
    * REST-Funktionen -> MessageController 
    * Web-Socket (real-time)-> ChatWebSocketController
      * \+ config WS Einstiegspunkt, Broker-Kanäle, Security -> WebSocketConfig  
*   Services:
    * Zentrale Verbindung mit Controllern und Repositories -> MessageService
*   Factories:
    * hestellung der Repos über gemeinsames Interface DBIF -> DBFactory 
*   Repositories: (Datenbank Connection & hinzufügen der Datensätze)
    * MongoDBRepository -> lokale NoSQL-Datenbank
    * SQLiteRepository -> lokale SQL-Datenbank
    * \+ Interface für DBFactory-> DBIF

### Front-end (Static Resources: HTML, CSS, JS)
*   input Felder -> HTML
*   Design -> CSS
*   Web-Socket Connection, Abonnieren der Kanäle, Senden der Daten über JSON -> JS

### Fehlende Features
*   Attachment-Klassen: für Cloud-Anbindung und Datei-Uploads
*   Registrierung & Login
*   ...

## Ablauf

*   Front-end wählt Datenbank, User, Empfänger aus & sendet die messages über einen Button
*   WebSocketController empfängt JSON Objekte und leitet Sie anhand der Pfade an den MessageService & das Frontend weiter
    - Die Nachrichten werden auf der Seite in Echtzeit angezeigt
*   Der MessageService speichert die Daten in einer Liste und erstellt mit dem Factory Aufruf, für die vom Frontend gewählte Datenbank das entsprechende Respository und gibt diese weiter
*   Das Repository erstellt die DB-Connection und eine Tabelle in der Datenbank mit den Message Datensätzen
*   durch Den MessageController kann man über URL eingaben nach daten suchen und funktionen ausführen

## REST-Befehle

* >> @GetMapping // http://localhost:8080/api/messages  
  > public List<Message> getAllMessages(){}  
  -> alle Datensätze bekommen

* >> @GetMapping(value = "/m", params = "id") // http://localhost:8080/api/messages/m?id=hexString  
  > public Message getById(@RequestParam String id){}  
  -> Datensatz über ID bekommen

* >> @GetMapping(value = "/m", params = "sender") // http://localhost:8080/api/messages/m?sender=Peter  
  > public Message getBySender(@RequestParam String sender) { return service.getBySender(sender); }  
  -> Datensatz über Sender bekommen

* >> @DeleteMapping("/{id}") // DELETE http://localhost:8080/api/messages/{id}  
  > public void deleteById(@PathVariable String id) { service.delete(id); }  
  -> Datensatz über ID löschen  
  (Hinweis: viele Browser unterstützen DELETE nicht direkt)

* >> @GetMapping("/m/last") // http://localhost:8080/api/messages/m/last  
  > public Message getLastMessage() { return service.getLastMessage(); }  
  -> letzte gespeicherte Nachricht bekommen

* >> @GetMapping("/m/reverse") // http://localhost:8080/api/messages/m/reverse  
  > public List<Message> getReverseList() { return service.getReverseList(); }  
  -> alle Nachrichten in umgekehrter Reihenfolge bekommen

* >> @GetMapping(value = "/m", params = "text") // http://localhost:8080/api/messages/m?text=test  
  > public List<Message> getByMessageText(@RequestParam String text) { return service.getByMessageText(text); }  
  -> Nachrichten anhand des enthaltenen Texts filtern


