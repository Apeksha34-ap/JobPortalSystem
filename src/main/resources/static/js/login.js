document.getElementById("loginForm").addEventListener("submit", function (event) {

    event.preventDefault();

    const email = document.getElementById("email").value;
    const password = document.getElementById("password").value;

    fetch("http://localhost:8083/users/login", {

        method: "POST",

        headers: {
            "Content-Type": "application/json"
        },

        body: JSON.stringify({
            email: email,
            password: password
        })

    })
    .then(response => {

        if (!response.ok) {
            throw new Error("Invalid Email or Password");
        }

        return response.json();
    })
    .then(data => {

        // Save Login Details
        localStorage.setItem("token", data.token);
        localStorage.setItem("userId", data.userId);
        localStorage.setItem("fullName", data.fullName);
        localStorage.setItem("role", data.role);

        alert("Login Successful");

        window.location.href = "jobs.html";

    })
    .catch(error => {

        alert(error.message);

    });

});