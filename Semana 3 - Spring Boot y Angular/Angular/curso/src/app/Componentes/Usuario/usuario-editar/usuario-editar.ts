import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { ServiceWS } from '../../../Service/service-ws';
import { Usuario } from '../../Entidades/Usuario';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-usuario-editar',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './usuario-editar.html'
})
export class UsuarioEditar implements OnInit {

  // ✅ Inicialización completa
  usuario: Usuario = {
    idUsuario: 0,
    nombre: '',
    app: '',
    apm: '',
    sexo: '',
    correo: '',
    fechaNacimiento: '',
    fechaCreacion: new Date(),
    rol: { idRol: 0, privilegio: '' }
  };

  constructor(
    private route: ActivatedRoute,
    private router: Router,
    private serviceWs: ServiceWS
  ) {}

ngOnInit(): void {

  const id = this.route.snapshot.paramMap.get('id');

  console.log("ID recibido:", id);

  if (id) {
    this.serviceWs.obtenerUsuario(Number(id)).subscribe({

      next: (data: Usuario) => {

        this.usuario = data;

        // ✅ FORMATEAR FECHA PARA INPUT DATE
        if (this.usuario.fechaNacimiento) {
          const fecha = new Date(this.usuario.fechaNacimiento);
          this.usuario.fechaNacimiento = fecha.toISOString().split('T')[0];
        }

        // ✅ evitar error si rol viene null
        if (!this.usuario.rol) {
          this.usuario.rol = { idRol: 0, privilegio: '' };
        }

      },
      error: (err: any) => {
        console.error('Error al obtener usuario:', err);
      }
    });
  }
}

  guardarCambios() {
    this.serviceWs.actualizarUsuario(this.usuario).subscribe({
      next: () => {
        alert('Usuario actualizado');
        this.router.navigate(['/listarUsuario']);
      },
      error: (err) => {
        console.error('Error al actualizar:', err);
      }
    });
  }

}
