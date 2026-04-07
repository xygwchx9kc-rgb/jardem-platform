const API_BASE = "/api/auth";

function qs(id) { return document.getElementById(id); }

async function signupVolunteer() {
    const payload = {
        role: "VOLUNTEER",
        fullName: qs("fullName").value.trim(),
        city: qs("city").value.trim(),
        district: qs("district").value.trim(),
        email: qs("email").value.trim(),
        password: qs("password").value
    };

    const res = await fetch(`${API_BASE}/register/volunteer`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(payload)
    });

    if (!res.ok) {
        const err = await res.text().catch(() => "");
        alert("Sign up failed: " + err);
        return;
    }

    // ✅ FIX: you forgot to read response JSON
    const data = await res.json();

    // ✅ works if backend returns {userId,...} OR {id,...}
    const uid = data.userId ?? data.id;

    if (!uid) {
        console.error("Bad response from server:", data);
        alert("Server didn't return user id");
        return;
    }

    // ✅ store for header/profile button etc.
    localStorage.setItem("userId", String(uid));
    localStorage.setItem("role", String(data.role));

    window.location.href = `/volunteer-profile.html?id=${uid}`;
}

async function signin() {
    const payload = {
        email: qs("email").value.trim(),
        password: qs("password").value
    };

    const res = await fetch(`${API_BASE}/login`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(payload)
    });

    if (!res.ok) {
        const err = await res.text().catch(() => "");
        alert("Wrong email or password: " + err);
        return;
    }

    const data = await res.json();

    const uid = data.userId ?? data.id;
    if (!uid) {
        console.error("Bad response from server:", data);
        alert("Server didn't return user id");
        return;
    }

    localStorage.setItem("userId", String(uid));
    localStorage.setItem("role", String(data.role));

    if (data.role === "VOLUNTEER") {
        window.location.href = `/volunteer-profile.html?id=${uid}`;
    } else {
        window.location.href = `/recipient-profile.html?id=${uid}`;
    }
}

qs("btnSignup")?.addEventListener("click", (e) => {
    e.preventDefault();
    signupVolunteer();
});

qs("btnSignin")?.addEventListener("click", (e) => {
    e.preventDefault();
    signin();
});
