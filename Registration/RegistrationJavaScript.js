
function handleUserCreation() {
    // Recupera i valori dei campi di input
    var name = document.getElementById('User_name').value;
    var surname = document.getElementById('User_surname').value;
    var username = document.getElementById('User_username').value;
    var password = document.getElementById('User_password').value;

    // Crea l'array dei ruoli con un solo elemento "User_role"
    var roles = ["User_role"];

    // Definisci la classe MyUser
    function MyUser(name, surname, username, password, roles) {
        this.name = name;
        this.surname = surname;
        this.username = username;
        this.password = password;
        this.roles = roles;
    }

    // Crea l'oggetto MyUser
    var user = new MyUser(name, surname, username, password, roles);

    // Crea un oggetto XMLHttpRequest
    var xhttp = new XMLHttpRequest();
    var url = "http://127.0.0.1:8080/rest/users";

    // Invia una richiesta POST per creare l'utente
    xhttp.open("POST", url, false);
    xhttp.setRequestHeader("Content-type", "application/json");
    xhttp.send(JSON.stringify(user));


}