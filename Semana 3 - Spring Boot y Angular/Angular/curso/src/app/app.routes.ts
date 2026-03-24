import { Routes } from '@angular/router';
import { UsuarioListar } from './Componentes/Usuario/usuario-listar/usuario-listar';
import { UsuarioGuardar } from './Componentes/Usuario/usuario-guardar/usuario-guardar';
import { UsuarioEditar } from './Componentes/Usuario/usuario-editar/usuario-editar';
import { RolListar } from './Componentes/Rol/rol-listar/rol-listar';
import { RolGuardar } from './Componentes/Rol/rol-guardar/rol-guardar';

export const routes: Routes = [
  //Ruta para listar usuarios
  {path: "listarUsuario", component: UsuarioListar},
  //Ruta para guardar un usuario
  {
  path: 'guardarUsuario',
  loadComponent: () => import('./Componentes/Usuario/usuario-guardar/usuario-guardar')
  .then(m => m.UsuarioGuardar)},
  //Ruta para editar un usuario, recibe el ID como parámetro
  {path: "editarUsuario/:id", component:UsuarioEditar},
  //Ruta para listar roles
  {
    path: 'listarRol',
    loadComponent: () => import('./Componentes/Rol/rol-listar/rol-listar')
      .then(m => m.RolListar)
  },
  // Ruta para guardar un rol
  {
    path: 'guardarRol',
    loadComponent: () => import('./Componentes/Rol/rol-guardar/rol-guardar')
      .then(m => m.RolGuardar)
  },
  //Ruta por defecto: redirige a listar usuarios si la URL está vacía
    {path: '', redirectTo: 'listarUsuario', pathMatch:'full'}
  ];
