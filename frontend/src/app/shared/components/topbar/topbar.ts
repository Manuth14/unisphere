import {ChangeDetectorRef, Component, OnInit} from '@angular/core';
import {CurrentUser} from '../../../core/models/auth.model';
import {AuthService} from '../../../core/auth/auth.service';
import {Router} from '@angular/router';

@Component({
  imports: [],
  standalone: true,
  selector: 'app-topbar',
  styleUrl: './topbar.scss',
  templateUrl: './topbar.html',
})
export class Topbar implements OnInit {

  currentUser: CurrentUser | null = null;
  isProfileOpen = false;

  constructor(
    private authService: AuthService,
    private router: Router,
    private cdr: ChangeDetectorRef
  ) {}

  ngOnInit() {
    this.authService.getCurrentUser().subscribe({
      next:(user) => {
        this.currentUser = user;
        this.cdr.detectChanges();
      },
      error: (error) => {
        console.error('Unable to load topbar profile:',error);
        this.cdr.detectChanges();
      }
    });
  }

  toggleProfile():void {
    this.isProfileOpen = !this.isProfileOpen;
  }

  closeProfile():void {
    this.isProfileOpen = false;
  }

  onLogout(): void {
    this.authService.logout();
    this.router.navigate(['/login']);
  }

  get userInitials(): string {
    if (!this.currentUser) {
      return 'U'
    }

    return (
      this.currentUser.firstName.charAt(0) +
        this.currentUser.lastName.charAt(0)
    ).toUpperCase();
  }

  get fullName(): string {
    if (!this.currentUser) {
      return 'Loading...';
    }

    return `${this.currentUser.firstName} ${this.currentUser.lastName}`;
  }

}
