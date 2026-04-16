document.addEventListener("DOMContentLoaded", async () => {

    const token = localStorage.getItem("token");

    if (!token) {
        window.location.href = "login.html";
        return;
    }

    try {
        const response = await fetch("artikel", {
            headers: {
                "Authorization": "Bearer " + token
            }
        });

        if (!response.ok) {
            window.location.href = "login.html";
            return;
        }

        const artikelListe = await response.json();

        const servicesContainer = document.getElementById("services-container");
        const anbieterContainer = document.getElementById("anbieter-container");

        artikelListe.forEach(artikel => {
            const el = createArticle(artikel);

            if (artikel.typ === "service") {
                servicesContainer.appendChild(el);
            } else {
                anbieterContainer.appendChild(el);
            }
        });

    } catch (err) {
        console.error(err);
    }
});

function createArticle(data) {
    const article = document.createElement("article");
    article.classList.add("card");

    article.innerHTML = `
        <img src="${data.bild}">
        <h3>${data.name}</h3>
        <p>${data.beschreibung}</p>
        <span>${data.preis}</span>
        <span>${data.ort}</span>
    `;

    return article;
}

//
//
const modal = document.getElementById("profile-modal");
const closeBtn = document.getElementById("close-modal");
const profileBtn = document.querySelector(".profile");
document.getElementById("profile-modal")
// Öffnen
profileBtn.addEventListener("click", async () => {
    const token = localStorage.getItem("token");

    const response = await fetch("/Service-1.0-SNAPSHOT/me", {
        headers: {
            "Authorization": "Bearer " + token
        }
    });

    const user = await response.json();
    console.log(user.email);
    console.log(user.vorname);
    console.log(user.nachname);
    console.log(user.passwort);
    console.log(user.accountTyp);

    document.getElementById("m-email").textContent = user.email;
    document.getElementById("m-vorname").textContent = user.vorname;
    document.getElementById("m-nachname").textContent = user.nachname;
    document.getElementById("m-passwort").textContent = user.passwort;
    document.getElementById("m-typ").textContent = user.accountTyp;

    modal.classList.remove("hidden");
});

// Schließen Button
closeBtn.addEventListener("click", () => {
    modal.classList.add("hidden");
});

// Klick außerhalb
modal.addEventListener("click", (e) => {
    if (e.target === modal) {
        modal.classList.add("hidden");
    }
});

const createBtn = document.getElementById("artikelErstellen");

createBtn.addEventListener("click", () => {
  window.location.href = "artikel.html";
});

// Modal Elemente
const artikelModal = document.getElementById("artikel-modal");
const closeArtikelModal = document.getElementById("close-artikel-modal");

// Felder im Modal
const aName = document.getElementById("a-name");
const aBeschreibung = document.getElementById("a-beschreibung");
const aTelefon = document.getElementById("a-telefon");
const aPreis = document.getElementById("a-preis");
const aOrt = document.getElementById("a-ort");
const aBild = document.getElementById("a-bild");

// Funktion für beide Container
function setupCardClick(containerId) {
  const container = document.getElementById(containerId);
  if (!container) return;

  container.addEventListener("click", (e) => {
    const card = e.target.closest(".card");
    if (!card) return;

    const name = card.querySelector("h3")?.innerText;
    const beschreibung = card.querySelector("p")?.innerText;
    const spans = card.querySelectorAll("span");
    const bild = card.querySelector("img")?.src;

    // Daten setzen
    aName.innerText = name;
    aBeschreibung.innerText = beschreibung;
    aTelefon.innerText = spans[0]?.innerText;
    aPreis.innerText = spans[1]?.innerText;
    aOrt.innerText = spans[2]?.innerText;
    aBild.src = bild;

    // Modal anzeigen
    artikelModal.classList.remove("hidden");
  });
}

// Beide Bereiche aktivieren
setupCardClick("services-container");
setupCardClick("anbieter-container");

// Schließen
closeArtikelModal.addEventListener("click", () => {
  artikelModal.classList.add("hidden");
});

// Klick außerhalb schließen
artikelModal.addEventListener("click", (e) => {
  if (e.target === artikelModal) {
    artikelModal.classList.add("hidden");
  }
});