import { ComponentFixture, TestBed } from '@angular/core/testing';

import { PadreGuardar } from './padre-guardar';

describe('PadreGuardar', () => {
  let component: PadreGuardar;
  let fixture: ComponentFixture<PadreGuardar>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [PadreGuardar],
    }).compileComponents();

    fixture = TestBed.createComponent(PadreGuardar);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
