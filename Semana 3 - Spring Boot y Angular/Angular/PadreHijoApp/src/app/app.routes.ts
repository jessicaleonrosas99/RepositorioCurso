import { Routes } from '@angular/router';
import { PadreListar } from './Componentes/Padre/padre-listar/padre-listar';
import { PadreGuardar } from './Componentes/Padre/padre-guardar/padre-guardar';
import { HijoListar } from './Componentes/Hijo/hijo-listar/hijo-listar';
import { HijoGuardar } from './Componentes/Hijo/hijo-guardar/hijo-guardar';
import { HijoEditar } from './Componentes/Hijo/hijo-editar/hijo-editar';
import { PadreEditar } from './Componentes/Padre/padre-editar/padre-editar';

export const routes: Routes = [
  {path: "listarPadre", component: PadreListar},
  {path: "guardarPadre",component: PadreGuardar},
  {path: "editarPadre",component : PadreEditar},

  {path: "listarHijo", component : HijoListar},
  {path: "guardarHijo",component : HijoGuardar},
  {path: "editarHijo",component : HijoEditar},

];
