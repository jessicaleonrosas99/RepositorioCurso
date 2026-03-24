import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Usuario } from '../Componentes/Entidades/Usuario';
import { Rol } from '../Componentes/Entidades/Rol';

@Injectable({
  providedIn: 'root'
})
export class ServiceWS {

  // URL base de tu backend
  url = 'http://localhost:8002';

  constructor(private http: HttpClient) {}

  // ================== USUARIOS ==================

  //Obtener todos los usuarios
  listarUsuarios(): Observable<Usuario[]> {
    return this.http.get<Usuario[]>(`${this.url}/usuarios/listar`);
  }

  //Guardar un nuevo usuario
  guardarUsuario(usuario: Usuario): Observable<string> {
  return this.http.post<string>(`${this.url}/usuarios/guardar`, usuario, {
    responseType: 'text' as 'json'
  });
}

  //Eliminar usuario por ID
  eliminarUsuario(id: number): Observable<any> {
    return this.http.delete(`${this.url}/usuarios/eliminar/${id}`, {
      responseType: 'text'
    });
  }

  //Obtener usuario por ID (PARA EDITAR)
  obtenerUsuario(id: number): Observable<Usuario> {
    return this.http.get<Usuario>(`${this.url}/usuarios/buscar/${id}`);
  }

  //Actualizar usuario
  actualizarUsuario(usuario: Usuario): Observable<any> {
    return this.http.put(
      `${this.url}/usuarios/editar`,
      usuario,
      { responseType: 'text' }
    );
  }

  // ================== ROLES ==================

  //Listar roles
  listarRoles(): Observable<Rol[]> {
    return this.http.get<Rol[]>(`${this.url}/roles/listar`);
  }

// GUARDAR ROL
guardarRol(rol: { privilegio: string }): Observable<any> {
  return this.http.post(`${this.url}/roles/guardar`, rol, { responseType: 'text' });
}

}
