async function obtenerClientes() {

    const respuesta = await fetch("http://localhost:8080/api/clientes");

    const clientes = await respuesta.json();

    const tabla = document.getElementById("tablaClientes");

    clientes.forEach(cliente => {

        const fila = document.createElement("tr");

        fila.innerHTML = `
            <td>${cliente.id}</td>
            <td>${cliente.nombre}</td>
        `;

        tabla.appendChild(fila);
    });
}

obtenerClientes();


const boton = document.getElementById("boton_login");
boton.addEventListener("click", function() {

    const input = document.getElementById("nombre");
    const nuevoCliente = {
        nombre: input.value
    };
   const json=JSON.stringify(nuevoCliente);
   fetch("http://localhost:8080/api/clientes",{
       method:"POST",
       headers:{
           "Content-Type":"application/json"
       },
       body:json
   });
    alert("Datos enviados")
});