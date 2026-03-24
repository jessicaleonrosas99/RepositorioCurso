import { ChangeDetectionStrategy, ChangeDetectorRef, Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { ServiceWS } from '../../Service/service-ws';
import { Celular } from '../../Entidad/Celular';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-listar-celular',
  imports: [CommonModule],
  templateUrl: './listar-celular.html',
  styleUrl: './listar-celular.css',
})
export class ListarCelular implements OnInit{
//On init es una interface que representa el inicio de un ciclo de vida de un componente, se ocupa cuando nos interesa
//indicar como se carga la informacion junto la carga del componente(html)
constructor(private router: Router, private service : ServiceWS, private DetectorChange : ChangeDetectorRef){}

//instanciar el objeto y crear una lista
instanciar : Celular = new Celular();

celus: any[] = [];

//metodo que usa el metodo que consume los controladores del backend
ngOnInit(): void {
  this.listarCelu();
}

listarCelu(){
  this.service.listarCelulares().subscribe(data =>{
    this.celus = data;
    this.DetectorChange.detectChanges();
  })
}

//METODO EDITAR
editar(c: any){ //representa el objeto celular que llega desde el HTML, any "puede ser cualquier tipo de objeto"
  this.router.navigate(['editarCelular', c.idCelular]); //c.idCelular toma el id y navega en la ruta
}

//METODO PARA ELIMINAR UN CELULAR
eliminar(id: number) {
  if (confirm("¿Deseas eliminar este celular?")) {
    this.service.eliminarCelular(id).subscribe({ //Llama al servicio que hace la petición HTTP DELETE al backend
      next: data => { //se ejecuta si el backend respondió correctamente
        console.log('Eliminado correctamente', data);

        // Elimina del arreglo local
        this.celus = this.celus.filter(celular => celular.idCelular !== id); //se ejecuta si el backend respondió correctamente
        //actualiza la variable celus que es la que use en mi html

        // refresca la vista para reflejar el nuevo arreglo celus
        this.DetectorChange.detectChanges();
      },
      error: err => console.error('Error al eliminar:', err)
    });
  }
}
}
