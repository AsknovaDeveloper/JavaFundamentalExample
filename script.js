
const studentForm = document.getElementById("studentForm");

studentForm.addEventListener("submit", function(event) {

    event.preventDefault();

    // Get User Input
    let name = document.getElementById("name").value.trim();
    let age = document.getElementById("age").value;
    let email = document.getElementById("email").value.trim();
    let city = document.getElementById("city").value.trim();

    // Name Validation
    if (name === "") {
        alert("Please Enter Student Name!");
        return;
    }

    // Age Validation
    if (!/^[0-9]+$/.test(age) || Number(age) <= 0) {
        alert("Age must be a positive whole number!");
        return;
    }

    // Email Validation
    let emailPattern = /^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$/;

    if (!emailPattern.test(email)) {
        alert("Please Enter Valid Email!");
        return;
    }

    // City Validation
    if (city === "") {
        alert("Please Enter City!");
        return;
    }

    // Display Student Details
    document.getElementById("displayName").textContent = name;
    document.getElementById("displayAge").textContent = age;
    document.getElementById("displayEmail").textContent = email;
    document.getElementById("displayCity").textContent = city;

    // Show Result
    document.getElementById("result").style.display = "block";

    alert("Student Details Submitted Successfully!");

});
