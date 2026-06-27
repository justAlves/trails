import { ApplicationConfig, importProvidersFrom, provideBrowserGlobalErrorListeners } from '@angular/core';
import { provideRouter } from '@angular/router';

import { routes } from './app.routes';
import { provideHttpClient, withInterceptors } from '@angular/common/http';
import { jwtInterceptor } from './core/interceptors/jwt.interceptor';
import { baseUrlInterceptor } from './core/interceptors/base-url.interceptor';
import { LucideAngularModule, LoaderCircle } from 'lucide-angular';

export const appConfig: ApplicationConfig = {
  providers: [
    provideBrowserGlobalErrorListeners(),
    provideRouter(routes),
    provideHttpClient(
      withInterceptors([baseUrlInterceptor, jwtInterceptor])
    ),
    importProvidersFrom(LucideAngularModule.pick({ LoaderCircle })),
  ],
};
