/*
    String title;
    UUID teacherId;
    int capacity;
    boolean isActive;
*/
CREATE TABLE courses
(
    id         uuid PRIMARY KEY DEFAULT gen_random_uuid(),
    teacher_id uuid REFERENCES users (id),
    capacity   int              DEFAULT 20,
    is_active  boolean          DEFAULT true
);