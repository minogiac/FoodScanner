function loadBody() {
    var PosizioneId = localStorage.getItem("Posizione");
    var PietanzeId = localStorage.getItem("Pietanze");
    var OrderId = localStorage.getItem("Order");
    localStorage.removeItem("Posizione");
    localStorage.removeItem("Pietanze");
    localStorage.removeItem("Order");
    searchRestaurants(PosizioneId, PietanzeId, OrderId);
}

function searchRestaurants(PosizioneId, PietanzeId, OrderId) {
    var url = "";

    if (PosizioneId === "" && PietanzeId === "" && OrderId === "0") {
        url = "http://127.0.0.1:8080/gateway/restaurants/";
    }
    else if (PosizioneId === "1" && PietanzeId === "" && OrderId === "0") {
        url = "http://127.0.0.1:8080/gateway/restaurants/beautiful/";
    }
    else if (PosizioneId !== "" && PietanzeId === "" && OrderId === "0") {
        url = "http://127.0.0.1:8080/gateway/restaurants/position/" + PosizioneId;
    } else if (PosizioneId !== "" && PietanzeId !== "" && OrderId === "0") {
        url = "http://127.0.0.1:8080/gateway/restaurants/position/" + PosizioneId + "/item/" + PietanzeId;
    } else if (PosizioneId !== "" && PietanzeId !== "" && OrderId === "2") {
        url = "http://127.0.0.1:8080/gateway/restaurants/position/" + PosizioneId + "/item/" + PietanzeId + "/time";
    } else if (PosizioneId !== "" && PietanzeId !== "" && OrderId === "1") {
        url = "http://127.0.0.1:8080/gateway/restaurants/position/" + PosizioneId + "/item/" + PietanzeId + "/price";
    } else if (PosizioneId !== "" && PietanzeId === "" && OrderId === "2") {
        url = "http://127.0.0.1:8080/gateway/restaurants/position/" + PosizioneId + "/time";
    } else if (PosizioneId !== "" && PietanzeId === "" && OrderId === "1") {
        var ul = document.getElementById("RestaurantLista");
        var li = document.createElement("li");
        li.textContent = "Non è possibile fare una ricerca per prezzo se non si inserisce nessun item da cercare";
        ul.appendChild(li);
        return;
    } else if (PosizioneId === "" && OrderId === "2") {
        var ul = document.getElementById("RestaurantLista");
        var li = document.createElement("li");
        li.textContent = "Non è possibile ordinare i ristoranti per tempo di consegna se non si inserisce nessuna posizione";
        ul.appendChild(li);
        return;
    } else if (PosizioneId === "" && (OrderId === "1")) {
        var ul = document.getElementById("RestaurantLista");
        var li = document.createElement("li");
        li.textContent = "Non è possibile ordinare per prezzo se non si inserisce nessuna posizione in cui cercare i ristoranti.";
        ul.appendChild(li);
        return;

    }

    var xhttp = new XMLHttpRequest();
    xhttp.open("GET", url, true);
    xhttp.send();

    xhttp.onload = function () {
        console.log(xhttp.responseText);
        var response = JSON.parse(xhttp.responseText);
        console.log("Response:", response);

        if (response === null || response === undefined || Object.keys(response).length === 0) {
            var ul = document.getElementById("RestaurantLista");
            var li = document.createElement("li");
            console.log("Nessun ristorante trovato con questi parametri di ricerca.");
            li.textContent = "Nessun ristorante trovato con questi parametri di ricerca.";
            ul.appendChild(li);
            return;
        }

        var ul = document.getElementById("RestaurantLista");
        while (ul.firstChild) {
            ul.removeChild(ul.firstChild);
        }

        for (var key in response) {
            var li = document.createElement("li");
            var regex = /delivery:([^,.\]]+)/;

            // Trova la corrispondenza
            var match = key.match(regex);

            // Controlla se è stata trovata una corrispondenza e cattura il risultato
            var deliveryString = match ? match[1] : "";

            li.textContent = key + ": " + response[key] + " minuti";
            ul.appendChild(li);

            // Aggiungi la classe blueBackground se deliveryLower è "alfonsino"
            var deliveryLower = deliveryString.trim().toLowerCase(); // Confronto insensibile a maiuscole/minuscole
            if (deliveryLower === "alfonsino") {
                li.addEventListener("mouseover", function() {
                    this.classList.add("blueBackground");
                });
                li.addEventListener("mouseout", function() {
                    this.classList.remove("blueBackground");
                });
            }

            // Usare una chiusura per catturare il valore corretto di deliveryString
            (function(deliveryString) {
                li.onclick = function () {
                    console.log("Delivery string:", deliveryString); // Log aggiuntivo
                    var deliveryLower = deliveryString.trim().toLowerCase(); // Confronto insensibile a maiuscole/minuscole

                    if (deliveryLower === "consegnam") {
                        console.log(deliveryLower)
                        console.log("Redirecting to Consegnam");
                        window.open("https://consegnam.com/", "_blank");
                    } else if (deliveryLower === "alfonsino") {
                        console.log(deliveryLower)
                        console.log("Redirecting to Alfonsino");
                        window.open("https://alfonsino.delivery/", "_blank");
                    } else {
                        console.log(deliveryLower)
                        console.log("Redirecting to index");
                        window.open("http://127.0.0.1:8080/index.html", "_blank");
                    }
                };
            })(deliveryString);
        }
    };
}

// Aggiungi questo log per vedere se il caricamento del corpo viene chiamato correttamente
console.log("Script caricato, chiamando loadBody...");
window.onload = loadBody;
