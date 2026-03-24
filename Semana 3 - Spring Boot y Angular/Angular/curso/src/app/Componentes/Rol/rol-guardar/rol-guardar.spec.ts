import { ComponentFixture, TestBed } from '@angular/core/testing';

import { RolGuardar } from './rol-guardar';

describe('RolGuardar', () => {
  let component: RolGuardar;
  let fixture: ComponentFixture<RolGuardar>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [RolGuardar],
    }).compileComponents();

    fixture = TestBed.createComponent(RolGuardar);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
