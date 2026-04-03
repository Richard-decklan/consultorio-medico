console.log("listo para ejecutar el check")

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