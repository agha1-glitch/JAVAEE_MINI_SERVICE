
document.querySelector(".register-form").addEventListener("submit", async (e) => {
    e.preventDefault();

    const email = document.querySelector("input[type='email']").value;
    const password = document.querySelector("input[type='password']").value;
    console.log(email);
    console.log(password);
    try {
        const response = await fetch("/Service-1.0-SNAPSHOT/login", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({ email, password })
        });

        const data = await response.json();
        console.log(data);
        if (response.ok) {
            localStorage.setItem("token", data.token);
            console.log(localStorage.getItem("token"));
            window.location.href = "/Service-1.0-SNAPSHOT/index.html";
        } else {
            alert("Login fehlgeschlagen");
        }

    } catch (err) {
        console.error(err);
    }
});