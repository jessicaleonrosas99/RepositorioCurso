import { GuardarCelular } from './../Componentes/guardar-celular/guardar-celular';
import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Celular } from '../Entidad/Celular';

@Injectable({
  providedIn: 'root',
})
export class ServiceWS {
  //componente de algular que nos permite tener una configuracion para comunicar mi aplicacion con otra

  constructor(private http:HttpClient){}
//una variable que tenga el uri de mi clase webservices para consumir los controladores

url='http://localhost:8002/api/celu';

//metodo que consumira mi controollador que me retorna una lista de celulares
listarCelulares(){
  return this.http.get<Celular[]>(this.url,);  //retorna lista celulares
}

guardarCelulares(celular: Celular){
  return this.http.post<Object>(this.url, celular, {responseType:"text" as "json"});
}

editarCelulares(celular:Celular){
  return this.http.put(this.url, celular, {responseType:"text"});
}

buscarCelular(idCelular: number){
  return this.http.get(this.url +  "/" + idCelular) //envía la URL al backend para pedir un celular por su ID.
}

//METODO PARA ELIMINAR UN CELULAR POR ID
//EL BACKEND ELIMINAR EL REGISTRO
eliminarCelular(idCelular:number){
  return this.http.delete(this.url +  "/" + idCelular,{ responseType: 'text' as 'json' }); //responseType: 'text' as 'json'responseType: 'text' as 'json' se agrego porque el backend no devuelve JSON, sino que solo confirma que el registro fue eliminado.
}

}
