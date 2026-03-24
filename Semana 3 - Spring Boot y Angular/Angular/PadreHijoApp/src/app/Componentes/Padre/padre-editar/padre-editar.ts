import { Padre } from './../../Entidades/Padre';
import { ChangeDetectorRef, Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { ServiceWs } from '../../../Service/service-ws';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-padre-editar',
  imports: [FormsModule],
  templateUrl: './padre-editar.html',
  styleUrl: './padre-editar.css',
})
export class PadreEditar {
  constructor(private router: Router,private service: ServiceWs, private changeDetector : ChangeDetectorRef){}
  padre : Padre = new Padre();

  ngOnInit(): void{
    this.buscarPadre();
  }

  buscarPadre(){
    const padreString = localStorage.getItem('padre');
    if(padreString){
      this.padre = JSON.parse(padreString); //asgina padre String
    }
    this.service.buscarPadre(this.padre.idPadre).subscribe((data) =>{
      this.padre = data;
      console.log(JSON.stringify(data));
      this.changeDetector.detectChanges();
        Swal.fire({
    icon: "success",
    title: "Editar",
    text: 'Informacion cargada',
    showConfirmButton: false,
    timer: 2500
  });
    });
  }
  editarPadre(){
    this.service.editarPadre(this.padre).subscribe(data =>{
      Swal.fire({//Este disenio lo sacamos de SweetAlert2, solo quitamos el position, agregamos el text e incrementamos el timer
              icon: "success",
              title: "Editar",
              text : JSON.stringify(data),
              showConfirmButton: false,
              timer: 2600
            });
              this.router.navigate(['listarPadre']);
    })
  }
}





