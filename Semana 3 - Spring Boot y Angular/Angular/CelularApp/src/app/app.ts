import { Component, signal } from '@angular/core';
import { Router, RouterOutlet } from '@angular/router';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  protected readonly title = signal('CelularApp');

  //cnstructor para inicializar un router
  constructor(private router:Router){}

  //metodo que ocupa el router para navegar en los componentes que estan asignados a dichos paths
  butomListar(){
    this.router.navigate(['listarCelular'])
  }

  buttomGuardar(){
    this.router.navigate(['guardarCelular'])
  }
}
