CREATE TABLE user_roles
(
    id   uuid PRIMARY KEY default gen_random_uuid(),
    role varchar NOT NULL UNIQUE
);

INSERT INTO user_roles(role)
values ('ADMIN'),
       ('USER'),
       ('STUDENT'),
       ('TEACHER'),
       ('SUPER_ADMIN');

ALTER TABLE users ADD COLUMN role_id uuid REFERENCES user_roles(id);

/*
    ADMIN(Set.of(
            READ,
            CREATE,
            DELETE,

            GET_TEACHER,
            CREATE_TEACHER,
            UPDATE_TEACHER,
            DELETE_TEACHER,

            GET_STUDENT,
            CREATE_STUDENT,
            UPDATE_STUDENT,
            DELETE_STUDENT,

            GET_ADMIN,

            GET_USER,
            CREATE_USER,
            UPDATE_USER,
            DELETE_USER,

            CREATE_ENROLLMENT,
            UPDATE_ENROLLMENT,
            DELETE_ENROLLMENT,
            GET_ENROLLMENT,

            CREATE_COURSE,
            UPDATE_COURSE,
            DELETE_COURSE,
            GET_COURSE)),

    USER(Set.of(READ, GET_USER, CREATE_USER, UPDATE_USER, DELETE_USER)),

    STUDENT(Set.of(READ, GET_USER, CREATE_USER, UPDATE_USER, DELETE_USER)),

    SUPER_ADMIN(Set.of(
            READ,
            CREATE,
            DELETE,

            GET_TEACHER,
            CREATE_TEACHER,
            UPDATE_TEACHER,
            DELETE_TEACHER,

            GET_STUDENT,
            CREATE_STUDENT,
            UPDATE_STUDENT,
            DELETE_STUDENT,

            GET_USER,
            CREATE_USER,
            UPDATE_USER,
            DELETE_USER,

            CREATE_ENROLLMENT,
            UPDATE_ENROLLMENT,
            DELETE_ENROLLMENT,
            GET_ENROLLMENT,

            CREATE_COURSE,
            UPDATE_COURSE,
            DELETE_COURSE,
            GET_COURSE));
*/