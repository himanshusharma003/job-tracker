const jobForm = document.getElementById("jobForm");
const jobList = document.getElementById("jobList");

// Function to display a job
function displayJob(job) {
    const jobCard = document.createElement("div");

    jobCard.innerHTML = `
        <h3>${job.companyName}</h3>
        <p>Role: ${job.jobTitle}</p>
        <p>Status: ${job.status}</p>
    `;

    // Create Edit button
    const editButton = document.createElement("button");
    editButton.textContent = "Edit";

    editButton.addEventListener("click", async function() {
        const newCompany = prompt("Enter new company name:", job.companyName);
        const newRole = prompt("Enter new job role:", job.jobTitle);
        const newStatus = prompt("Enter new status:", job.status);

        if (newCompany === null || newRole === null || newStatus === null) {
            return;
        }

        const response = await fetch(`http://localhost:8080/jobs/${job.id}`, {
            method: "PUT",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                companyName: newCompany,
                jobTitle: newRole,
                status: newStatus
            })
        });

        if (response.ok) {
            const updatedJob = await response.json();

            job.companyName = updatedJob.companyName;
            job.jobTitle = updatedJob.jobTitle;
            job.status = updatedJob.status;

            jobCard.querySelector("h3").textContent = job.companyName;
            jobCard.querySelectorAll("p")[0].textContent = "Role: " + job.jobTitle;
            jobCard.querySelectorAll("p")[1].textContent = "Status: " + job.status;
        } else {
            alert("Could not update job");
        }
    });

    jobCard.appendChild(editButton);

    // Create Delete button
    const deleteButton = document.createElement("button");
    deleteButton.textContent = "Delete";

    deleteButton.addEventListener("click", async function() {
        const response = await fetch(
            `http://localhost:8080/jobs/${job.id}`,
            { method: "DELETE" }
        );

        if (response.ok) {
            jobCard.remove();
        } else {
            alert("Could not delete job");
        }
    });

    jobCard.appendChild(deleteButton);
    jobList.appendChild(jobCard);
}

// GET: Fetch existing jobs
fetch("http://localhost:8080/jobs")
    .then(response => response.json())
    .then(jobs => {
        jobs.forEach(job => displayJob(job));
    });

// POST: Add a new job
jobForm.addEventListener("submit", async function(event) {
    event.preventDefault();

    const company = document.getElementById("company").value;
    const role = document.getElementById("role").value;
    const status = document.getElementById("status").value;

    const response = await fetch("http://localhost:8080/jobs", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({
            companyName: company,
            jobTitle: role,
            status: status
        })
    });

    const newJob = await response.json();

    displayJob(newJob);

    jobForm.reset();
});