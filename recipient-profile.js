(function () {
    const params = new URLSearchParams(window.location.search);

    const id = params.get("userId") || params.get("id");

    if (!id) {
        alert("No userId in URL. Example: recipient-profile.html?userId=2");
        return;
    }

    fetch(`/api/profile/${id}`)
        .then(res => {
            if (!res.ok) throw new Error("Profile not found");
            return res.json();
        })
        .then(data => {
            document.getElementById("name").textContent = data.fullName ?? "—";
            document.getElementById("city").textContent = data.city ?? "—";
            document.getElementById("district").textContent = data.district ?? "—";
            document.getElementById("needs").textContent = data.needsNote ?? "—";
        })
        .catch(err => {
            console.error(err);
            alert("Could not load recipient profile.");
        });
})();
