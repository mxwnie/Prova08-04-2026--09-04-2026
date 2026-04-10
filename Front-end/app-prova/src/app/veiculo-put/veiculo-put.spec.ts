import { ComponentFixture, TestBed } from '@angular/core/testing';

import { VeiculoPut } from './veiculo-put';

describe('VeiculoPut', () => {
  let component: VeiculoPut;
  let fixture: ComponentFixture<VeiculoPut>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [VeiculoPut]
    })
    .compileComponents();

    fixture = TestBed.createComponent(VeiculoPut);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
