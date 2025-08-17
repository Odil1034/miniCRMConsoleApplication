CREATE TABLE role_permission(
    id uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    role_id uuid REFERENCES user_roles(id),
    user_id uuid REFERENCES users(id)
);


