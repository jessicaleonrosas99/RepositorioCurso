import { ComponentFixture, TestBed } from '@angular/core/testing';

import { HijoListar } from './hijo-listar';

describe('HijoListar', () => {
  let component: HijoListar;
  let fixture: ComponentFixture<HijoListar>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [HijoListar],
    }).compileComponents();

    fixture = TestBed.createComponent(HijoListar);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
