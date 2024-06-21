
function handleUserCreation(uname, surname, username, password) {
    // Crea un oggetto XMLHttpRequest


    function User(Uname, Usurname, Uusername, Upassword){
        this.name = Uname;
        this.surname = Usurname;
        this.username = Uusername;
        this.password = Upassword;
        this.roles = ["USER_ROLE"];
    }

    var user = new User(uname, surname, username, password);
    var xhttp = new XMLHttpRequest();
    var url = "http://127.0.0.1:8081/registration/user";

    // Invia una richiesta POST per creare l'utente
    xhttp.open("POST", url, false);
    xhttp.setRequestHeader("Content-type", "application/json");
    xhttp.send(JSON.stringify(user));

    if(xhttp.status == 201){
        var response = "User created successfully";
        document.getElementById("userCreated").innerHTML = response;
    }else{
        var res = "Error: " + xhttp.status + " " + xhttp.statusText;
        document.getElementById("userCreated").innerHTML = res;
    }
    document.getElementById('uname').value = '';
    document.getElementById('surname').value = '';
    document.getElementById('username').value = '';
    document.getElementById('password').value = '';
}