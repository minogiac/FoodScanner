
function searchRestaurants(){

    var posizione = document.getElementById("Posizione");
    var pos= posizione.value;
    var pietanze = document.getElementById("Pietanze");
    var piet= pietanze.value;
    var xhttp=new XMLHttpRequest();
    var url="http://127.0.0.1:8080/gateway/restaurants";
    xhttp.open("GET",url,true);
    xhttp.send();

    xhttp.onload = function() {
        var response=JSON.parse(xhttp.responseText);

        var ul = document.getElementById("RestaurantLista");

        if(pietanze === "o" && posizione === "o"){
            for(var key in response){
                var li = document.createElement("li");
                li.textContent = key + ": " + response[key];
                ul.appendChild(li);
            }
        }else{
            console.log("STO QUA");
        }
    }
}

document.addEventListener("DOMContentLoaded", function() {
    // Chiamata a searchRestaurants solo dopo il caricamento completo del DOM
    searchRestaurants();
});

