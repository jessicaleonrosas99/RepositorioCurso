import { ComponentFixture, TestBed } from '@angular/core/testing';

import { HijoEditar } from './hijo-editar';

describe('HijoEditar', () => {
  let component: HijoEditar;
  let fixture: ComponentFixture<HijoEditar>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [HijoEditar],
    }).compileComponents();

    fixture = TestBed.createComponent(HijoEditar);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
