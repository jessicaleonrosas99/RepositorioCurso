import { Routes } from '@angular/router';
import { ListarCelular } from './Componentes/listar-celular/listar-celular';
import { GuardarCelular } from './Componentes/guardar-celular/guardar-celular';
import { EditarCelular } from './Componentes/editar-celular/editar-celular';

export const routes: Routes = [
  {path : 'listarCelular', component : ListarCelular},
  {path: 'guardarCelular', component : GuardarCelular},
  {path: 'editarCelular/:id', component: EditarCelular},
];
