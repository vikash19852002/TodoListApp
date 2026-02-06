const stompClient = new StompJs.Client({
    brokerURL: 'ws://localhost:8080/ws-todo'
});

stompClient.onConnect = (frame) => {
    setConnected(true);
    console.log('Connected: ' + frame);
    stompClient.subscribe('/topic/list/101', (message) => {
        showMessage(message.body);
    });
};

stompClient.onWebSocketError = (error) => {
    console.error('Error with websocket', error);
};

stompClient.onStompError = (frame) => {
    console.error('Broker reported error: ' + frame.headers['message']);
    console.error('Additional details: ' + frame.body);
};

function setConnected(connected) {
    $("#connect").prop("disabled", connected);
    $("#disconnect").prop("disabled", !connected);
    if (connected) {
        $("#conversation").show();
    }
    else {
        $("#conversation").hide();
    }
    $("#todoList").html("");
}

function connect() {
    stompClient.activate();
}

function disconnect() {
    stompClient.deactivate();
    setConnected(false);
    console.log("Disconnected");
}

function showMessage(message) {
    $("#todoList").append(insertTodoMessage(message));
}

$(function () {
    $("form").on('submit', (e) => e.preventDefault());
    $( "#connect" ).click(() => connect());
    $( "#disconnect" ).click(() => disconnect());
});

document.addEventListener("DOMContentLoaded", () => {
    const form = document.getElementById("todoForm");
    const responseDiv = document.getElementById("response");

    form.addEventListener("submit", async (event) => {
        event.preventDefault(); // prevent page reload

        // Collect values from form
        const todoItem = {
            userName: form.userName.value,
            listId: parseInt(form.listId.value),
            content: form.content.value,
            priority: parseInt(form.priority.value),
            dueDate: form.dueDate.value
        };

        try {
            const response = await fetch("todo/api/item/create", {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(todoItem)
            });

            if (response.ok) {
                responseDiv.innerText = "Todo Item has been saved successfully! ";
            } else {
                responseDiv.innerText = "Error: " + response.status + " " + response.statusText;
            }
        } catch (error) {
            console.error("Request failed:", error);
            responseDiv.innerText = "An error occurred while sending request.";
        }
    });
});

function insertTodoMessage(todoItem) {
    // Create a container card
    todo = JSON.parse(todoItem);
    const card = document.createElement("div");
    card.style.border = "1px solid #ccc";
    card.style.borderRadius = "8px";
    card.style.padding = "16px";
    card.style.margin = "12px";
    card.style.backgroundColor = "#f9f9f9";
    card.style.boxShadow = "0 2px 6px rgba(0,0,0,0.1)";
    card.style.fontFamily = "Arial, sans-serif";
    card.style.maxWidth = "400px";

    // Title
    const title = document.createElement("h3");
    title.innerText = `📋 ${todo.todoListName}`;
    title.style.marginTop = "0";
    card.appendChild(title);


    // Todo item content
    const content = document.createElement("p");
    content.innerHTML = `<strong>Todo:</strong> ${todo.data}`;
    content.style.fontSize = "1.0em";
    content.style.color = "#333";
    card.appendChild(content);

    // User info
    const userInfo = document.createElement("p");
    userInfo.innerHTML = `<strong>Created By:</strong> ${todo.createdBy}`;
    card.appendChild(userInfo);

    // Event type
    const event = document.createElement("p");
    event.innerHTML = `<strong>Event:</strong> ${todo.eventType}`;
    card.appendChild(event);


    // Status and priority
    const status = document.createElement("p");
    status.innerHTML = `<strong>Status:</strong> ${todo.status}`;
    card.appendChild(status);

    // Status and priority
    const priority = document.createElement("p");
    priority.innerHTML = `<strong>Priority:</strong> ${todo.priority}`;
    card.appendChild(priority);


    // Status and priority
    const dueDate = document.createElement("p");
    dueDate.innerHTML = `<strong>Due Date:</strong> ${todo.dueDate}`;
    card.appendChild(dueDate);

    // Append to body (or any container)
    return card;
}