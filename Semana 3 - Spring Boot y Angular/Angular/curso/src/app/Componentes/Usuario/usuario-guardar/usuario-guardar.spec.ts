import { ComponentFixture, TestBed } from '@angular/core/testing';

import { UsuarioGuardar } from './usuario-guardar';

describe('UsuarioGuardar', () => {
  let component: UsuarioGuardar;
  let fixture: ComponentFixture<UsuarioGuardar>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [UsuarioGuardar],
    }).compileComponents();

    fixture = TestBed.createComponent(UsuarioGuardar);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
