// Call the dataTables jQuery plugin
$(document).ready(function() {

    //alert("Hola mundito");
    cargarUsuarios()

    $('#usuarios').DataTable();

});

console.log("El script se está ejecutando");


async function cargarUsuarios(){

// Source - https://stackoverflow.com/a
// Posted by Razor, modified by community. See post 'Timeline' for change history
// Retrieved 2025-11-10, License - CC BY-SA 4.0

  const rawResponse = await fetch('/api/usuarios', {
    method: 'GET',
    headers: {
      'Accept': 'application/json',
      'Content-Type': 'application/json'
    },

  });

  const usuarios = await rawResponse.json();

    let listadoHTML= '';

    for(let usuario of usuarios){

    let botonEliminar= '<a href="#" onclick="eliminarUsuario('+usuario.id +')" class="btn btn-danger btn-circle btn-sm"> <i class="fas fa-trash"></i> </a>'

    let usuarioHtml='<tr><td>' + usuario.id +  '</td><td>' + usuario.nombre + ' ' + usuario.apellido + '</td><td>'
        + usuario.email + '</td><td>' + usuario.telefono + '</td><td>' + botonEliminar + '</td></tr> ';

        listadoHTML+= usuarioHtml;

    }

    document.querySelector('#usuarios tbody').outerHTML= listadoHTML;

}

async function eliminarUsuario(id){
    //alert(id);

    if(!confirm('Desea eliminar usuario?')){
        return;
    }

    const rawResponse = await fetch('/api/usuarios/' + id, {
        method: 'DELETE',
        headers: {
          'Accept': 'application/json',
          'Content-Type': 'application/json'
        },

      })
      location.reload();

}
