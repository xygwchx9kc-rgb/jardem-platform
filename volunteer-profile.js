(function () {
    const params = new URLSearchParams(window.location.search);

    // supports both ?userId=2 and ?id=2
    const id = params.get("userId") || params.get("id");

    if (!id) {
        alert("No userId in URL. Example: volunteer-profile.html?userId=2");
        return;
    }

    fetch(`/api/profile/${id}`)
        .then(res => {
            if (!res.ok) throw new Error("Profile not found");
            return res.json();
        })
        .then(data => {
            // Fill UI
            document.getElementById("name").textContent = data.fullName ?? "—";
            document.getElementById("city").textContent = data.city ?? "—";
            document.getElementById("helpCount").textContent = `${data.helpCount ?? 0} times`;
            document.getElementById("points").textContent = data.points ?? 0;
            document.getElementById("rank").textContent = data.rankName ?? "Newbie";
        })
        .catch(err => {
            console.error(err);
            alert("Could not load volunteer profile.");
        });
})();


async function loadVolunteerProfile() {
    const id = new URLSearchParams(location.search).get("id");
    if (!id) return;

    const res = await fetch(`/api/volunteer/${id}/profile`);
    if (!res.ok) {
        console.log(await res.text());
        return;
    }
    const v = await res.json();

    document.getElementById("name").textContent = v.fullName ?? "—";
    document.getElementById("city").textContent = v.city ?? "—";
    document.getElementById("helpCount").textContent = (v.helpCount ?? 0) + " times";
    document.getElementById("points").textContent = v.points ?? 0;
    document.getElementById("rank").textContent = v.rankName ?? "Bronze";
}

document.addEventListener("DOMContentLoaded", loadVolunteerProfile);
