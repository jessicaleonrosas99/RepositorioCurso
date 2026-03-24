import { ComponentFixture, TestBed } from '@angular/core/testing';

import { HijoGuardar } from './hijo-guardar';

describe('HijoGuardar', () => {
  let component: HijoGuardar;
  let fixture: ComponentFixture<HijoGuardar>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [HijoGuardar],
    }).compileComponents();

    fixture = TestBed.createComponent(HijoGuardar);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
