
# Digital Medicine Reminder - Security

## Security Features

1. User passwords are stored using SHA-256 hashing.
2. PreparedStatement is used for database queries.
3. Each user can access their own medicine records.
4. Login credentials are verified through the database.
5. Database connection settings are maintained separately.

## Security Recommendations

- Use strong passwords.
- Do not share login credentials.
- Keep database access restricted.
- Do not expose database passwords publicly.
- Use HTTPS if network-based access is introduced in the future.

## Conclusion
The application includes basic security measures to protect user account information and database operations.

