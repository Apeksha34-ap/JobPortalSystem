const token = localStorage.getItem("token");

const userId = prompt("Enter Your User ID");

fetch("http://localhost:8083/applications/all", {

    headers: {
        "Authorization": "Bearer " + token
    }

})
.then(response => response.json())
.then(applications => {

    let output = "";

    applications.forEach(application => {

        if (application.userId == userId) {

            output += `

                <div class="job-card">

                    <h2>${application.jobTitle}</h2>

                    <p><b>Status:</b> ${application.status}</p>

                    <p><b>Applied By:</b> ${application.userName}</p>

                </div>

            `;

        }

    });

    document.getElementById("applicationList").innerHTML = output;

})
.catch(error => {

    alert("Failed to load applications");

});

function logout() {

    localStorage.removeItem("token");

    alert("Logout Successful");

    window.location.href = "index.html";

}