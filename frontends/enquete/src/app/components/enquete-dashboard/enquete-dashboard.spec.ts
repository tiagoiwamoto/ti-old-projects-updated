import { ComponentFixture, TestBed } from '@angular/core/testing';

import { EnqueteDashboard } from './enquete-dashboard';

describe('EnqueteDashboard', () => {
  let component: EnqueteDashboard;
  let fixture: ComponentFixture<EnqueteDashboard>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [EnqueteDashboard],
    }).compileComponents();

    fixture = TestBed.createComponent(EnqueteDashboard);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
