import { Component } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { PrincipalComponent } from './ecommer/admin/components/principal/principal.component';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet,PrincipalComponent],
  templateUrl: './app.component.html',
  styleUrl: './app.component.scss'
})
export class AppComponent {
  title = 'frontend';
}
