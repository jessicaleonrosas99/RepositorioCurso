import { Rol } from "./Rol";

export class Usuario {
  idUsuario!: number;
  nombre!: string;
  app!: string;
  apm!: string;
  sexo!: string;
  correo!: string;
  fechaNacimiento!: string;
  fechaCreacion!: Date;

  rol!: Rol;
}
