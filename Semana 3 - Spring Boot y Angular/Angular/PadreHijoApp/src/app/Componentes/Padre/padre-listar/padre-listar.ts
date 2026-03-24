import { ChangeDetectorRef, Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { ServiceWs } from '../../../Service/service-ws';
import { Padre } from '../../Entidades/Padre';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-padre-listar',
  imports: [],
  templateUrl: './padre-listar.html',
  styleUrl: './padre-listar.css',
})
export class PadreListar implements OnInit{
  //ciclo de vida OnInit
  constructor(private router: Router,private service:ServiceWs, private ChangeDetector:ChangeDetectorRef){}

  padre: Padre = new Padre(); //instancia
  padres !: Padre[];

  ngOnInit(): void { //invoca al metodo que configure en este caso ListarPadre
    this.listarPadre();
    this.ChangeDetector.detectChanges();
  }
  listarPadre(){
    this.service.listarPadres().subscribe(data =>{ //funcion lambda
      this.padres = data;
      this.ChangeDetector.detectChanges(); //añade los datos
    })
  }

    editarButtom(padre : Padre){
      localStorage.setItem('padre', JSON.stringify(padre));
      console.log(localStorage);
      this.router.navigate(['editarPadre'])
  }

eliminarButtom(padre: Padre) {
    Swal.fire({
      title: 'Estas seguro de eliminar el id: ' + padre.idPadre + '?',
      text: "Este movimiento no se puede revertir",
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#3085d6',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, Eliminalo!',
    }).then((result) => {
      if (result.isConfirmed) {
        this.service.eliminarPadre(padre.idPadre).subscribe(data =>{
        Swal.fire({
          title: 'Eliminado!',
          text: JSON.stringify(data),
          icon: 'success',
        });
        this.listarPadre();
        this.ChangeDetector.detectChanges();
      });
      }else if(result.dismiss){
        Swal.fire({
          title: 'Cancelado',
          text: 'La eliminacion fue cancelada',
          icon: 'info',
        });
      }
    });
  }
}
