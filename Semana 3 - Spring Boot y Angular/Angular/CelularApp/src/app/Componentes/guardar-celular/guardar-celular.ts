import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Celular } from '../../Entidad/Celular';
import { Router } from '@angular/router';
import { ServiceWS } from '../../Service/service-ws';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-guardar-celular',
  imports: [FormsModule],
  templateUrl: './guardar-celular.html',
  styleUrl: './guardar-celular.css',
})
export class GuardarCelular {

  constructor(private router : Router, private service: ServiceWS){}

  celular : Celular = new Celular();

  guardar(){
    this.service.guardarCelulares(this.celular).subscribe((data) => {
    Swal.fire({
      icon: 'success',
      title: 'Guardar',
      text: JSON.stringify(data),
      showConfirmButton: false,
      timer: 2600,
    });
this.router.navigate(['listarCelular']);
    });
  }
}
