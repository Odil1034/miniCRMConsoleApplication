package uz.pdp.miniCRM.backend.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Set;

import static uz.pdp.miniCRM.backend.enums.Permission.*;

@Getter
@AllArgsConstructor
public enum Role {
    // Types of user roles
    // ADMIN, USER, STUDENT, SUPER_ADMIN
    ROLE_ADMIN(Set.of(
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

    ROLE_USER(Set.of(READ, GET_USER, CREATE_USER, UPDATE_USER, DELETE_USER)),

    ROLE_STUDENT(Set.of(READ, GET_USER, CREATE_USER, UPDATE_USER, DELETE_USER)),

    ROLE_SUPER_ADMIN(Set.of(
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

    private final Set<Permission> permissions;
}
