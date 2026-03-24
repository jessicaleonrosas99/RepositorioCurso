import { Component, OnInit } from '@angular/core';
import { ServiceWS } from '../../../Service/service-ws';
import { Usuario } from '../../Entidades/Usuario';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';

@Component({
  selector: 'app-usuario-guardar',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './usuario-guardar.html'
})
export class UsuarioGuardar implements OnInit {

  // DECLARACIÓN
  roles: any[] = [];

  // Usuario
  usuario: Usuario = {
    idUsuario: 0,
    nombre: '',
    app: '',
    apm: '',
    sexo: '',
    correo: '',
    fechaNacimiento: '',
    fechaCreacion: new Date(),
    rol: {
      idRol: 0,
      privilegio: ''
    }
  };

  constructor(private serviceWs: ServiceWS, private router:Router) {}

  // NGONINIT
  ngOnInit(): void {
    this.serviceWs.listarRoles().subscribe({
      next: (data) => {
        this.roles = data;
        console.log("Roles:", this.roles);
      },
      error: (err) => {
        console.error("Error al cargar roles", err);
      }
    });
  }

  // Método guardar
guardar() {

  this.serviceWs.guardarUsuario(this.usuario).subscribe({
    next: (res: any) => {
      alert(res);

      //REDIRECCIÓN
      this.router.navigate(['/listarUsuario']);
    },
    error: (err: any) => {
      console.error('Error al guardar:', err);
    }
  });

}
}
