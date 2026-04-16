console.log("JavaScript conectado correctamente");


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
// Espera a que todo el HTML esté cargado antes de ejecutar
document.addEventListener("DOMContentLoaded", function () {

  // 1. Capturamos los elementos del HTML
  const dias = document.querySelectorAll(".dias span"); // todos los <span> dentro de la clase .dias
  const fechaSeleccionada = document.getElementById("fecha-seleccionada"); // <h2>
  const tablaBody = document.querySelector("#tabla-citas tbody"); // cuerpo de la tabla

  // 2. Definimos horarios fijos de ejemplo
  const horarios = ["08:30", "10:00", "10:30", "11:30", "1:30", "2:00", "2:30"];

  // 3. Recorremos cada día del calendario
  dias.forEach(dia => {
    // Agregamos un evento de clic a cada día
    dia.addEventListener("click", () => {

      // Quitar selección previa
      dias.forEach(d => d.classList.remove("seleccionado"));

      // Marcar el día actual
      dia.classList.add("seleccionado");

      // Mostrar la fecha seleccionada en el <h2>
      fechaSeleccionada.textContent = `Día ${dia.textContent} Marzo 2026`;

      // Limpiar la tabla antes de llenarla
      tablaBody.innerHTML = "";

      // 4. Generar filas de horarios disponibles
      horarios.forEach(hora => {
        const fila = document.createElement("tr");

        // Columna hora
        const colHora = document.createElement("td");
        colHora.textContent = hora;

        // Columna disponibilidad
        const colDisponibilidad = document.createElement("td");
        colDisponibilidad.textContent = "Disponible";

        // Columna acción con botón
        const colAccion = document.createElement("td");
        const boton = document.createElement("button");
        boton.textContent = "Seleccionar";

        // Evento al hacer clic en el botón
        boton.addEventListener("click", () => {
          alert(`Cita reservada el ${dia.textContent} de Marzo a las ${hora}`);
        });

        // Insertar botón en la celda
        colAccion.appendChild(boton);

        // Insertar columnas en la fila
        fila.appendChild(colHora);
        fila.appendChild(colDisponibilidad);
        fila.appendChild(colAccion);

        // Insertar fila en la tabla
        tablaBody.appendChild(fila);
      });
    });
  });
});