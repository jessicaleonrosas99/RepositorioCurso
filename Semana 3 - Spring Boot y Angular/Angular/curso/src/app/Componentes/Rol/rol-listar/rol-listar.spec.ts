import { ComponentFixture, TestBed } from '@angular/core/testing';

import { RolListar } from './rol-listar';

describe('RolListar', () => {
  let component: RolListar;
  let fixture: ComponentFixture<RolListar>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [RolListar],
    }).compileComponents();

    fixture = TestBed.createComponent(RolListar);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
