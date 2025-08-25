// Show/hide doctor fields based on role selection
function toggleFields() {
    const role = document.getElementById("role").value;
    const doctorFields = document.getElementById("doctorFields");

    if (role === "DOCTOR") {
        doctorFields.style.display = "block";
        document.getElementById("doctorRegNumber").required = true;
        document.getElementById("councilName").required = true;
        document.getElementById("regYear").required = true;
    } else {
        doctorFields.style.display = "none";
        document.getElementById("doctorRegNumber").required = false;
        document.getElementById("councilName").required = false;
        document.getElementById("regYear").required = false;
    }
}

// Handle form submission and set correct backend endpoint
document.getElementById("qrForm").addEventListener("submit", function (e) {
    const role = document.getElementById("role").value;
    const username = document.getElementById("username").value;

    if (role === "DOCTOR") {
        const doctorRegNumber = document.getElementById("doctorRegNumber").value;
        const councilName = document.getElementById("councilName").value;
        const regYear = document.getElementById("regYear").value;

        this.action = `/api/users/${username}/generate-doctor-qr?role=DOCTOR&doctorRegNumber=${doctorRegNumber}&councilName=${councilName}&regYear=${regYear}`;
    } else {
        this.action = `/api/users/${username}/generate-user-qr`;
    }
});
