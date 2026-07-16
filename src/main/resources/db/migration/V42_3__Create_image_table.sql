create extension if not exists "uuid-ossp";

create table if not exists "image"
(
    id varchar
        constraint image_pk primary key not null default uuid_generate_v4(),
    email varchar                   not null,
    filename varchar                   not null,
    uploaded_at timestamp with time zone default now()
);