CREATE TABLE enrollment(
    id uuid PRIMARY KEY,
    course_id uuid REFERENCES courses(id),
    user_id uuid REFERENCES users(id)
);