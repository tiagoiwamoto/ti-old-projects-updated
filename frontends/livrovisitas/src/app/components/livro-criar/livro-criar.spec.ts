import { ComponentFixture, TestBed } from '@angular/core/testing';

import { LivroCriar } from './livro-criar';

describe('LivroCriar', () => {
  let component: LivroCriar;
  let fixture: ComponentFixture<LivroCriar>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [LivroCriar],
    }).compileComponents();

    fixture = TestBed.createComponent(LivroCriar);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
