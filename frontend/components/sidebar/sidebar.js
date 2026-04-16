const btn = document.querySelector(".btn-more");
const sidebar = document.getElementById("sidebar");
const menuTitles = document.querySelectorAll(".menu-title");
const submenuItems = document.querySelectorAll(".submenu a");

// Toggle sidebar
btn.addEventListener("click", () => {
    sidebar.classList.toggle("collapsed");
});

let currentActiveItem = null;

menuTitles.forEach(title => {
    title.addEventListener("click", (e) => {
        e.preventDefault();
        e.stopPropagation();

        const menuItem = title.closest('.menu-item');
        const isCollapsed = sidebar.classList.contains("collapsed");

        // Only update classes if the clicked item is not already active
        if (currentActiveItem && currentActiveItem !== menuItem) {
            currentActiveItem.classList.remove("active");
        }

        if (isCollapsed) {
            menuItem.classList.add("active");
            currentActiveItem = menuItem;
        } else {
            if (menuItem.classList.contains("active")) {
                menuItem.classList.remove("active");
                currentActiveItem = null;
            } else {
                menuItem.classList.add("active");
                currentActiveItem = menuItem;
            }
        }
    });
});

// Prevent submenu clicks from bubbling up to menu-item
submenuItems.forEach(item => {
    item.addEventListener("click", (e) => {
        e.stopPropagation();
        // You can add navigation logic here if needed
        // For now, just prevent the collapse
    });
});

document.addEventListener("click", (e) => {
    if (!sidebar.contains(e.target)) {
        menuTitles.forEach(title => {
            const menuItem = title.closest('.menu-item');
            menuItem.classList.remove("active");
        });
        currentActiveItem = null;
    }
});
document.querySelector('.notifications .icon')
    .addEventListener('click', () => {
        const list = document.querySelector('.notifications .notif-list');
        if (list) {
            list.style.display = list.style.display === 'block' ? 'none' : 'block';
        }
    });
