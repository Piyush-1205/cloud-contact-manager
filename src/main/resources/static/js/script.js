// Initial theme load
let currentTheme = null;
applyStoredTheme();

function applyStoredTheme() {
    const storedTheme = getTheme(); // "light" or "dark"
    const html = document.querySelector("html");
    const button = document.getElementById("theme_change_button");

    if (storedTheme === "dark") {
        html.classList.add("dark");
        currentTheme = "dark";
        button.innerHTML = `<i class="fa-solid fa-circle-half-stroke"></i> <span>Light</span>`;
    } else {
        html.classList.remove("dark"); // light mode = default
        currentTheme = "light";
        button.innerHTML = `<i class="fa-solid fa-circle-half-stroke"></i> <span>Dark</span>`;
    }

    // Add event listener ONCE
    button.addEventListener("click", toggleTheme);
}

function toggleTheme() {
    const html = document.querySelector("html");
    const button = document.getElementById("theme_change_button");

    if (currentTheme === "light") {
        html.classList.add("dark");
        currentTheme = "dark";
        button.innerHTML = `<i class="fa-solid fa-circle-half-stroke"></i> <span>Light</span>`;
    } else {
        html.classList.remove("dark");
        currentTheme = "light";
        button.innerHTML = `<i class="fa-solid fa-circle-half-stroke"></i> <span>Dark</span>`;
    }

    setTheme(currentTheme);
}

// Save theme in localStorage
function setTheme(theme) {
    localStorage.setItem("theme", theme);
}

// Load theme from localStorage
function getTheme() {
    if (!localStorage.getItem("theme")) {
        setTheme("light"); // default theme
    }
    return localStorage.getItem("theme");
}


