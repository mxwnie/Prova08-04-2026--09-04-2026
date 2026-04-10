import { ComponentFixture, TestBed } from '@angular/core/testing';

import { VeiculoGet } from './veiculo-get';

describe('VeiculoGet', () => {
  let component: VeiculoGet;
  let fixture: ComponentFixture<VeiculoGet>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [VeiculoGet]
    })
    .compileComponents();

    fixture = TestBed.createComponent(VeiculoGet);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
