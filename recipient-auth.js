const API_BASE = "/api/auth";
function qs(id) { return document.getElementById(id); }

async function signupRecipient() {
    const payload = {
        role: "RECIPIENT",
        fullName: qs("fullName").value.trim(),
        city: qs("city").value.trim(),
        email: qs("email").value.trim(),
        password: qs("password").value,
        district: qs("district")?.value.trim() || "",
        needsNote: qs("needsNote")?.value.trim() || ""
    };

    const res = await fetch(`${API_BASE}/register`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(payload)
    });

    if (!res.ok) {
        alert("Sign up failed");
        return;
    }

    const data = await res.json();
    window.location.href = `/recipient-profile.html?id=${data.userId}`;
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
        alert("Wrong email or password");
        return;
    }

    const data = await res.json();
    if (data.role === "VOLUNTEER") {
        window.location.href = `/volunteer-profile.html?id=${data.userId}`;
    } else {
        window.location.href = `/recipient-profile.html?id=${data.userId}`;
    }
}

qs("btnSignup")?.addEventListener("click", (e) => { e.preventDefault(); signupRecipient(); });
qs("btnSignin")?.addEventListener("click", (e) => { e.preventDefault(); signin(); });
