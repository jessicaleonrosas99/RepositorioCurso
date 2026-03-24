import { Component } from '@angular/core';
import { ServiceWS } from '../../../Service/service-ws';
import { Rol } from '../../Entidades/Rol';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';

@Component({
  selector: 'app-rol-guardar',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './rol-guardar.html'
})
export class RolGuardar {

  //Solo necesitamos privilegio, idRol lo genera el backend
  rol: Rol = {
    idRol: 0, //se puede dejar en 0 o eliminar si no se usa
    privilegio: ''
  };

  constructor(
    private serviceWs: ServiceWS,
    private router: Router
  ) {}

  guardar() {
    //Creamos un objeto que el backend espera
    const rolAGuardar = { privilegio: this.rol.privilegio };

    console.log("Rol que se enviará al backend:", rolAGuardar);

    this.serviceWs.guardarRol(rolAGuardar).subscribe({
      next: (res: any) => {
        alert("Rol guardado correctamente");
        this.router.navigate(['/listarRol']);
      },
      error: (err: any) => {
        console.error("Error al guardar rol:", err);
        alert("Error al guardar rol. Revisa la consola del backend.");
      }
    });
  }

}