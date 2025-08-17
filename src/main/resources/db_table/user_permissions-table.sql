CREATE TABLE user_permissions
(
    id     uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    access varchar NOT NULL UNIQUE
);

INSERT INTO user_permissions(access)
VALUES ('GET_ADMIN'),
       ('CREATE_ADMIN'),
       ('UPDATE_ADMIN'),
       ('DELETE_ADMIN'),
       ('GET_TEACHER'),
       ('CREATE_TEACHER'),
       ('UPDATE_TEACHER'),
       ('DELETE_TEACHER'),
       ('GET_STUDENT'),
       ('CREATE_STUDENT'),
       ('UPDATE_STUDENT'),
       ('DELETE_STUDENT'),
       ('GET_USER'),
       ('CREATE_USER'),
       ('UPDATE_USER'),
       ('DELETE_USER'),
       ('CREATE_ENROLLMENT'),
       ('UPDATE_ENROLLMENT'),
       ('DELETE_ENROLLMENT'),
       ('GET_ENROLLMENT'),
       ('CREATE_COURSE'),
       ('UPDATE_COURSE'),
       ('DELETE_COURSE'),
       ('GET_COURSE');