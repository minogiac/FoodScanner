function loadBody() {
    var PosizioneId = localStorage.getItem("Posizione");
    var PietanzeId = localStorage.getItem("Pietanze");
    var OrderId = localStorage.getItem("Order");
    localStorage.removeItem("Posizione");
    localStorage.removeItem("Pietanze");
    localStorage.removeItem("Order");
    searchRestaurants(PosizioneId,PietanzeId,OrderId);}

    function searchRestaurants(PosizioneId, PietanzeId,OrderId) {
        if (PosizioneId === "" && PietanzeId === "" && OrderId === "0") {
            var url = "http://127.0.0.1:8080/gateway/restaurants";
        } else if (PosizioneId !== "" && PietanzeId === "" && OrderId === "0") {
            var url = "http://127.0.0.1:8080/gateway/restaurants/position/" + PosizioneId;
        } else if (PosizioneId !== "" && PietanzeId !== "" && OrderId === "0") {
            var url = "http://127.0.0.1:8080/gateway/restaurants/position/" + PosizioneId + "/item/" + PietanzeId;
        } else if (PosizioneId !== "" && PietanzeId !== "" && OrderId === "2") {
            var url = "http://127.0.0.1:8080/gateway/restaurants/position/" + PosizioneId + "/item/" + PietanzeId + "/time";
        } else if (PosizioneId !== "" && PietanzeId !== "" && OrderId === "1") {
            var url = "http://127.0.0.1:8080/gateway/restaurants/position/" + PosizioneId + "/item/" + PietanzeId + "/price";
        } else if (PosizioneId !== "" && PietanzeId === "" && OrderId === "2") {
            var url = "http://127.0.0.1:8080/gateway/restaurants/position/" + PosizioneId + "/time";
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
            li.textContent = "Non è possibile ordinare per prezzo se non si inserisce nessuna posizione in cui cercare i ristoranti.Premere il pulsante Home per tornare alla pagina iniziale.";
            ul.appendChild(li);
            return;
        }

        var xhttp = new XMLHttpRequest();
        xhttp.open("GET", url, true);
        xhttp.send();

        xhttp.onload = function () {
            var response = JSON.parse(xhttp.responseText);
            if (response.length === 0) {
                var ul = document.getElementById("RestaurantLista");
                var li = document.createElement("li");
                li.textContent = "Nessun ristorante trovato";
                ul.appendChild(li);
                return;
            }


            var ul = document.getElementById("RestaurantLista");
            while (ul.firstChild) {
                ul.removeChild(ul.firstChild);
            }
            


            for (var key in response) {
                var li = document.createElement("li");
                var regex = /delivery=([^,\]]+)/

                // Trova la corrispondenza
                var match = key.match(regex);

                // Controlla se è stata trovata una corrispondenza e stampa il risultato
                if (match) {
                    var deliveryString = match[1];
                    console.log("Delivery string:", deliveryString);
                } else {
                    console.log("Nessuna corrispondenza trovata.");
                }

                li.textContent = key + ": " + response[key] + " minuti";
                ul.appendChild(li).onclick = function () {
                   if(deliveryString === "Consegnam"){
                        window.location.href = "https://consegnam.com/";
                    }

                   if(deliveryString === "Alfonsino"){
                        window.location.href = "https://alfonsino.delivery/";

                   }

                    else {
                        window.location.href = "http://127.0.0.1:8080/index.html";
                    }
                }
            }
        }
    }
