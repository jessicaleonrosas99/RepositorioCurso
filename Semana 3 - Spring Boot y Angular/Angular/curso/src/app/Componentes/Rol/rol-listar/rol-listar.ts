import { ChangeDetectorRef, Component, OnInit } from '@angular/core';
import { ServiceWS } from '../../../Service/service-ws';
import { Rol } from '../../Entidades/Rol';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';

@Component({
  selector: 'app-rol-listar',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './rol-listar.html'
})
export class RolListar implements OnInit {

  // 🔹 Inicializamos roles como arreglo vacío
  roles: Rol[] = [];

  constructor(
    private serviceWs: ServiceWS,
    private router: Router,
    private cdr:ChangeDetectorRef
  ) {}

  ngOnInit(): void {
    // 🔹 Llamada al backend para listar roles
    this.serviceWs.listarRoles().subscribe({
  next: (data: any) => {
    console.log("Roles recibidos crudos:", data);

    this.roles = [...data];    // 🔹 reemplazamos el array
    this.cdr.detectChanges();  // 🔹 forzamos que Angular refresque la vista
  },
  error: (err) => console.error("Error al listar roles:", err)
});
  }

  // 🔹 Navegar a pantalla de guardar rol
  nuevo() {
    this.router.navigate(['/guardarRol']);
  }
}