import { ComponentFixture, TestBed } from '@angular/core/testing';

import { PadreListar } from './padre-listar';

describe('PadreListar', () => {
  let component: PadreListar;
  let fixture: ComponentFixture<PadreListar>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [PadreListar],
    }).compileComponents();

    fixture = TestBed.createComponent(PadreListar);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
