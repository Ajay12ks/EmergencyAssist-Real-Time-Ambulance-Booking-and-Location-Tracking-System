window.onload = function() {
const requesterId = localStorage.getItem("requesterId");

if (requesterId) {
showWelcomeScreen(requesterId);
} else {

const form = document.getElementById("registerForm");
form.addEventListener("submit", async function(e) {
e.preventDefault();
await registerUser();
});
}
};

async function registerUser() {
const name = document.getElementById("name").value;
const phone = document.getElementById("phone").value;

const response = await fetch("/api/requester/register", {
method: "POST",
headers: { "Content-Type": "application/json" },
body: JSON.stringify({ name: name, phoneNo: phone })
});

const data = await response.json();

localStorage.setItem("requesterId", data.id);
localStorage.setItem("requesterName", data.name);

alert("Registered successfully!");
showWelcomeScreen(data.id);
}

function showWelcomeScreen(requesterId) {
  document.getElementById("main").innerHTML = `
    <h2>Welcome Back!</h2>
    <p>Your ID: ${requesterId}</p>
    <button onclick="bookAmbulance()">Book Ambulance</button>
    <button onclick="logout()">Logout</button>
  `;
}


function bookAmbulance(requesterId) {
  if (navigator.geolocation) {
    navigator.geolocation.getCurrentPosition(
      position => {
        const latitude = position.coords.latitude;
        const longitude = position.coords.longitude;

        console.log("Latitude:", latitude);
        console.log("Longitude:", longitude);


        fetch("/api/requester/bookAmbulance", {
          method: "POST",
          headers: {
            "Content-Type": "application/json"
          },
          body: JSON.stringify({
            requesterId: requesterId,
            latitude: latitude,
            longitude: longitude

          })
        })
        .then(response => response.json())
        .then(data => {
          alert("Ambulance booked successfully!");
          console.log(data);
        })
        .catch(error => {
          console.error("Error booking ambulance:", error);
          alert("Failed to book ambulance. Try again!");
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

function logout() {
localStorage.clear();
location.reload();
}
