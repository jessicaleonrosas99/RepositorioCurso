import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { ServiceWs } from '../../../Service/service-ws';
import { Padre } from '../../Entidades/Padre';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-padre-guardar',
  imports: [FormsModule],
  templateUrl: './padre-guardar.html',
  styleUrl: './padre-guardar.css',
})
export class PadreGuardar {
  constructor(private router : Router,private service : ServiceWs){}

  padre:Padre = new Padre();

  guardarPadre(){
    this.service.guardarPadre(this.padre).subscribe(data =>{
      Swal.fire({
  icon: "success",
  title: "Guardar",
  text: JSON.stringify(data),
  showConfirmButton: false,
  timer: 2600
});
this.router.navigate(['listarPadre']);
    })
  }
}
