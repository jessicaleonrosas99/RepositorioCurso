import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import { RouterModule, Router } from '@angular/router';
import { CommonModule } from '@angular/common';
import { Usuario } from '../../Entidades/Usuario';
import { ServiceWS } from '../../../Service/service-ws';

@Component({
  selector: 'app-usuario-listar',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './usuario-listar.html'
})
export class UsuarioListar implements OnInit {

  // Array donde se guardarán los usuarios traídos del backend
  usuarios: Usuario[] = [];

  constructor(
    private serviceWs: ServiceWS,
    private router: Router,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    // Llamada al servicio para obtener la lista de usuarios
    this.serviceWs.listarUsuarios().subscribe(
      data => {
        // Llamada al servicio para obtener la lista de usuarios
        this.usuarios = (data as any).usuarios || data;
        this.cdr.detectChanges();
        // Muestra en consola los usuarios recibidos para depuración
        console.log('Usuarios recibidos:', this.usuarios);
      },
      err => console.error(err)
    );
  }

  eliminarUsuario(u: Usuario) {
    if (confirm(`¿Eliminar usuario ${u.nombre}?`)) {
      this.serviceWs.eliminarUsuario(u.idUsuario).subscribe(() => {
        // Filtra el array de usuarios para remover el eliminado y actualizar la tabla
        this.usuarios = this.usuarios.filter(user => user.idUsuario !== u.idUsuario);
      });
    }
  }
// Método para navegar a la página de edición de un usuario
  editarUsuario(u: Usuario) {
    // Redirige a la ruta /editarUsuario/:id
    this.router.navigate(['/editarUsuario', u.idUsuario]);
  }

  //Metodo de guardar
  nuevo(){
    this.router.navigate(['/guardarUsuario']);
  }

}
