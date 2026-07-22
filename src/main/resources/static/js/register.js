document.getElementById("registerForm").addEventListener("submit", function (event) {

    event.preventDefault();

    const user = {
        fullName: document.getElementById("fullName").value,
        email: document.getElementById("email").value,
        password: document.getElementById("password").value,
        role: document.getElementById("role").value
    };

    fetch("http://localhost:8083/users/add", {

        method: "POST",

        headers: {
            "Content-Type": "application/json"
        },

        body: JSON.stringify(user)

    })
    .then(response => response.text())
    .then(data => {

        alert(data);

        window.location.href = "index.html";

    })
    .catch(error => {

        console.error(error);
        alert("Registration Failed");

    });

});