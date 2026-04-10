import { ComponentFixture, TestBed } from '@angular/core/testing';

import { VeiculoPost } from './veiculo-post';

describe('VeiculoPost', () => {
  let component: VeiculoPost;
  let fixture: ComponentFixture<VeiculoPost>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [VeiculoPost]
    })
    .compileComponents();

    fixture = TestBed.createComponent(VeiculoPost);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
