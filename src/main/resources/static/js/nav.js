const currentPath = window.location.pathname;

document.querySelectorAll("nav a").forEach(link => {

    const href = link.getAttribute("href");

    if (href === "/") {
        if (currentPath === "/") {
            link.classList.add("active");
        }

    } else if (currentPath.startsWith(href)) {
        link.classList.add("active");
    }

});