window.onload = function() {
  const ambulanceId = localStorage.getItem("ambulanceId");
  const ambulanceStatus = localStorage.getItem("ambulanceStatus");

  if (ambulanceId) {
    showWelcomeScreen(ambulanceId);
  } else {
    const form = document.getElementById("registerForm");
    form.addEventListener("submit", async function(e) {
      e.preventDefault();
      await registerAmbulance();
    });
  }
};

async function registerAmbulance() {
  const name = document.getElementById("name").value;
  const phone = document.getElementById("phone").value;

  if (navigator.geolocation) {
    navigator.geolocation.getCurrentPosition(
      position => {
        const latitude = position.coords.latitude;
        const longitude = position.coords.longitude;

        fetch("/api/ambulance/registerAmbulance", {
          method: "POST",
          headers: { "Content-Type": "application/json" },
          body: JSON.stringify({ name, phoneNo: phone, latitude, longitude })
        })
        .then(async response => {
          const data = await response.json();
          localStorage.setItem("ambulanceId", data.id);
          localStorage.setItem("ambulanceStatus", data.status || "AVAILABLE");
          alert(`Ambulance Registered Successfully! ID: ${data.id}`);
          showWelcomeScreen(data.id);
        })
        .catch(error => {
          console.error("Error:", error);
          alert("Failed to Register Ambulance. Try again!");
        });
      },
      error => {
        alert("Unable to get location: " + error.message);
      }
    );
  } else {
    alert("Geolocation is not supported by your browser.");
  }
}

function showWelcomeScreen(ambulanceId) {
  const ambulanceStatus = localStorage.getItem("ambulanceStatus");
  document.getElementById("main").innerHTML = `
    <h2>Welcome Back!</h2>
    <p>Your ID: ${ambulanceId}</p>
    <p>Status: ${ambulanceStatus}</p>
    <button onclick="changeStatus(${ambulanceId})">Change Status</button>
    <button onclick="logout()">Logout</button>
  `;
}

async function changeStatus(ambulanceId) {
  const response = await fetch(`/api/ambulance/changeStatus/${ambulanceId}`, {
    method: "POST",
    headers: { "Content-Type": "application/json" }
  });
  const data = await response.json();
  localStorage.setItem("ambulanceStatus", data.status);
  showWelcomeScreen(ambulanceId);
}

function logout() {
  localStorage.clear();
  location.reload();
}
