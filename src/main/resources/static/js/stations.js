const categoryFilter = document.getElementById("categoryFilter");
const stationsContainer = document.getElementById("stationsContainer");
const emptyStationsMessage = document.getElementById("emptyStationsMessage");
const currentCity = document.getElementById("currentCity").innerText;

categoryFilter.addEventListener("change", function () {
    const categoryId = categoryFilter.value;

    let url = "/api/stations?city=" + encodeURIComponent(currentCity);


    if (categoryId !== "") {
        url = url + "&categoryId=" + encodeURIComponent(categoryId);
    }

    fetch(url)
        .then(response => response.json())
        .then(stations => {
            stationsContainer.innerHTML = "";


            if (stations.length === 0) {
                emptyStationsMessage.style.display = "block";
                return;
            }

            emptyStationsMessage.style.display = "none";

            stations.forEach(station => {
                const card = document.createElement("div");
                card.className = "station-card";


                const categoriesHtml = station.categories
                    .map(category => `<span class="category-badge">${category}</span>`)
                    .join("");

                card.innerHTML = `
                    <h3>${station.name}</h3>

                    <p>Город: <span>${station.city}</span></p>

                    <p>Адрес: <span>${station.address}</span></p>

                    <p>Рейтинг: <span>${station.rating}</span></p>

                    <div class="categories">
                        ${categoriesHtml}
                    </div>

                    <a class="button" href="/stations/${station.id}">
                        Подробнее
                    </a>
                `;

                stationsContainer.appendChild(card);
            });
        })
        .catch(error => {
            stationsContainer.innerHTML = "";
            emptyStationsMessage.style.display = "block";
            emptyStationsMessage.innerText = "Ошибка загрузки автосервисов.";
            console.error(error);

        });
});