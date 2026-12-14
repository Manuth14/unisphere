import { Component } from '@angular/core';
import {RouterOutlet} from '@angular/router';
import {Sidebar} from '../../shared/components/sidebar/sidebar';
import {Topbar} from '../../shared/components/topbar/topbar';

@Component({
  imports: [RouterOutlet, Sidebar, Topbar],
  standalone: true,
  selector: 'app-main-layout',
  styleUrl: './main-layout.scss',
  templateUrl: './main-layout.html',
})
export class MainLayout {}
