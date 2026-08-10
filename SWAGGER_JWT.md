# Swagger JWT Authorize update

This version adds JWT Bearer authentication support to Swagger UI.

After deployment:
1. Open /swagger-ui/index.html
2. Click Authorize
3. Paste ONLY the JWT token value (do not type "Bearer ")
4. Click Authorize
5. Test the protected /api/accounts endpoints

The account controller is marked with the bearerAuth security requirement, while
/api/auth/register and /api/auth/login remain public.
