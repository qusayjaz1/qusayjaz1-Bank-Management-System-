# Authentication 403 fix

This version strengthens the Spring Security configuration for Railway:

- Explicitly permits POST /api/auth/register and /api/auth/login
- Disables CSRF, form login, HTTP Basic, and logout for the stateless REST API
- Adds CORS handling
- Excludes public routes from the JWT filter
- Explicitly configures DaoAuthenticationProvider for email/password login

Upload the contents of this ZIP over the existing repository files and let Railway redeploy.
