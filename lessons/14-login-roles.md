# Lesson 15: Login and roles

Right now anyone can open any wallet and move money. In this lesson the API asks who you are (401) and checks what you are allowed to do (403). The work is in `payflow/wallet-service`.

## Steps

- [x] 1. Add Spring Security and see every endpoint close.
- [x] 2. Choose which paths are open and which need a login.
- [x] 3. Store users in the database with hashed passwords.
- [x] 4. Add `POST /login`, which returns a JWT.
- [x] 5. Accept the JWT in every request.
- [x] 6. Add roles: only an admin can open `GET /customers`.

## Done when

- `./mvnw -pl payflow/wallet-service test` passes
- Tests check 200, 401 and 403
- Your work is committed

## Think about it

- What is the difference between 401 and 403?
- Why do we store a hash and not the password?
- What can someone do with a stolen JWT, and why does it need an expiry time?
