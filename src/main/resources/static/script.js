document.getElementById("loginForm").addEventListener("submit", function(event) {

    event.preventDefault();

    const username = document.getElementById("username").value;
    const password = document.getElementById("password").value;
    const role = document.getElementById("role").value;

    const message = document.getElementById("loginMessage");

    if (username === "" || password === "" || role === "") {
        message.textContent = "Please fill in all fields.";
        return;
    }

    message.textContent = "Login details received for " + role + ".";

    console.log("Username:", username);
    console.log("Role:", role);
});