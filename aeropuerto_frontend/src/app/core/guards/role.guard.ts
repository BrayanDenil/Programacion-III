import { inject } from '@angular/core';
import { ActivatedRouteSnapshot, CanActivateFn, Router } from '@angular/router';
import { TokenService } from '../services/token.service';

export const roleGuard: CanActivateFn = (route: ActivatedRouteSnapshot) => {
  const tokenService = inject(TokenService);
  const router = inject(Router);

  const allowedRoles = (route.data['roles'] as string[]) || [];
  const hasAccess = allowedRoles.some(role => tokenService.hasRole(role));

  return hasAccess ? true : router.createUrlTree(['/login']);
};
