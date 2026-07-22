const token = localStorage.getItem("token");

// Agar login nahi hua hai
if (!token) {
    alert("Please Login First");
    window.location.href = "index.html";
}

// Load All Jobs
fetch("http://localhost:8083/jobs/all", {
    method: "GET",
    headers: {
        "Authorization": "Bearer " + token
    }
})
.then(response => {
    if (!response.ok) {
        throw new Error("Unable to load jobs");
    }
    return response.json();
})
.then(jobs => {

    let output = "";

    if (jobs.length === 0) {
        output = "<h3>No Jobs Available</h3>";
    } else {

        jobs.forEach(job => {

            output += `
                <div class="job-card">

                    <h2>${job.title}</h2>

                    <p><b>Description :</b> ${job.description}</p>

                    <p><b>Location :</b> ${job.location}</p>

                    <p><b>Salary :</b> ₹${job.salary}</p>

                    <button onclick="applyJob(${job.id})">
                        Apply Job
                    </button>

                </div>
            `;

        });

    }

    document.getElementById("jobList").innerHTML = output;

})
.catch(error => {

    console.error(error);
    alert("Failed To Load Jobs");

});

// Apply Job
function applyJob(jobId) {

	const userId = localStorage.getItem("userId");
    
    if (userId == null || userId.trim() == "") {
        alert("User ID Required");
        return;
    }

    fetch(`http://localhost:8083/applications/apply/${userId}/${jobId}`, {

        method: "POST",

        headers: {
            "Authorization": "Bearer " + token
        }

    })
    .then(response => {

        return response.text().then(text => {

            if (!response.ok) {
                throw new Error(text);
            }

            return text;
        });

    })
    .then(data => {

        alert("Application Submitted Successfully");

    })
    .catch(error => {

        alert(error.message);

    });

}

// Open My Applications Page
function myApplications() {

    window.location.href = "applications.html";

}

// Logout
function logout() {

    localStorage.removeItem("token");

    alert("Logout Successful");

    window.location.href = "index.html";

}