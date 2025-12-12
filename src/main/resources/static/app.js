let stomp = null;

function connect() {
    const socket = new SockJS('http://localhost:8080/ws-chat'); // Einstiegspunkt
    stomp = Stomp.over(socket);

    stomp.connect({}, frame => {
        console.log("Connected: " + frame); // <-- Prüfen
        // Broadcast-Kanal
        stomp.subscribe('/topic/messages', msg => {
            const body = JSON.parse(msg.body);
            addMessage(body.sender + ": " + body.content);
        });

        // Direktnachrichten-Kanal für diesen User
        stomp.subscribe('/user/queue/messages', msg => {
            const body = JSON.parse(msg.body);
            addMessage("[DM] " + body.sender + ": " + body.content);
        });
    });
}


//display msg
function addMessage(text) {
    const div = document.createElement("div");
    div.classList.add("message");
    div.textContent = text;
    document.getElementById("messages").appendChild(div);
}

document.getElementById("sendBtn").addEventListener("click", () => {
    const sender = document.getElementById("nameInput").value || "Anonym";
    const recipient = document.getElementById("recipientInput").value;
    const content = document.getElementById("msgInput").value.trim();

    const db = document.getElementById("dbInput").value;//TODO: DB

    if (!content) return;
//sendet Nachricht an Server
    stomp.send("/app/send", {}, JSON.stringify({
        sender: sender,
        recipient: recipient,
        content: content,

        db: db
    }));

// Direktnachricht senden
    stomp.send("/app/private", {}, JSON.stringify({
        sender: sender,
        recipient: recipient,
        content: content,

        db: db
    }));


    document.getElementById("msgInput").value = "";
});

connect();

/*
hindernisse:
-ws-chat nicht ausreichend --> volle URL nötig
(obwohl static frontend den selben port, nutzen sollte)
*/