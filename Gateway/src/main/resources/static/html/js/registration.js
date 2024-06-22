
function handleUserCreation() {
    // Crea un oggetto XMLHttpRequest
    var uname = document.getElementById('firstname').value;
    var surname = document.getElementById('lastname').value;
    var username = document.getElementById('email').value;
    var password = document.getElementById('password').value;


    function User(Uname, Usurname, Uusername, Upassword){
        this.name = Uname;
        this.surname = Usurname;
        this.username = Uusername;
        this.password = Upassword;
        this.roles = ["USER_ROLE"];
    }

    var user = new User(uname, surname, username, password);
    var xhttp = new XMLHttpRequest();
    var url = "http://127.0.0.1:8080/gateway/user";

    // Invia una richiesta POST per creare l'utente
    xhttp.open("POST", url, false);
    xhttp.setRequestHeader("Content-type", "application/json");
    xhttp.send(JSON.stringify(user));

    if(xhttp.status === 201){
        var response = "User created successfully";
        document.getElementById("userCreated").innerHTML = response;
    }else{
        var res = "Error: Impossible to create a new account with this username";
        document.getElementById("userCreated").innerHTML = res;
    }

    document.getElementById('firstname').value = '';
    document.getElementById('lastname').value = '';
    document.getElementById('email').value = '';
    document.getElementById('password').value = '';

    setTimeout(function() {
        document.getElementById("userCreated").innerHTML = '';
    }, 5000);

}

