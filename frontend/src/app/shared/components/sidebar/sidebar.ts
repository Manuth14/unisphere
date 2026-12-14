import {Component, OnInit} from '@angular/core';
import {RouterLink, RouterLinkActive} from '@angular/router';
import {CurrentUser} from '../../../core/models/auth.model';
import {AuthService} from '../../../core/auth/auth.service';

interface MenuItem {
  label: string;
  icon: string;
  route:string;
  roles:string[];
}

@Component({
  imports: [RouterLink, RouterLinkActive],
  selector: 'app-sidebar',
  styleUrl: './sidebar.scss',
  templateUrl: './sidebar.html',
})
export class Sidebar implements OnInit {
  currentUser: CurrentUser | null = null;

  readonly menuItems: MenuItem[] = [
    {
      label: 'Dashboard',
      icon: '⌂',
      route: '/dashboard',
      roles: ['ALL']
    },
    {
      label: 'Students',
      icon: '♙',
      route: '/students',
      roles: ['SYSTEM_ADMIN', 'UNIVERSITY_ADMIN', 'FACULTY_ADMIN']
    },
    {
      label: 'Academics',
      icon: '▤',
      route: '/academics',
      roles: ['SYSTEM_ADMIN', 'UNIVERSITY_ADMIN', 'FACULTY_ADMIN', 'LECTURER']
    },
    {
      label: 'Enrollment',
      icon: '▣',
      route: '/enrollment',
      roles: ['SYSTEM_ADMIN', 'UNIVERSITY_ADMIN', 'FACULTY_ADMIN', 'STUDENT']
    },
    {
      label: 'Attendance',
      icon: '◷',
      route: '/attendance',
      roles: ['SYSTEM_ADMIN', 'UNIVERSITY_ADMIN', 'FACULTY_ADMIN', 'LECTURER', 'STUDENT']
    },
    {
      label: 'Examinations',
      icon: '✎',
      route: '/examinations',
      roles: ['SYSTEM_ADMIN', 'UNIVERSITY_ADMIN', 'FACULTY_ADMIN', 'LECTURER', 'STUDENT']
    },
    {
      label: 'Finance',
      icon: '＄',
      route: '/finance',
      roles: ['SYSTEM_ADMIN', 'UNIVERSITY_ADMIN', 'FINANCE_OFFICER', 'STUDENT']
    },
    {
      label: 'Library',
      icon: '▥',
      route: '/library',
      roles: ['SYSTEM_ADMIN', 'UNIVERSITY_ADMIN', 'LIBRARIAN', 'STUDENT']
    },
    {
      label: 'Administration',
      icon: '⚙',
      route: '/administration',
      roles: ['SYSTEM_ADMIN', 'UNIVERSITY_ADMIN']
    }
  ];

  constructor(private authService: AuthService) {
  }

  ngOnInit() {
    this.authService.getCurrentUser().subscribe({
      next:(user) => {
        this.currentUser = user;
      },
      error: (error) => {
        console.error('Unable to load sidebar user:', error);
      }
    });
  }

  get visibleMenuItems(): MenuItem[]{
    if (!this.currentUser){
      return this.menuItems.filter(item => item.roles.includes('ALL'));
    }

    return this.menuItems.filter(item =>
    item.roles.includes('ALL') ||
    item.roles.includes(this.currentUser!.role));
  }
}
