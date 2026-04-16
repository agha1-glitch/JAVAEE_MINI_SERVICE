document.querySelector(".register-form").addEventListener("submit", async (e) => {
    e.preventDefault();

    const form = document.querySelector(".register-form");

    const vorname = form.querySelector("input[placeholder='Vorname']").value;
    const nachname = form.querySelector("input[placeholder='Nachname']").value;
    const email = form.querySelector("input[type='email']").value;
    const passwort = form.querySelector("input[name='passwort']").value;
    const accountTyp = form.querySelector("select").value;

    const profil = {
        vorname,
        nachname,
        email,
        passwort,
        accountTyp
    };

    fetch("/Service-1.0-SNAPSHOT/registrieren", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(profil)
    });
});