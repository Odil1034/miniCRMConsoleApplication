/*
UUID id = UUID.randomUUID()
boolean isDeleted
LocalDateTime createdDate
String fullName;
LocalDate birthDay;

String username;
String password;
String email;
String phoneNumber;
Role type;
boolean isActive;
boolean isEmailVerified;
boolean isPhoneVerified;*/
create table users
(
    id                uuid primary key default gen_random_uuid(),
    is_deleted        boolean          default false             not null,
    created_at        timestamp        default current_timestamp not null,
    birth_day         date,
    full_name         varchar(255)                               not null,
    username          varchar(100) unique                        not null,
    gender            varchar          default 'UNKNOWN'         not null,
    password          varchar(255)                               not null,
    email             varchar unique                             not null,
    phone_number      varchar(20),
    is_active         boolean          default true              not null,
    is_email_verified boolean          default false             not null,
    is_phone_verified boolean          default false             not null
);

/* super admin */
insert into users(username, password, full_name, email, gender, phone_number, birth_day)
values ('odiljon',
        'Odil1034',
        'Odiljon Baxriddinov',
        'odiljonbaxriddinov@735@gmail.com',
        'male',
        '+99897 435 10 34',
        '07-08-2003');

