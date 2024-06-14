function handleLogin() {
    var username = document.getElementById('username').value;
    var password = document.getElementById('password').value;

    // Codifica Base64 delle credenziali
    var basicAuth = "Basic " + btoa(username + ":" + password);

    /*
    btoa(username + ":" + password) prende il nome utente e la password, li unisce con un carattere ":",
    e poi codifica la stringa risultante in Base64. btoa è una funzione JavaScript che codifica una stringa in Base64.
    "Basic " + btoa(username + ":" + password) aggiunge la parola "Basic " davanti alla stringa codificata in Base64.
    Questo è il formato richiesto per l'autenticazione di base HTTP.
    Il risultato, assegnato a basicAuth, è una stringa che può essere utilizzata come valore per l'intestazione
    HTTP "Authorization" per autenticare la richiesta HTTP.
     */

    var xhttp = new XMLHttpRequest();
    var url = "http://127.0.0.1:8080/gateway"; // URL per il login

    xhttp.open("GET", url, true);
    xhttp.setRequestHeader("Authorization", basicAuth); // Aggiungi l'header Authorization

    xhttp.onreadystatechange = function() {
        if (this.readyState === 4) {
            if (this.status === 200) {
                // Login riuscito
                document.getElementById("loginResult").innerHTML = "Login successful!";
                // Puoi reindirizzare l'utente a un'altra pagina o memorizzare le informazioni della sessione qui
            } else {
                // Login fallito
                document.getElementById("loginResult").innerHTML = "Login failed: " + this.statusText;
            }
        }
    };

    xhttp.send();
}
