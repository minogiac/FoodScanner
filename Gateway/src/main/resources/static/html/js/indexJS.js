var button = document.getElementById("searchButton");
button.onclick = function(){
    var Posizione = document.getElementById("Posizione").value;
    var Pietanze = document.getElementById("Pietanze").value;
    var Order = document.getElementById("orderSelect").value;
    localStorage.setItem("Posizione",Posizione);
    localStorage.setItem("Pietanze",Pietanze);
    localStorage.setItem("Order", Order);
    window.location.href = "Restaurants.html";

}




