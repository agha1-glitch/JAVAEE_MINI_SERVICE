const form = document.querySelector("form");

form.addEventListener("submit", async (e) => {
  e.preventDefault();

  // Alle Felder holen (in Reihenfolge!)
  const inputs = form.querySelectorAll("input");
  const textarea = form.querySelector("textarea");

  const data = {
    kunde: inputs[0].value,
    beschreibung: textarea.value,
    preis: inputs[1].value,
    bild: inputs[2].value,
    nummer: inputs[3].value,
    ort: inputs[4].value,
    typ:inputs[5].value
  };
  console.log(data)

  const token = localStorage.getItem("token");
try {
  const res = await fetch("/Service-1.0-SNAPSHOT/artikelerstellen", {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
      "Authorization": "Bearer " + token
    },
    body: JSON.stringify(data)
  });

  const result = await res.json();

  if (res.ok) {
    alert("Artikel erfolgreich erstellt!");
    form.reset();
  } else {
    alert("Fehler: " + result.message);
  }

} catch (err) {
  console.error(err);
  alert("Serverfehler");
}
});