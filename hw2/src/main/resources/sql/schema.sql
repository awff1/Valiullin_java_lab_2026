create table if not exists study_plan
(
    student_email varchar(255) not null,
    course_id     integer      not null,
    created_at    timestamp    not null,
    primary key (student_email, course_id)
);
