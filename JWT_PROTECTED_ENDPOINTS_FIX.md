# JWT protected endpoints fix

This update fixes protected account endpoints returning 403 even when Swagger sends a Bearer token.

Changes:
- JWT filter now authenticates directly from the verified token subject (email).
- Removes the extra UserDetails database lookup from each JWT request.
- Trims the Bearer token before parsing.
- Returns 401 for unauthenticated protected requests instead of an empty 403.
- Keeps register/login/Swagger/health endpoints public.

After Railway redeploys:
1. POST /api/auth/login
2. Copy the new token
3. Swagger -> Authorize -> paste only the token
4. GET /api/accounts
5. POST /api/accounts with {"accountType":"CHECKING"}
