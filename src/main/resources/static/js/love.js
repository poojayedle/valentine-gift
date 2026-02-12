let slideIndex = 0;
let musicStarted = false;

function revealLove() {
    const surprise = document.getElementById("surprise");
    const music = document.getElementById("bgMusic");

    surprise.classList.remove("hidden");

    surprise.scrollIntoView({
        behavior: "smooth",
        block: "center"
    });

    if (!musicStarted) {
        music.play().catch(() => {});
        musicStarted = true;
    }
}

setInterval(() => {
    const slides = document.querySelectorAll(".slide");
    if (slides.length === 0) return;

    slides.forEach(s => s.classList.remove("active"));
    slideIndex = (slideIndex + 1) % slides.length;
    slides[slideIndex].classList.add("active");
}, 3000);
