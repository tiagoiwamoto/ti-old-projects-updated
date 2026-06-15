import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ContadorDashboard } from './contador-dashboard';

describe('ContadorDashboard', () => {
  let component: ContadorDashboard;
  let fixture: ComponentFixture<ContadorDashboard>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ContadorDashboard],
    }).compileComponents();

    fixture = TestBed.createComponent(ContadorDashboard);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
