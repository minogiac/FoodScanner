

let item = document.querySelector('.menu_trigger').
addEventListener('click', function(){
    document.body.classList.toggle('menu_open');});


if(window.scrollY> 300){
    document.body.classList.add('scrolled');
}else{
    document.body.classList.remove('scrolled');
}

document.getElementById('searchButton').addEventListener('click', function(event) {
    event.preventDefault(); // previene il comportamento di default del pulsante
    window.open('http://127.0.0.1:8085/rest/restaurants', '_self'); // apre il servizio in una nuova scheda
});




