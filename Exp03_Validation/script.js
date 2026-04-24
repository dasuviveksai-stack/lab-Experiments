function validateRegister() {
  var name = document.getElementById("regName").value;
  var email = document.getElementById("regEmail").value;
  var password = document.getElementById("regPassword").value;
  var confirm = document.getElementById("regConfirm").value;

  if (name === "" || email === "" || password === "" || confirm === "") {
    alert("All fields are required");
    return false;
  }

  var emailPattern = /^[^ ]+@[^ ]+\.[a-z]{2,3}$/;
  if (!email.match(emailPattern)) {
    alert("Invalid Email Format");
    return false;
  }

  if (password.length < 6) {
    alert("Password must be at least 6 characters");
    return false;
  }

  if (password !== confirm) {
    alert("Passwords do not match");
    return false;
  }

  alert("Registration Successful");
  return true;
}

function validateLogin() {
  var email = document.getElementById("loginEmail").value;
  var password = document.getElementById("loginPassword").value;

  if (email === "" || password === "") {
    alert("Both fields are required");
    return false;
  }

  var emailPattern = /^[^ ]+@[^ ]+\.[a-z]{2,3}$/;
  if (!email.match(emailPattern)) {
    alert("Invalid Email Format");
    return false;
  }

  if (password.length < 6) {
    alert("Password must be at least 6 characters");
    return false;
  }

  alert("Login Successful");
  return true;
}
