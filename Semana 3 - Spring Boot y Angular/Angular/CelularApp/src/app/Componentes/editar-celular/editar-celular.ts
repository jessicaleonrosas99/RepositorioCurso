import { ChangeDetectorRef, Component, OnInit} from '@angular/core';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { ActivatedRoute } from '@angular/router';
import { ServiceWS } from '../../Service/service-ws';
import { Router } from '@angular/router';

@Component({
  selector: 'app-editar-celular',
  standalone: true,
  imports: [FormsModule, CommonModule],
  templateUrl: './editar-celular.html',
  styleUrl: './editar-celular.css',
})
export class EditarCelular implements OnInit{

  celular:any = { //objeto que se conecta con el formulario
    marca:'',
    modelo:'',
    ram:null,
    procesador:'',
    almacenamiento:'',
    precio:null
  };

  celus:any[] = [];

  constructor(
    private route: ActivatedRoute,
    private service: ServiceWS,
    private router: Router,
    private changeDetectorRef:ChangeDetectorRef
  ){}

  ngOnInit(): void { //metodo que sirve para ejecutar código cuando el componente inicia o se abre

    const id = Number(this.route.snapshot.paramMap.get('id')); //obtiene el id que viene en la URL

    this.service.buscarCelular(id).subscribe(data =>{ //cuando se obtiene el ID de la Url llamamos al servicio
      this.celular = data;
      this.changeDetectorRef.detectChanges(); //añade los datos directamente
    });


  }

  guardar(){
    console.log("Guardando celular", this.celular);
  }

  actualizar(){
    this.service.editarCelulares(this.celular).subscribe(data =>{
    console.log("Actualizado correctamente");
    this.router.navigate(['listarCelular']);
  });
  }

  editar(c:any){
    this.celular = {...c};
  }
}
