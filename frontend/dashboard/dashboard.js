console.log("listo javascript");

const btn = document.querySelector(".btn-more");
const sidebar = document.getElementById("sidebar");
const menuItems = document.querySelectorAll(".menu-item");

// Toggle sidebar
btn.addEventListener("click", () => {
    sidebar.classList.toggle("collapsed");
});

menuItems.forEach(item => {
    item.addEventListener("click", (e) => {
        e.preventDefault();
        e.stopPropagation();

        const isCollapsed = sidebar.classList.contains("collapsed");

        // Cerrar todos
        menuItems.forEach(i => i.classList.remove("active"));

        // 🔥 Si está contraído → mostrar flotante
        if (isCollapsed) {
            item.classList.add("active");
        } else {
            // 🔥 Si está expandido → comportamiento normal
            item.classList.toggle("active");
        }
    });
});
document.addEventListener("click", () => {
    menuItems.forEach(item => item.classList.remove("active"));
});
document.querySelector('.notifications .icon')
    .addEventListener('click', () => {
        const list = document.querySelector('.notifications .notif-list');
        list.style.display = list.style.display === 'block' ? 'none' : 'block';
    });

let citas = [
    { hora: "07:30", paciente: "Juan Pérez" },
    { hora: "08:00", paciente: "María Gómez" },
    { hora: "08:30", paciente: "" }, // libre
    { hora: "09:00", paciente: "Arturo García" },
    { hora: "09:30", paciente: "Cristian Cardona" },
    { hora: "10:00", paciente: "" }, // libre
    { hora: "10:30", paciente: "" }, // libre
    { hora: "11:00", paciente: "Natalia Pérez" },
    { hora: "11:30", paciente: "" }, // libre
    { hora: "12:00", paciente: "Carlos López" },
    { hora: "12:30", paciente: "Rafael Bravo" },
    { hora: "13:00", paciente: "Clara Mendoza" },
    { hora: "13:30", paciente: "Martin Jiménez" },
    { hora: "14:00", paciente: "Miguel Salcedo" },
    { hora: "14:30", paciente: "Carlos Flores" }

];
function cargarAgenda() {

    const tbody = document.querySelector("#tabla-citas tbody");
    tbody.innerHTML = "";

    citas.forEach(cita => {

        let fila = document.createElement("tr");

        fila.innerHTML = `
            <td>${cita.hora}</td>
            <td>${cita.paciente ? cita.paciente : "Disponible"}</td>
        `;

        tbody.appendChild(fila);
    });
}

cargarAgenda();