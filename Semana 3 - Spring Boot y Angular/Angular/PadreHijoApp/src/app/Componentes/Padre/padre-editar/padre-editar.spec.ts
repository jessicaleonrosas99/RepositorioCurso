import { ComponentFixture, TestBed } from '@angular/core/testing';

import { PadreEditar } from './padre-editar';

describe('PadreEditar', () => {
  let component: PadreEditar;
  let fixture: ComponentFixture<PadreEditar>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [PadreEditar],
    }).compileComponents();

    fixture = TestBed.createComponent(PadreEditar);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
