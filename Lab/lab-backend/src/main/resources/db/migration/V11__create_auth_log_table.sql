CREATE TABLE auth_logs
(
    id         bigserial primary key ,
    username   varchar(255),
    token      text,
    issued_at  timestamp,
    expired_at timestamp
);