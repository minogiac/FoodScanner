function loadBody() {
    var PosizioneId = localStorage.getItem("Posizione");
    var PietanzeId = localStorage.getItem("Pietanze");
    var OrderId = localStorage.getItem("Order");
    console.log(PosizioneId);
    console.log(PietanzeId);
    console.log(OrderId);
    localStorage.removeItem("Posizione");
    localStorage.removeItem("Pietanze");
    localStorage.removeItem("Order");
    searchRestaurants(PosizioneId,PietanzeId,OrderId);}


    function searchRestaurants(PosizioneId, PietanzeId,OrderId) {
        if (PosizioneId === "" && PietanzeId === "" && OrderId === "0") {
            var url="http://127.0.0.1:8080/gateway/restaurants";
        }

        else if (PosizioneId !== "" && PietanzeId === "" && OrderId === "0") {
            var url = "http://127.0.0.1:8080/gateway/restaurants/position/" + PosizioneId;
        }

        else if(PosizioneId !== "" && PietanzeId !== "" && OrderId === "0") {
            var url = "http://127.0.0.1:8080/gateway/restaurants/position/" + PosizioneId + "/item/" + PietanzeId;
        }

        else if(PosizioneId !== "" && PietanzeId !== "" && OrderId === "2") {
            var url = "http://127.0.0.1:8080/gateway/restaurants/position/" + PosizioneId + "/item/" + PietanzeId + "/time";
        }

        else if(PosizioneId !== "" && PietanzeId !== "" && OrderId === "1") {
            var url = "http://127.0.0.1:8080/gateway/restaurants/position/" + PosizioneId + "/item/" + PietanzeId + "/price";
        }

        else if(PosizioneId !== "" && PietanzeId === "" && OrderId === "2") {
            var url = "http://127.0.0.1:8080/gateway/restaurants/position/" + PosizioneId + "/time";
        }

        else if(PosizioneId !== "" && PietanzeId === "" && OrderId === "1") {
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
                li.textContent = key + ": " + response[key];
                ul.appendChild(li);
            }
        }
        }