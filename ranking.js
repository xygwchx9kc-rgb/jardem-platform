async function loadRanking() {
    const res = await fetch("/api/volunteer/ranking");
    if (!res.ok) return;

    const data = await res.json();
    const box = document.getElementById("ranking");

    box.innerHTML = "";

    data.forEach((v, i) => {
        const badge =
            v.rankName === "Golden" ? "golden" :
                v.rankName === "Silver" ? "silver" : "bronze";

        box.innerHTML += `
      <div class="row">
        <div>${i + 1}</div>
        <div>${v.fullName}</div>
        <div>${v.city ?? "—"}</div>
        <div>${v.points}</div>
        <div><span class="badge ${badge}">${v.rankName}</span></div>
      </div>
    `;
    });
}

document.addEventListener("DOMContentLoaded", loadRanking);
