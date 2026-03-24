import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Padre } from '../Componentes/Entidades/Padre';

@Injectable({
  providedIn: 'root',
})
export class ServiceWs {
  constructor(private http : HttpClient){}

    url = 'http://localhost:8002/api/'

    listarPadres(){
      return this.http.get<Padre[]>(this.url + "Padre/listar")
    }

    guardarPadre(padre : Padre){
      return this.http.post<Object>(this.url + "Padre/guardar", padre,{responseType: "text" as "json"})
    }

    buscarPadre(idPadre:number){
      return this.http.get<Padre>(this.url+"Padre/buscar/" + idPadre);
    }

    editarPadre(padre:Padre){
      return this.http.put<Object>(this.url + "Padre/editar", padre, {responseType: "text" as "json"});
    }

    eliminarPadre(idPadre:number){
      return this.http.delete<Padre>(this.url+"Padre/eliminar/" + idPadre, {responseType : "text" as "json"});
    }
  }
