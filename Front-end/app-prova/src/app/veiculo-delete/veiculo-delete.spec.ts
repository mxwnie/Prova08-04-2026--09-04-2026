import { ComponentFixture, TestBed } from '@angular/core/testing';

import { VeiculoDelete } from './veiculo-delete';

describe('VeiculoDelete', () => {
  let component: VeiculoDelete;
  let fixture: ComponentFixture<VeiculoDelete>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [VeiculoDelete]
    })
    .compileComponents();

    fixture = TestBed.createComponent(VeiculoDelete);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
