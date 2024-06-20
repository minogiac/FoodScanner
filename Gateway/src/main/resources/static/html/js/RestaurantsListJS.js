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
        url = "http://127.0.0.1:8080/gateway/restaurants";
    } else if (PosizioneId !== "" && PietanzeId === "" && OrderId === "0") {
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
        var messageDiv = document.createElement("div");
        messageDiv.textContent = "Non è possibile fare una ricerca per prezzo se non si inserisce nessun item";
        document.body.appendChild(messageDiv);
        return;
    }

    var xhttp = new XMLHttpRequest();
    xhttp.open("GET", url, true);
    xhttp.send();

    xhttp.onload = function () {
        var response = JSON.parse(xhttp.responseText);

        var ul = document.getElementById("RestaurantLista");
        while (ul.firstChild) {
            ul.removeChild(ul.firstChild);
        }

        for (var key in response) {
            var li = document.createElement("li");
            var regex = /delivery=([^,\]]+)/;

            // Trova la corrispondenza
            var match = key.match(regex);

            // Controlla se è stata trovata una corrispondenza e cattura il risultato
            var deliveryString = match ? match[1] : "";

            li.textContent = key + ": " + response[key] + " minuti";
            ul.appendChild(li);

            // Usare una chiusura per catturare il valore corretto di deliveryString
            (function(deliveryString) {
                li.onclick = function () {
                    if (deliveryString === "Consegnam") {
                        console.log(deliveryString);
                        window.location.href = "https://consegnam.com/";
                    } else if (deliveryString === "Alfonsino") {
                        console.log(deliveryString);
                        window.location.href = "https://alfonsino.delivery/";
                    } else {
                        console.log(deliveryString);
                        window.location.href = "http://127.0.0.1:8080/index.html";
                    }
                };
            })(deliveryString);
        }
    };
}
